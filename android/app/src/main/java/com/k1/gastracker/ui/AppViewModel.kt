package com.k1.gastracker.ui

import android.app.Application
import android.content.Context
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.k1.gastracker.core.ConvertedCost
import com.k1.gastracker.R
import com.k1.gastracker.core.DistanceUnit
import com.k1.gastracker.core.EconomyUnit
import com.k1.gastracker.core.OcrTarget
import com.k1.gastracker.core.PhotoDraft
import com.k1.gastracker.core.Refill
import com.k1.gastracker.core.VolumeUnit
import com.k1.gastracker.core.buildDataset
import com.k1.gastracker.core.classifyPhoto
import com.k1.gastracker.core.economyByRefill
import com.k1.gastracker.core.economySegments
import com.k1.gastracker.core.extractOdometer
import com.k1.gastracker.core.extractVolumeAndCost
import com.k1.gastracker.core.inferDistanceFromOdometer
import com.k1.gastracker.data.BitmapSampler
import com.k1.gastracker.data.FxRepository
import com.k1.gastracker.data.PhotoCache
import com.k1.gastracker.data.RefillLoadResult
import com.k1.gastracker.data.RefillStore
import com.k1.gastracker.data.TesseractOcr
import com.k1.gastracker.data.refillsToCsv
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.time.LocalDate

data class UiState(
    val refills: List<Refill> = emptyList(),
    val homeCurrency: String = "EUR",
    val lastDistanceUnit: DistanceUnit = DistanceUnit.KM,
    val lastVolumeUnit: VolumeUnit = VolumeUnit.LITER,
    val displayDistanceUnit: DistanceUnit = DistanceUnit.KM,
    val displayVolumeUnit: VolumeUnit = VolumeUnit.LITER,
    val lastInputCurrency: String = "EUR",
    val editingRefill: Refill? = null,
    val photoDrafts: List<PhotoDraft> = emptyList(),
    val photoLoading: Boolean = false,
    val photoError: String? = null,
    val convertedCosts: Map<Refill, ConvertedCost> = emptyMap(),
    val fxLoading: Boolean = false,
    val fxError: String? = null,
    val fxUnavailableCount: Int = 0,
    val storageError: String? = null,
    val historyWritable: Boolean = true,
    val recoveredFromBackup: Boolean = false,
    val importMessage: String? = null,
    val importFailed: Boolean = false,
    val economyUnit: EconomyUnit = EconomyUnit.L_PER_100_KM,
    val firstRunDone: Boolean = true,
    val message: UiMessage? = null,
    val pendingImport: PendingImport? = null,
    val navigateToTab: Int? = null,
)

data class UiMessage(val id: Long, val text: String, val undoDelete: Boolean = false)

data class PendingImport(val text: String, val incoming: Int, val current: Int)

fun segmentLPer100For(refill: Refill, refills: List<Refill>): Double? =
    if (!refill.fullTank) null else economyByRefill(refills)[refill]

