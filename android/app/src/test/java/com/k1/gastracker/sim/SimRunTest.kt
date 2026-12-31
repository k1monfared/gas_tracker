package com.k1.gastracker.sim

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivityResultRegistryOwner
import androidx.activity.result.ActivityResultRegistry
import androidx.activity.result.ActivityResultRegistryOwner
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.isRoot
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performImeAction
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeDown
import androidx.compose.ui.test.swipeUp
import androidx.compose.ui.unit.Density
import androidx.core.app.ActivityOptionsCompat
import com.k1.gastracker.core.DistanceUnit
import com.k1.gastracker.core.Refill
import com.k1.gastracker.core.VolumeUnit
import com.k1.gastracker.data.FxRepository
import com.k1.gastracker.data.PhotoCache
import com.k1.gastracker.data.RateFetcher
import com.k1.gastracker.data.RefillStore
import com.k1.gastracker.ui.AppViewModel
import com.k1.gastracker.ui.GasTrackerAppContent
import com.k1.gastracker.ui.theme.GasTrackerTheme
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.ParameterizedRobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File
import java.io.IOException
import java.time.LocalDate

@Serializable
data class SimScript(
    val id: String,
    val persona: String = "",
    val setup: SimSetup = SimSetup(),
    val steps: List<SimStep> = emptyList(),
)

@Serializable
data class SimSetup(
    val seed: String? = null,
    val homeCurrency: String? = null,
    val distanceUnit: String? = null,
    val volumeUnit: String? = null,
    val inputCurrency: String? = null,
    val fontScale: Float = 1f,
    val dark: Boolean = false,
    val offline: Boolean = false,
    val corruptHistory: Boolean = false,
    val firstRunDone: Boolean = true,
    val locale: String? = null,
    val economyUnit: String? = null,
)

@Serializable
data class SimStep(
    @SerialName("do") val action: String = "note",
    val target: String? = null,
    val text: String? = null,
    val n: Int = 0,
    val file: String? = null,
    val note: String? = null,
)

@Serializable
data class SeedFile(val refills: List<SeedRefill> = emptyList())

@Serializable
data class SeedRefill(
    val daysAgo: Long,
    val volume: Double,
    val distance: Double? = null,
    val odometer: Double? = null,
    val cost: Double? = null,
    val currency: String = "EUR",
    val distanceUnit: String = "KM",
    val volumeUnit: String = "LITER",
    val octane: Int? = null,
    val station: String? = null,
    val fullTank: Boolean = true,
    val missedPrevious: Boolean = false,
    val note: String? = null,
)

private val SIM_RATES_PER_USD = mapOf(
    "USD" to 1.0, "EUR" to 0.92, "GBP" to 0.79, "CAD" to 1.37, "CHF" to 0.88, "SEK" to 10.6,
    "NOK" to 10.8, "DKK" to 6.86, "PLN" to 3.98, "CZK" to 23.1, "TRY" to 34.0, "AUD" to 1.52,
    "JPY" to 151.0, "MXN" to 17.9, "INR" to 83.4, "NZD" to 1.66, "HUF" to 362.0, "RON" to 4.58,
    "BRL" to 5.4, "ZAR" to 18.2,
)

class SimRegistry : ActivityResultRegistry() {
    data class Pending(val code: Int, val contract: ActivityResultContract<*, *>, val input: Any?)

    var pending: Pending? = null

    override fun <I, O> onLaunch(
        requestCode: Int,
        contract: ActivityResultContract<I, O>,
        input: I,
        options: ActivityOptionsCompat?,
    ) {
        pending = Pending(requestCode, contract, input)
    }
}

class VmHolder(val build: () -> AppViewModel) {
    var vm: AppViewModel = build()
}