class AppViewModel internal constructor(
    application: Application,
    private val store: RefillStore,
    private val fxRepo: FxRepository,
    private val photoCache: PhotoCache,
) : AndroidViewModel(application), GasTrackerActions {
    constructor(application: Application) : this(
        application,
        RefillStore(application.filesDir),
        FxRepository(File(application.filesDir, "fx_cache.json")),
        PhotoCache(application),
    )

    private val prefs = application.getSharedPreferences("gastracker", Context.MODE_PRIVATE)
    private var fxJob: Job? = null
    private var messageCounter = 0L
    private var lastDeleted: Refill? = null
    private var lastDeletedIndex = -1
    private var preEditUnits: Triple<DistanceUnit, VolumeUnit, String>? = null

    private val _state = MutableStateFlow(
        initialState(
            prefs = prefs,
            photoDrafts = photoCache.load(),
            load = store.load(),
        )
    )

    val state: StateFlow<UiState> = _state.asStateFlow()

    init {
        refreshFx()
    }

    override fun setHomeCurrency(currency: String) {
        // New fill-ups are usually paid in the home currency, so the log form follows it.
        _state.update { it.copy(homeCurrency = currency, lastInputCurrency = if (it.editingRefill == null) currency else it.lastInputCurrency) }
        persistPrefs()
        refreshFx()
    }

    override fun setDistanceUnit(unit: DistanceUnit) {
        _state.update { it.copy(lastDistanceUnit = unit) }
        persistPrefs()
    }

    override fun setVolumeUnit(unit: VolumeUnit) {
        _state.update { it.copy(lastVolumeUnit = unit) }
        persistPrefs()
    }

    override fun setInputCurrency(currency: String) {
        _state.update { it.copy(lastInputCurrency = currency) }
        persistPrefs()
    }

    override fun setDisplayDistanceUnit(unit: DistanceUnit) {
        _state.update { it.copy(displayDistanceUnit = unit, lastDistanceUnit = unit) }
        persistPrefs()
    }

    override fun setDisplayVolumeUnit(unit: VolumeUnit) {
        _state.update { it.copy(displayVolumeUnit = unit, lastVolumeUnit = unit) }
        persistPrefs()
    }

    override fun setEconomyUnit(unit: EconomyUnit) {
        _state.update { it.copy(economyUnit = unit) }
        persistPrefs()
    }

    override fun finishFirstRun() {
        _state.update { it.copy(firstRunDone = true, lastInputCurrency = it.homeCurrency) }
        persistPrefs()
        refreshFx()
    }

    override fun dismissMessage() {
        _state.update { it.copy(message = null) }
    }

    override fun consumeNavigation() {
        _state.update { it.copy(navigateToTab = null) }
    }

    override fun undoDelete() {
        val refill = lastDeleted ?: return
        if (!_state.value.historyWritable) return
        lastDeleted = null
        _state.update {
            val list = it.refills.toMutableList()
            list.add(lastDeletedIndex.coerceIn(0, list.size), refill)
            it.copy(refills = list, message = null)
        }
        persistRefills()
        refreshFx()
    }

    private fun post(text: String, undoDelete: Boolean = false) {
        messageCounter += 1
        _state.update { it.copy(message = UiMessage(messageCounter, text, undoDelete)) }
    }

    private fun str(id: Int, vararg args: Any): String = getApplication<Application>().getString(id, *args)

    override fun startEditing(refill: Refill) {
        clearPhotoDrafts()
        if (_state.value.editingRefill == null) {
            val s = _state.value
            preEditUnits = Triple(s.lastDistanceUnit, s.lastVolumeUnit, s.lastInputCurrency)
        }
        _state.update {
            it.copy(
                editingRefill = refill,
                lastDistanceUnit = refill.distanceUnit,
                lastVolumeUnit = refill.volumeUnit,
                lastInputCurrency = refill.currency,
            )
        }
    }

    override fun cancelEditing() {
        clearPhotoDrafts()
        _state.update { it.copy(editingRefill = null) }
        restorePreEditUnits()
    }

    private fun restorePreEditUnits() {
        val units = preEditUnits ?: return
        preEditUnits = null
        _state.update {
            it.copy(lastDistanceUnit = units.first, lastVolumeUnit = units.second, lastInputCurrency = units.third)
        }
    }

    override suspend fun convertedCosts(targetCurrency: String): Map<Refill, ConvertedCost> {
        return fxRepo.convertedCosts(_state.value.refills, targetCurrency).costs
    }

    override fun saveRefill(refill: Refill) {
        if (!_state.value.historyWritable) return
        val wasEditing = _state.value.editingRefill != null
        _state.update { current ->
            val old = current.editingRefill
            val list = if (old != null) {
                current.refills.map { if (it == old) refill else it }
            } else {
                current.refills + refill
            }
            current.copy(
                refills = list,
                editingRefill = null,
                firstRunDone = true,
                navigateToTab = if (old != null) 2 else current.navigateToTab,
            )
        }
        clearPhotoDrafts()
        if (wasEditing) restorePreEditUnits()
        persistRefills()
        persistPrefs()
        refreshFx()
        val s = _state.value
        val economy = segmentLPer100For(refill, s.refills)
        val text = when {
            wasEditing -> str(R.string.msg_updated)
            economy != null -> str(R.string.msg_saved_economy, formatEconomy(economy, s.economyUnit))
            !refill.fullTank -> str(R.string.msg_saved_partial)
            refill.missedPrevious -> str(R.string.msg_saved_missed)
            s.refills.size == 1 -> str(R.string.msg_saved_first)
            else -> str(R.string.msg_saved)
        }
        post(text)
    }

    override fun deleteRefill(refill: Refill) {
        if (!_state.value.historyWritable) return
        lastDeletedIndex = _state.value.refills.indexOf(refill)
        _state.update { current ->
            current.copy(
                refills = current.refills - refill,
                editingRefill = if (current.editingRefill == refill) null else current.editingRefill,
            )
        }
        lastDeleted = refill
        persistRefills()
        refreshFx()
        post(str(R.string.msg_deleted, formatDate(refill.date)), undoDelete = true)
    }

    override fun processPhoto(uri: Uri) {
        viewModelScope.launch(Dispatchers.IO) {
            _state.update { it.copy(photoLoading = true, photoError = null) }
            var bitmap: android.graphics.Bitmap? = null
            val result = runCatching {
                val context = getApplication<Application>()
                val image = context.contentResolver.openInputStream(uri)?.use { stream ->
                    BitmapSampler.decode(stream)
                } ?: throw IllegalArgumentException("could not decode image")
                bitmap = image
                val ocr = TesseractOcr(context)
                val text = try {
                    ocr.recognize(image)
                } finally {
                    ocr.close()
                }
                val target = classifyPhoto(text)
                val path = photoCache.saveImage(image)
                val draft = when (target) {
                    OcrTarget.PUMP -> {
                        val (volume, cost) = extractVolumeAndCost(text, _state.value.lastInputCurrency)
                        PhotoDraft(
                            target = target,
                            imagePath = path,
                            rawText = text,
                            volume = volume,
                            cost = cost,
                        )
                    }
                    OcrTarget.ODOMETER -> {
                        val odometer = extractOdometer(text)
                        val distanceKm = odometer?.let {
                            inferDistanceFromOdometer(
                                currentOdometer = it,
                                currentDate = LocalDate.now(),
                                currentUnit = _state.value.lastDistanceUnit,
                                refills = _state.value.refills,
                            )
                        }
                        PhotoDraft(
                            target = target,
                            imagePath = path,
                            rawText = text,
                            odometer = odometer,
                            distanceKm = distanceKm,
                        )
                    }
                    OcrTarget.RECEIPT -> {
                        val (volume, cost) = extractVolumeAndCost(text, _state.value.lastInputCurrency)
                        PhotoDraft(
                            target = target,
                            imagePath = path,
                            rawText = text,
                            volume = volume,
                            cost = cost,
                        )
                    }
                }
                photoCache.append(draft)
            }
            bitmap?.recycle()
            withContext(Dispatchers.Main) {
                result.fold(
                    onSuccess = { drafts ->
                        _state.update { it.copy(photoDrafts = drafts, photoLoading = false, photoError = null) }
                    },
                    onFailure = { e ->
                        _state.update { it.copy(photoLoading = false, photoError = e.message ?: "OCR failed") }
                    }
                )
            }
        }
    }

    override fun deletePhotoDraft(draft: PhotoDraft) {
        val drafts = photoCache.delete(draft)
        _state.update { it.copy(photoDrafts = drafts) }
    }

    override fun clearPhotoDrafts() {
        photoCache.clear()
        _state.update { it.copy(photoDrafts = emptyList(), photoError = null) }
    }

    override fun retryFx() {
        refreshFx()
    }

    override fun retryLoad() {
        applyLoad(store.load())
        refreshFx()
    }

    override fun exportHistory(uri: Uri) {
        val text = if (store.canSave()) {
            store.exportJson(_state.value.refills)
        } else {
            store.rawText() ?: return
        }
        writeTo(uri, text, R.string.msg_exported)
    }

    override fun exportCsv(uri: Uri) {
        writeTo(uri, refillsToCsv(_state.value.refills), R.string.msg_exported_csv)
    }

    private fun writeTo(uri: Uri, text: String, successMessage: Int) {
        val ok = runCatching {
            getApplication<Application>().contentResolver.openOutputStream(uri)?.use { out ->
                out.write(text.toByteArray())
            } ?: error("no output")
        }.isSuccess
        post(if (ok) str(successMessage, _state.value.refills.size) else str(R.string.msg_export_failed))
    }

    override fun importHistory(uri: Uri) {
        // A new restore replaces the result of the last one on screen.
        _state.update { it.copy(importMessage = null, importFailed = false) }
        val text = runCatching {
            getApplication<Application>().contentResolver.openInputStream(uri)?.use { input ->
                input.readBytes().decodeToString()
            }
        }.getOrNull()
        if (text == null) {
            _state.update { it.copy(importMessage = str(R.string.import_unreadable), importFailed = true) }
            return
        }
        when (val parsed = store.parse(text)) {
            is RefillLoadResult.Loaded -> {
                val current = _state.value
                if (current.historyWritable && current.refills.isNotEmpty()) {
                    _state.update {
                        it.copy(pendingImport = PendingImport(text, parsed.refills.size, current.refills.size))
                    }
                } else {
                    applyImport(text)
                }
            }
            is RefillLoadResult.Failed, RefillLoadResult.Missing -> {
                _state.update { it.copy(importMessage = str(R.string.import_failed), importFailed = true) }
            }
        }
    }

    override fun confirmImport(combine: Boolean) {
        val pending = _state.value.pendingImport ?: return
        _state.update { it.copy(pendingImport = null) }
        if (!combine) {
            applyImport(pending.text)
            return
        }
        val incoming = (store.parse(pending.text) as? RefillLoadResult.Loaded)?.refills ?: run {
            _state.update { it.copy(importMessage = str(R.string.import_failed), importFailed = true) }
            return
        }
        val current = _state.value.refills
        val added = incoming.filter { it !in current }
        _state.update { it.copy(refills = current + added, firstRunDone = true) }
        persistRefills()
        persistPrefs()
        refreshFx()
        post(str(R.string.import_combined, added.size, incoming.size - added.size))
    }

    override fun cancelImport() {
        _state.update { it.copy(pendingImport = null) }
        post(str(R.string.import_cancelled))
    }

    private fun applyImport(text: String) {
        val result = store.restoreFromImport(text)
        if (result is RefillLoadResult.Loaded) {
            applyLoad(result)
            _state.update { it.copy(importMessage = null, importFailed = false, firstRunDone = true) }
            persistPrefs()
            refreshFx()
            post(str(R.string.import_done, result.refills.size))
        } else {
            _state.update { it.copy(importMessage = str(R.string.import_failed), importFailed = true) }
        }
    }

    override fun dismissStorageBanner() {
        _state.update { it.copy(recoveredFromBackup = false, importMessage = null, importFailed = false) }
    }

    private fun refreshFx() {
        fxJob?.cancel()
        fxJob = viewModelScope.launch {
            _state.update { it.copy(fxLoading = true, fxError = null) }
            val current = _state.value
            val result = runCatching { fxRepo.convertedCosts(current.refills, current.homeCurrency) }
            if (!isActive) return@launch
            result.fold(
                onSuccess = { conversion ->
                    _state.update {
                        it.copy(
                            fxLoading = false,
                            convertedCosts = conversion.costs,
                            fxError = conversion.error,
                            fxUnavailableCount = conversion.unavailableCount,
                        )
                    }
                },
                onFailure = { e ->
                    if (e is kotlinx.coroutines.CancellationException) throw e
                    _state.update { it.copy(fxLoading = false, fxError = e.message ?: "exchange rates failed") }
                },
            )
        }
    }

    private fun persistPrefs() {
        val s = _state.value
        prefs.edit()
            .putString("home_currency", s.homeCurrency)
            .putString("distance_unit", s.lastDistanceUnit.name)
            .putString("volume_unit", s.lastVolumeUnit.name)
            .putString("input_currency", s.lastInputCurrency)
            .putString("economy_unit", s.economyUnit.name)
            .putString("display_distance_unit", s.displayDistanceUnit.name)
            .putString("display_volume_unit", s.displayVolumeUnit.name)
            .putBoolean("first_run_done", s.firstRunDone)
            .apply()
    }

    private fun persistRefills() {
        val s = _state.value
        if (!s.historyWritable) return
        store.save(s.refills)
    }

    private fun applyLoad(result: RefillLoadResult) {
        _state.update { current -> overlayLoad(current, result) }
    }
}

private fun initialState(
    prefs: android.content.SharedPreferences,
    photoDrafts: List<PhotoDraft>,
    load: RefillLoadResult,
): UiState {
    val defaults = localeDefaults()
    val distance = prefs.get("distance_unit", defaults.distance)
    val volume = prefs.get("volume_unit", defaults.volume)
    val home = prefs.getString("home_currency", null) ?: defaults.currency
    val displayDistance = prefs.get("display_distance_unit", distance)
    val displayVolume = prefs.get("display_volume_unit", volume)
    val base = UiState(
        homeCurrency = home,
        lastDistanceUnit = distance,
        lastVolumeUnit = volume,
        displayDistanceUnit = displayDistance,
        displayVolumeUnit = displayVolume,
        lastInputCurrency = prefs.getString("input_currency", null) ?: home,
        economyUnit = prefs.getString("economy_unit", null)
            ?.let { runCatching { EconomyUnit.valueOf(it) }.getOrNull() }
            ?: defaultEconomyUnit(displayDistance, displayVolume),
        firstRunDone = prefs.getBoolean("first_run_done", false) || prefs.contains("home_currency"),
        photoDrafts = photoDrafts,
    )
    return overlayLoad(base, load)
}

private fun overlayLoad(current: UiState, load: RefillLoadResult): UiState = when (load) {
    is RefillLoadResult.Loaded -> current.copy(
        refills = load.refills,
        firstRunDone = current.firstRunDone || load.refills.isNotEmpty(),
        historyWritable = true,
        storageError = null,
        recoveredFromBackup = load.recoveredFromBackup,
    )
    RefillLoadResult.Missing -> current.copy(
        refills = emptyList(),
        historyWritable = true,
        storageError = null,
        recoveredFromBackup = false,
    )
    is RefillLoadResult.Failed -> current.copy(
        refills = emptyList(),
        historyWritable = false,
        storageError = load.message,
        recoveredFromBackup = false,
    )
}

private fun android.content.SharedPreferences.get(key: String, default: DistanceUnit): DistanceUnit =
    getString(key, null)?.let { runCatching { DistanceUnit.valueOf(it) }.getOrNull() } ?: default

private fun android.content.SharedPreferences.get(key: String, default: VolumeUnit): VolumeUnit =
    getString(key, null)?.let { runCatching { VolumeUnit.valueOf(it) }.getOrNull() } ?: default


data class LocaleDefaults(val distance: DistanceUnit, val volume: VolumeUnit, val currency: String)

fun localeDefaults(locale: java.util.Locale = java.util.Locale.getDefault()): LocaleDefaults {
    val currency = runCatching { java.util.Currency.getInstance(locale).currencyCode }.getOrNull()
        ?.takeIf { it in com.k1.gastracker.core.SUPPORTED_CURRENCIES } ?: "EUR"
    return when (locale.country) {
        "US" -> LocaleDefaults(DistanceUnit.MILE, VolumeUnit.GALLON, "USD")
        "GB" -> LocaleDefaults(DistanceUnit.MILE, VolumeUnit.LITER, "GBP")
        else -> LocaleDefaults(DistanceUnit.KM, VolumeUnit.LITER, currency)
    }
}