@RunWith(ParameterizedRobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w393dp-h851dp-xxhdpi")
class SimRunTest(private val scriptPath: String) {
    companion object {
        @JvmStatic
        @ParameterizedRobolectricTestRunner.Parameters(name = "{0}")
        fun scripts(): List<Array<Any>> {
            val dir = System.getProperty("sim.dir").orEmpty()
            if (dir.isBlank()) return listOf(arrayOf<Any>("none"))
            val files = File(dir).listFiles { f -> f.extension == "json" }?.sortedBy { it.name }.orEmpty()
            return if (files.isEmpty()) listOf(arrayOf<Any>("none")) else files.map { arrayOf<Any>(it.absolutePath) }
        }
    }

    @get:Rule
    val rule = createAndroidComposeRule<ComponentActivity>()

    private val json = Json { ignoreUnknownKeys = true; isLenient = true }
    private val log = StringBuilder()
    private var shots = 0
    private var lastLook = ""
    private var lastTapBounds: Rect? = null
    private lateinit var outDir: File
    private lateinit var fixturesDir: File
    private val registry = SimRegistry()
    private val generation = mutableIntStateOf(0)
    private var darkMode = false
    @Volatile private var lastProgress = System.currentTimeMillis()
    @Volatile private var currentStep = "start"

    @Test
    fun run() {
        assumeTrue(scriptPath != "none")
        val scriptFile = File(scriptPath)
        val script = json.decodeFromString<SimScript>(scriptFile.readText())
        darkMode = script.setup.dark
        val outRoot = File(System.getProperty("sim.out").orEmpty().ifBlank { "build/sim-out" })
        outDir = File(outRoot, script.id).also { it.deleteRecursively(); it.mkdirs() }
        fixturesDir = File(System.getProperty("sim.fixtures").orEmpty().ifBlank { scriptFile.parentFile!!.absolutePath })
        val context: Context = RuntimeEnvironment.getApplication()

        log.appendLine("# Simulated session: ${script.id}")
        log.appendLine()
        if (script.persona.isNotBlank()) log.appendLine("Persona: ${script.persona}").appendLine()
        log.appendLine("Setup: ${describeSetup(script.setup)}")
        log.appendLine("Screen: phone, 393 x 851 dp, font scale ${script.setup.fontScale}, ${if (script.setup.dark) "dark" else "light"} mode. Today is ${LocalDate.now()}.")
        log.appendLine()

        val watchdog = Thread {
            while (true) {
                Thread.sleep(5000)
                if (System.currentTimeMillis() - lastProgress > 75_000) {
                    val msg = "\nHARNESS STALLED for 75 seconds during: $currentStep\n"
                    File(outDir, "transcript.md").writeText(log.toString() + msg)
                    println("[sim] STALLED ${script.id} $currentStep")
                    Thread.getAllStackTraces().forEach { (t, st) ->
                        if (t.name.contains("main", true) || t.name.contains("SDK", true)) {
                            println("[sim] thread ${t.name}:\n" + st.take(30).joinToString("\n") { "    at $it" })
                        }
                    }
                    Runtime.getRuntime().halt(3)
                }
            }
        }.apply { isDaemon = true; start() }
        try {
            prepare(context, script.setup)
            val holder = VmHolder { buildViewModel(context, script.setup) }
            rule.mainClock.autoAdvance = false
            rule.setContent {
                val owner = remember {
                    object : ActivityResultRegistryOwner {
                        override val activityResultRegistry: ActivityResultRegistry get() = registry
                    }
                }
                val base = LocalDensity.current
                CompositionLocalProvider(
                    LocalActivityResultRegistryOwner provides owner,
                    LocalDensity provides Density(base.density, script.setup.fontScale),
                ) {
                    GasTrackerTheme(darkTheme = script.setup.dark) {
                        key(generation.intValue) {
                            val vm = remember { holder.vm }
                            val state by vm.state.collectAsState()
                            GasTrackerAppContent(state = state, actions = vm)
                        }
                    }
                }
            }
            settle()
            step(0, SimStep(action = "look"), holder)
            script.steps.forEachIndexed { i, s -> step(i + 1, s, holder) }
        } catch (t: Throwable) {
            log.appendLine()
            log.appendLine("HARNESS ERROR: ${t::class.simpleName}: ${t.message}")
            log.appendLine("```")
            log.appendLine(t.stackTraceToString().lines().take(25).joinToString("\n"))
            log.appendLine("```")
        } finally {
            File(outDir, "transcript.md").writeText(log.toString())
            watchdog.interrupt()
        }
    }

    private fun describeSetup(s: SimSetup): String = buildList {
        add("seed=${s.seed ?: "none (fresh install)"}")
        s.homeCurrency?.let { add("home currency $it") }
        s.distanceUnit?.let { add("distance unit $it") }
        s.volumeUnit?.let { add("volume unit $it") }
        s.inputCurrency?.let { add("input currency $it") }
        if (s.offline) add("no internet")
        if (s.corruptHistory) add("damaged history file")
        s.locale?.let { add("phone language $it") }
        s.economyUnit?.let { add("economy unit $it") }
        if (!s.firstRunDone) add("first launch")
    }.joinToString(", ")

    private fun prepare(context: Context, setup: SimSetup) {
        val prefs = context.getSharedPreferences("gastracker", Context.MODE_PRIVATE).edit()
        setup.homeCurrency?.let { prefs.putString("home_currency", it) }
        setup.distanceUnit?.let { prefs.putString("distance_unit", it) }
        setup.volumeUnit?.let { prefs.putString("volume_unit", it) }
        setup.inputCurrency?.let { prefs.putString("input_currency", it) }
        setup.economyUnit?.let { prefs.putString("economy_unit", it) }
        setup.locale?.let { java.util.Locale.setDefault(java.util.Locale.forLanguageTag(it)) }
        if (setup.firstRunDone) prefs.putBoolean("first_run_done", true)
        prefs.commit()
        val files = context.filesDir
        files.mkdirs()
        if (setup.corruptHistory) {
            File(files, "refills.json").writeText("{\"version\":1,\"refills\":[{\"date\":\"2026-01-")
            return
        }
        val seedName = setup.seed ?: return
        val seed = json.decodeFromString<SeedFile>(File(fixturesDir, seedName).readText())
        val today = LocalDate.now()
        val refills = seed.refills.map { r ->
            seedToRefill(r, today)
        }
        RefillStore(files).save(refills)
    }

    private fun buildViewModel(context: Context, setup: SimSetup): AppViewModel {
        val app = RuntimeEnvironment.getApplication()
        val fetcher = RateFetcher { _, from, to ->
            if (setup.offline) {
                Result.failure(IOException("Unable to resolve host api.frankfurter.dev"))
            } else {
                val a = SIM_RATES_PER_USD[from]
                val b = SIM_RATES_PER_USD[to]
                if (a == null || b == null) Result.failure(IOException("FX HTTP 404")) else Result.success(b / a)
            }
        }
        return AppViewModel(
            app,
            RefillStore(context.filesDir),
            FxRepository(File(context.filesDir, "fx_cache.json"), fetcher),
            PhotoCache(app),
        )
    }

    private fun settle() {
        repeat(4) {
            rule.mainClock.advanceTimeBy(250)
            rule.waitForIdle()
            Thread.sleep(30)
        }
        rule.waitForIdle()
    }

    private fun step(index: Int, s: SimStep, holder: VmHolder) {
        val header = buildString {
            append("### Step $index: ${s.action}")
            s.target?.let { append(" \"$it\"") }
            s.text?.let { append(" \"$it\"") }
            if (s.n != 0) append(" (match ${s.n})")
            s.file?.let { append(" file=$it") }
        }
        log.appendLine(header)
        println("[sim] ${outDir.name} $header")
        lastProgress = System.currentTimeMillis()
        currentStep = header
        File(outDir, "transcript.md").writeText(log.toString())
        s.note?.let { log.appendLine("> ${it.replace("\n", " ")}") }
        val result = runCatching { perform(s, holder) }.getOrElse { e ->
            "FAILED: ${e::class.simpleName}: ${e.message?.lines()?.take(3)?.joinToString(" ")}"
        }
        if (result.isNotBlank()) log.appendLine("Result: $result")
        settle()
        registry.pending?.let { log.appendLine("System: ${describePending(it)}") }
        val look = look()
        if (s.action == "look" || look != lastLook) {
            log.appendLine("Screen now:")
            log.appendLine("```")
            log.appendLine(look)
            log.appendLine("```")
        } else {
            log.appendLine("Screen now: (unchanged)")
        }
        lastLook = look
        if (s.action == "see" || result.startsWith("FAILED") || result.startsWith("NOT FOUND")) {
            log.appendLine("Screenshot: ${screenshot()}")
        }
        log.appendLine()
    }

    private fun perform(s: SimStep, holder: VmHolder): String = when (s.action) {
        "note" -> ""
        "look" -> ""
        "see" -> ""
        "wait" -> {
            repeat(((s.text?.toLongOrNull() ?: 1000L) / 250L).toInt().coerceAtLeast(1)) { settle() }
            "waited"
        }
        "tap" -> tap(s.target!!, s.n)
        "fill" -> fill(s.target!!, s.text ?: "", s.n)
        "type" -> typeFocused(s.text ?: "")
        "clear" -> fill(s.target!!, "", s.n)
        "ime", "enter" -> {
            focusedEditable()?.let { node(it).performImeAction(); "pressed the keyboard action key" }
                ?: "NOT FOUND: no text field has focus"
        }
        "scroll" -> scroll(s.text ?: "down")
        "back" -> back()
        "pick" -> pick(s.file)
        "cancelpicker" -> pick(null)
        "restart" -> {
            holder.vm = holder.build()
            generation.intValue += 1
            lastTapBounds = null
            "closed and reopened the app"
        }
        else -> "NOT FOUND: unknown action ${s.action}"
    }

    private fun <T> withRunningClock(block: () -> T): T {
        rule.mainClock.autoAdvance = true
        try {
            return block()
        } finally {
            rule.mainClock.autoAdvance = false
        }
    }

    private fun roots(): List<SemanticsNode> =
        rule.onAllNodes(isRoot()).fetchSemanticsNodes(atLeastOneRootRequired = false)

    private fun walk(node: SemanticsNode, out: MutableList<SemanticsNode>) {
        out.add(node)
        node.children.forEach { walk(it, out) }
    }

    private fun allNodes(): List<SemanticsNode> {
        val list = mutableListOf<SemanticsNode>()
        val rs = roots()
        val ordered = rs.sortedBy { if (isOverlay(it)) 0 else 1 }
        ordered.forEach { walk(it, list) }
        return list
    }

    private fun isOverlay(root: SemanticsNode): Boolean {
        val all = mutableListOf<SemanticsNode>()
        walk(root, all)
        return all.any {
            it.config.contains(SemanticsProperties.IsDialog) || it.config.contains(SemanticsProperties.IsPopup)
        }
    }

    private fun isDialogRoot(root: SemanticsNode): Boolean {
        val all = mutableListOf<SemanticsNode>()
        walk(root, all)
        return all.any { it.config.contains(SemanticsProperties.IsDialog) }
    }

    private fun overlayRoots(): List<SemanticsNode> = roots().filter { isOverlay(it) }

    private fun labels(n: SemanticsNode): List<String> = buildList {
        n.config.getOrNull(SemanticsProperties.ContentDescription)?.let { addAll(it) }
        n.config.getOrNull(SemanticsProperties.Text)?.let { list -> addAll(list.map { it.text }) }
        n.config.getOrNull(SemanticsProperties.EditableText)?.let { add(it.text) }
    }.map { it.trim() }.filter { it.isNotEmpty() }

    private fun fieldLabels(n: SemanticsNode): List<String> = buildList {
        n.config.getOrNull(SemanticsProperties.ContentDescription)?.let { addAll(it) }
        n.config.getOrNull(SemanticsProperties.Text)?.let { list -> addAll(list.map { it.text }) }
    }.map { it.trim() }.filter { it.isNotEmpty() }

    private fun score(candidates: List<String>, target: String): Int {
        val t = target.trim().lowercase()
        var best = 0
        for (c in candidates) {
            val l = c.lowercase()
            val s = when {
                l == t -> 4
                l.startsWith(t) -> 3
                l.contains(t) -> 2
                else -> 0
            }
            if (s > best) best = s
        }
        return best
    }

    private fun node(n: SemanticsNode): SemanticsNodeInteraction =
        rule.onNode(SemanticsMatcher("node ${n.id}") { it.id == n.id })

    private fun restrictToTop(nodes: List<SemanticsNode>): List<SemanticsNode> {
        val overlays = overlayRoots()
        if (overlays.isEmpty()) return nodes
        val ids = mutableSetOf<Int>()
        overlays.forEach { r ->
            val all = mutableListOf<SemanticsNode>()
            walk(r, all)
            all.forEach { ids.add(it.id) }
        }
        return nodes.filter { it.id in ids }
    }

    private fun findClickable(target: String): List<SemanticsNode> {
        val all = restrictToTop(allNodes()).filter { it.config.contains(SemanticsActions.OnClick) }
        val scored = all.map { it to score(labels(it), target) }.filter { it.second > 0 }
        val best = scored.maxOfOrNull { it.second } ?: return emptyList()
        return scored.filter { it.second == best }.map { it.first }
    }

    private fun scrollIntoComposition(matcherTarget: String): Boolean {
        val scrollables = restrictToTop(allNodes()).filter { it.config.contains(SemanticsActions.ScrollToIndex) }
        for (sc in scrollables) {
            val ok = runCatching {
                withRunningClock {
                    node(sc).performScrollToNode(
                        SemanticsMatcher("label $matcherTarget") { score(labels(it), matcherTarget) > 0 },
                    )
                }
            }.isSuccess
            if (ok) {
                settle()
                return true
            }
        }
        return false
    }

    private fun tap(target: String, n: Int): String {
        var found = findClickable(target)
        var scrolled = false
        if (found.isEmpty() && scrollIntoComposition(target)) {
            found = findClickable(target)
            scrolled = true
        }
        if (found.isEmpty()) return "NOT FOUND: nothing tappable labelled \"$target\". Tappable things: ${tappableSummary()}"
        val chosen = found.getOrNull(n) ?: return "NOT FOUND: only ${found.size} match(es) for \"$target\""
        if (chosen.config.getOrNull(SemanticsProperties.Disabled) != null) {
            return "the control \"${describeShort(chosen)}\" is disabled, nothing happened"
        }
        runCatching { withRunningClock { node(chosen).performScrollTo() } }
        settle()
        val fresh = allNodes().firstOrNull { it.id == chosen.id } ?: chosen
        lastTapBounds = fresh.boundsInRoot
        node(fresh).performClick()
        val extra = if (found.size > 1) " (${found.size} matches, used match $n)" else ""
        return "tapped ${describeShort(fresh)}$extra${if (scrolled) " after scrolling to it" else ""}"
    }

    private fun findFields(target: String): List<SemanticsNode> {
        val all = restrictToTop(allNodes()).filter { it.config.contains(SemanticsActions.SetText) }
        val scored = all.map { it to score(fieldLabels(it), target) }.filter { it.second > 0 }
        val best = scored.maxOfOrNull { it.second } ?: return emptyList()
        return scored.filter { it.second == best }.map { it.first }
    }

    private fun fill(target: String, text: String, n: Int): String {
        var found = findFields(target)
        if (found.isEmpty() && scrollIntoComposition(target)) found = findFields(target)
        if (found.isEmpty()) {
            val fields = restrictToTop(allNodes()).filter { it.config.contains(SemanticsActions.SetText) }
                .joinToString("; ") { "\"" + fieldLabels(it).firstOrNull().orEmpty() + "\"" }
            return "NOT FOUND: no text field labelled \"$target\". Fields on screen: $fields"
        }
        val chosen = found.getOrNull(n) ?: return "NOT FOUND: only ${found.size} field(s) match \"$target\""
        runCatching { withRunningClock { node(chosen).performScrollTo() } }
        node(chosen).performClick()
        settle()
        node(chosen).performTextReplacement(text)
        return "typed \"$text\" into field \"${fieldLabels(chosen).firstOrNull().orEmpty()}\""
    }

    private fun focusedEditable(): SemanticsNode? = allNodes().firstOrNull {
        it.config.getOrNull(SemanticsProperties.Focused) == true && it.config.contains(SemanticsActions.SetText)
    }

    private fun typeFocused(text: String): String {
        val f = focusedEditable() ?: return "NOT FOUND: no text field has focus"
        node(f).performTextInput(text)
        return "typed \"$text\""
    }

    private fun scroll(direction: String): String {
        val scrollables = restrictToTop(allNodes()).filter { it.config.contains(SemanticsActions.ScrollBy) }
        val target = scrollables.maxByOrNull { it.boundsInRoot.width * it.boundsInRoot.height }
            ?: return "nothing on this screen scrolls"
        withRunningClock { node(target).performTouchInput { if (direction == "up") swipeDown() else swipeUp() } }
        return "scrolled $direction"
    }

    private fun back(): String {
        val before = overlayRoots().size
        if (before > 0) {
            // Send Back to the topmost window (the pop-up), the way the system would.
            val top = windowViews().lastOrNull()?.first
            rule.runOnUiThread {
                val target = top ?: rule.activity.window.decorView
                val now = android.os.SystemClock.uptimeMillis()
                target.dispatchKeyEvent(android.view.KeyEvent(now, now, android.view.KeyEvent.ACTION_DOWN, android.view.KeyEvent.KEYCODE_BACK, 0))
                target.dispatchKeyEvent(android.view.KeyEvent(now, now, android.view.KeyEvent.ACTION_UP, android.view.KeyEvent.KEYCODE_BACK, 0))
            }
            settle()
            return if (overlayRoots().size < before) "pressed Back, the pop-up closed" else "pressed Back"
        }
        rule.runOnUiThread { rule.activity.onBackPressedDispatcher.onBackPressed() }
        return "pressed Back"
    }

    private fun pick(file: String?): String {
        val p = registry.pending ?: return "NOT FOUND: no picker or camera is open"
        registry.pending = null
        val context: Context = RuntimeEnvironment.getApplication()
        val contract = p.contract
        if (file == null) {
            if (contract is ActivityResultContracts.TakePicture) registry.dispatchResult(p.code, false)
            else registry.dispatchResult<Uri?>(p.code, null)
            return "closed the picker without choosing anything"
        }
        return when (contract) {
            is ActivityResultContracts.CreateDocument -> {
                val dest = File(outDir, "exports").also { it.mkdirs() }.let { File(it, file) }
                dest.createNewFile()
                registry.dispatchResult(p.code, Uri.fromFile(dest))
                settle()
                val content = runCatching { dest.readText() }.getOrDefault("")
                "saved the file as \"$file\" (${content.length} characters). Start of file: ${content.take(300).replace("\n", "\\n")}"
            }
            is ActivityResultContracts.TakePicture -> {
                val src = File(fixturesDir, file)
                File(context.filesDir, "camera_temp.jpg").let { src.copyTo(it, overwrite = true) }
                registry.dispatchResult(p.code, true)
                "took the photo ($file)"
            }
            else -> {
                val src = File(fixturesDir, file)
                val copy = File(context.cacheDir, "picked-${System.nanoTime()}-${src.name}")
                src.copyTo(copy, overwrite = true)
                registry.dispatchResult(p.code, Uri.fromFile(copy))
                "chose the file \"$file\""
            }
        }
    }

    private fun describePending(p: SimRegistry.Pending): String = when (p.contract) {
        is ActivityResultContracts.OpenDocument -> "the system file picker is open, asking for a file to open (use pick or cancelpicker)"
        is ActivityResultContracts.CreateDocument -> "the system save dialog is open, suggested file name \"${p.input}\" (use pick with a file name, or cancelpicker)"
        is ActivityResultContracts.PickVisualMedia -> "the system photo picker is open (use pick or cancelpicker)"
        is ActivityResultContracts.TakePicture -> "the camera is open (use pick with a photo, or cancelpicker)"
        else -> "another app or system screen is open"
    }

    private fun roleName(n: SemanticsNode): String? {
        val role = n.config.getOrNull(SemanticsProperties.Role)
        return when (role) {
            Role.Button -> "button"
            Role.Checkbox -> "checkbox"
            Role.Switch -> "switch"
            Role.RadioButton -> "radio"
            Role.Tab -> "tab"
            Role.Image -> "image"
            Role.DropdownList -> "dropdown"
            else -> when {
                n.config.contains(SemanticsActions.SetText) -> "field"
                n.config.contains(SemanticsActions.OnClick) -> "tappable"
                else -> null
            }
        }
    }

    private fun describeShort(n: SemanticsNode): String {
        val r = roleName(n) ?: "item"
        val l = labels(n).distinct().joinToString(" | ").take(80)
        return "$r \"$l\""
    }

    private fun tappableSummary(): String = restrictToTop(allNodes())
        .filter { it.config.contains(SemanticsActions.OnClick) }
        .map { labels(it).distinct().joinToString(" | ").take(40) }
        .filter { it.isNotBlank() }
        .distinct()
        .take(30)
        .joinToString("; ") { "\"$it\"" }

    private fun look(): String {
        val sb = StringBuilder()
        val rs = roots()
        val overlays = rs.filter { isOverlay(it) }
        val main = rs.filterNot { isOverlay(it) }
        val screenH = main.firstOrNull()?.boundsInRoot?.height ?: 2000f
        val density = RuntimeEnvironment.getApplication().resources.displayMetrics.density
        overlays.forEach { r ->
            sb.appendLine(if (isDialogRoot(r)) "== Dialog (covers the screen) ==" else "== Pop-up menu ==")
            describeTree(r, sb, Float.MAX_VALUE, density)
            sb.appendLine("== Behind it ==")
        }
        main.forEach { describeTree(it, sb, screenH, density) }
        return sb.toString().trimEnd()
    }

    private fun describeTree(root: SemanticsNode, sb: StringBuilder, screenH: Float, density: Float) {
        val all = mutableListOf<SemanticsNode>()
        walk(root, all)
        var belowNoted = false
        for (n in all) {
            val ls = labels(n).distinct()
            val role = roleName(n)
            val texts = n.config.getOrNull(SemanticsProperties.Text)?.map { it.text }?.filter { it.isNotBlank() }.orEmpty()
            val desc = n.config.getOrNull(SemanticsProperties.ContentDescription).orEmpty()
            val editable = n.config.getOrNull(SemanticsProperties.EditableText)?.text
            if (ls.isEmpty() && role == null) continue
            if (role == null && desc.isEmpty() && texts.isEmpty()) continue
            val b = n.boundsInRoot
            if (b.height <= 0f && b.width <= 0f) continue
            val off = b.top >= screenH - 1
            if (off && !belowNoted) {
                sb.appendLine("--- below this line you would need to scroll down to see ---")
                belowNoted = true
            }
            val flags = buildList {
                if (n.config.getOrNull(SemanticsProperties.Selected) == true) add("selected")
                when (n.config.getOrNull(SemanticsProperties.ToggleableState)) {
                    ToggleableState.On -> add("on")
                    ToggleableState.Off -> add("off")
                    ToggleableState.Indeterminate -> add("mixed")
                    null -> {}
                }
                if (n.config.getOrNull(SemanticsProperties.Disabled) != null) add("disabled")
                n.config.getOrNull(SemanticsProperties.Error)?.let { add("error: $it") }
                n.config.getOrNull(SemanticsProperties.StateDescription)?.let { add(it) }
                if (n.config.getOrNull(SemanticsProperties.Focused) == true) add("focused")
                if (b.top < 0 && b.bottom <= 0) add("scrolled out of view above")
            }
            val flagText = if (flags.isEmpty()) "" else " (" + flags.joinToString(", ") + ")"
            val line = when (role) {
                "field" -> {
                    val label = (desc + texts).distinct().joinToString(" | ")
                    "[field] $label = \"${editable.orEmpty()}\"$flagText"
                }
                null -> (desc + texts).distinct().joinToString(" | ") + flagText
                else -> "[$role] " + (desc + texts).distinct().joinToString(" | ") + flagText
            }
            sb.appendLine(line)
        }
    }

    @Suppress("UNCHECKED_CAST")
    private fun windowViews(): List<Pair<android.view.View, android.view.WindowManager.LayoutParams?>> = runCatching {
        val cls = Class.forName("android.view.WindowManagerGlobal")
        val global = cls.getMethod("getInstance").invoke(null)
        val views = cls.getDeclaredField("mViews").apply { isAccessible = true }.get(global) as List<android.view.View>
        val params = cls.getDeclaredField("mParams").apply { isAccessible = true }.get(global)
            as List<android.view.WindowManager.LayoutParams>
        views.mapIndexed { i, v -> v to params.getOrNull(i) }
    }.getOrDefault(emptyList())

    private fun screenshot(): String {
        shots += 1
        val name = "screen-$shots.png"
        val result = runCatching {
            val decor = rule.activity.window.decorView
            val w = decor.width
            val h = decor.height
            require(w > 0 && h > 0) { "window has no size" }
            val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bmp)
            canvas.drawColor(if (darkMode) 0xFF1C1B1F.toInt() else 0xFFFFFFFF.toInt())
            rule.runOnUiThread {
                decor.draw(canvas)
                for ((v, p) in windowViews()) {
                    if (v === decor || v.rootView === decor || !v.isShown || v.width == 0) continue
                    val dim = p != null && (p.flags and android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND) != 0
                    if (dim) canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), Paint().apply { color = 0x88000000.toInt() })
                    val centered = p == null || (p.gravity and android.view.Gravity.CENTER) == android.view.Gravity.CENTER ||
                        dim
                    val x = if (centered) (w - v.width) / 2f else (p?.x ?: 0).toFloat()
                    val y = if (centered) (h - v.height) / 2f else (p?.y ?: 0).toFloat()
                    canvas.save()
                    canvas.translate(x.coerceIn(0f, (w - v.width).toFloat().coerceAtLeast(0f)), y.coerceIn(0f, (h - v.height).toFloat().coerceAtLeast(0f)))
                    v.draw(canvas)
                    canvas.restore()
                }
            }
            File(outDir, name).outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
            name
        }.getOrElse { "unavailable (${it::class.simpleName}: ${it.message?.take(120)})" }
        return result
    }
}

fun seedToRefill(r: SeedRefill, today: LocalDate): Refill = Refill(
    date = today.minusDays(r.daysAgo),
    volume = r.volume,
    distance = r.distance,
    cost = r.cost,
    distanceUnit = runCatching { DistanceUnit.valueOf(r.distanceUnit) }.getOrDefault(DistanceUnit.KM),
    volumeUnit = runCatching { VolumeUnit.valueOf(r.volumeUnit) }.getOrDefault(VolumeUnit.LITER),
    currency = r.currency,
    octane = r.octane,
    station = r.station,
    odometer = r.odometer,
    fullTank = r.fullTank,
    missedPrevious = r.missedPrevious,
    note = r.note,
)
