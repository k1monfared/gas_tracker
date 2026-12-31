package com.k1.gastracker.ui

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.k1.gastracker.R
import com.k1.gastracker.core.DistanceUnit
import com.k1.gastracker.core.EconomyUnit
import com.k1.gastracker.core.OcrTarget
import com.k1.gastracker.core.PhotoDraft
import com.k1.gastracker.core.Refill
import com.k1.gastracker.core.SUPPORTED_CURRENCIES
import com.k1.gastracker.core.VolumeUnit
import com.k1.gastracker.core.fromKm
import com.k1.gastracker.core.pastAverageEfficiency
import com.k1.gastracker.core.previousOdometerForDate
import com.k1.gastracker.ui.components.Selector
import kotlinx.coroutines.launch
import java.io.File
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset

private const val FIELD_VOLUME = "volume"
private const val FIELD_PRICE = "price"
private const val FIELD_COST = "cost"
private const val DAY_MS = 24L * 60 * 60 * 1000

private fun loadThumbnail(path: String): Bitmap? = runCatching {
    val options = BitmapFactory.Options().apply { inSampleSize = 8 }
    BitmapFactory.decodeFile(path, options)
}.getOrNull()

@OptIn(ExperimentalLayoutApi::class, androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun LogScreen(state: UiState, actions: GasTrackerActions) {
    val context = LocalContext.current
    val today = LocalDate.now()

    val cameraFile = remember { File(context.filesDir, "camera_temp.jpg") }
    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { ok ->
        if (ok) {
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", cameraFile)
            actions.processPhoto(uri)
        }
    }
    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) actions.processPhoto(uri)
    }

    var dateIso by rememberSaveable { mutableStateOf(today.toString()) }
    var odometerText by rememberSaveable { mutableStateOf("") }
    var distanceText by rememberSaveable { mutableStateOf("") }
    var volumeText by rememberSaveable { mutableStateOf("") }
    var priceText by rememberSaveable { mutableStateOf("") }
    var costText by rememberSaveable { mutableStateOf("") }
    var autoField by rememberSaveable { mutableStateOf("") }
    var fullTank by rememberSaveable { mutableStateOf(true) }
    var missedPrevious by rememberSaveable { mutableStateOf(false) }
    var stationText by rememberSaveable { mutableStateOf("") }
    var octaneText by rememberSaveable { mutableStateOf("") }
    var noteText by rememberSaveable { mutableStateOf("") }
    var showDetails by rememberSaveable { mutableStateOf(false) }
    var showPhotos by rememberSaveable { mutableStateOf(false) }
    var showPicker by rememberSaveable { mutableStateOf(false) }
    var warning by rememberSaveable { mutableStateOf("") }
    var warningCurrent by rememberSaveable { mutableDoubleStateOf(0.0) }
    var warningAverage by rememberSaveable { mutableDoubleStateOf(0.0) }
    var dateError by rememberSaveable { mutableStateOf<String?>(null) }
    var volumeError by rememberSaveable { mutableStateOf<String?>(null) }
    var odometerError by rememberSaveable { mutableStateOf<String?>(null) }
    var costError by rememberSaveable { mutableStateOf<String?>(null) }
    var octaneError by rememberSaveable { mutableStateOf<String?>(null) }
    var appliedDraftCount by rememberSaveable { mutableIntStateOf(0) }

    val scroll = rememberScrollState()
    val scope = androidx.compose.runtime.rememberCoroutineScope()
    val editing = state.editingRefill
    val date = runCatching { LocalDate.parse(dateIso) }.getOrDefault(today)
    val relevantRefills = editing?.let { state.refills - it } ?: state.refills
    val previousOdometer = remember(date, relevantRefills, state.lastDistanceUnit) {
        previousOdometerForDate(date, state.lastDistanceUnit, relevantRefills)
    }
    val distanceLabel = state.lastDistanceUnit.label
    val tooLowText = stringResource(
        R.string.odometer_too_low_v2,
        formatNumber(previousOdometer ?: 0.0, 1),
        distanceLabel,
    )
    val amountInvalid = stringResource(R.string.amount_invalid)
    val costInvalid = stringResource(R.string.cost_invalid)
    val octaneInvalid = stringResource(R.string.octane_invalid)
    val dateFuture = stringResource(R.string.date_future)

    val stations = remember(state.refills) {
        state.refills.mapNotNull { it.station?.trim()?.takeIf { s -> s.isNotEmpty() } }
            .groupingBy { it }.eachCount()
            .entries.sortedByDescending { it.value }
            .map { it.key }
            .take(4)
    }

    val typicalPrice = remember(state.refills, state.lastInputCurrency, state.lastVolumeUnit) {
        val prices = state.refills
            .filter { it.currency == state.lastInputCurrency && it.volumeUnit == state.lastVolumeUnit && it.cost != null }
            .map { it.cost!! / it.volume }
        if (prices.isEmpty()) null else prices.sorted()[prices.size / 2]
    }
    val enteredPrice = parseNumber(priceText)
    val priceLooksHigh = enteredPrice != null && autoField != FIELD_PRICE &&
        ((typicalPrice != null && enteredPrice > typicalPrice * 5) || (typicalPrice == null && enteredPrice > 30))

    fun isDuplicate(refill: Refill): Boolean = relevantRefills.any { other ->
        other.date == refill.date && (
            (refill.odometer != null && other.odometer == refill.odometer) ||
                (other.volume == refill.volume && other.cost == refill.cost)
            )
    }

    fun textOf(field: String): String = when (field) {
        FIELD_VOLUME -> volumeText
        FIELD_PRICE -> priceText
        else -> costText
    }

    fun setText(field: String, value: String) {
        when (field) {
            FIELD_VOLUME -> volumeText = value
            FIELD_PRICE -> priceText = value
            else -> costText = value
        }
    }

    fun recompute(edited: String) {
        if (autoField == edited) autoField = ""
        if (parseNumber(textOf(edited)) == null && autoField.isNotEmpty()) {
            setText(autoField, "")
            autoField = ""
            return
        }
        val v = parseNumber(volumeText)?.takeIf { it > 0 }
        val p = parseNumber(priceText)?.takeIf { it > 0 }
        val c = parseNumber(costText)?.takeIf { it >= 0 }
        fun free(f: String) = autoField == f || textOf(f).isBlank()
        val target = when (edited) {
            FIELD_VOLUME -> when {
                v != null && p != null && free(FIELD_COST) -> FIELD_COST
                v != null && c != null && free(FIELD_PRICE) -> FIELD_PRICE
                else -> null
            }
            FIELD_PRICE -> when {
                p != null && v != null && free(FIELD_COST) -> FIELD_COST
                p != null && c != null && free(FIELD_VOLUME) -> FIELD_VOLUME
                else -> null
            }
            else -> when {
                c != null && v != null && free(FIELD_PRICE) -> FIELD_PRICE
                c != null && p != null && free(FIELD_VOLUME) -> FIELD_VOLUME
                else -> null
            }
        } ?: return
        val value = when (target) {
            FIELD_COST -> fieldNumber(v!! * p!!, 2)
            FIELD_PRICE -> fieldNumber(c!! / v!!, 3)
            else -> fieldNumber(c!! / p!!, 2)
        }
        setText(target, value)
        autoField = target
    }

    fun syncFromDistance() {
        val distance = parseNumber(distanceText)
        if (distance != null && distance >= 0 && previousOdometer != null) {
            odometerText = fieldNumber(previousOdometer + distance, 1)
            odometerError = null
        }
    }

    fun syncFromOdometer() {
        val odometer = parseNumber(odometerText)
        if (odometer != null && previousOdometer != null) {
            if (odometer < previousOdometer) {
                odometerError = tooLowText
                distanceText = ""
            } else {
                odometerError = null
                distanceText = fieldNumber(odometer - previousOdometer, 1)
            }
        } else {
            odometerError = null
        }
    }

    fun clearForm() {
        dateIso = LocalDate.now().toString()
        odometerText = ""
        distanceText = ""
        volumeText = ""
        priceText = ""
        costText = ""
        autoField = ""
        fullTank = true
        missedPrevious = false
        stationText = ""
        octaneText = ""
        noteText = ""
        dateError = null
        volumeError = null
        odometerError = null
        costError = null
        octaneError = null
        warning = ""
    }

    fun applyDraft(draft: PhotoDraft) {
        draft.volume?.let {
            volumeText = fieldNumber(it, 2)
            recompute(FIELD_VOLUME)
        }
        draft.cost?.let {
            costText = fieldNumber(it, 2)
            recompute(FIELD_COST)
        }
        draft.odometer?.let { odo ->
            odometerText = fieldNumber(odo, 1)
            syncFromOdometer()
        }
        draft.distanceKm?.let { distanceText = fieldNumber(fromKm(it, state.lastDistanceUnit), 1) }
    }

    fun buildRefill(markMissed: Boolean): Refill? {
        val volume = parseNumber(volumeText)
        val distance = parseNumber(distanceText)
        val odometer = parseNumber(odometerText)
        val cost = if (costText.isBlank()) null else parseNumber(costText)
        val octane = if (octaneText.isBlank()) null else octaneText.trim().toIntOrNull()
        val odometerTooLow = odometer != null && previousOdometer != null && odometer < previousOdometer
        dateError = if (date.isAfter(LocalDate.now())) dateFuture else null
        volumeError = if (volume == null || volume <= 0) amountInvalid else null
        odometerError = if (odometerTooLow) tooLowText else null
        costError = if (costText.isNotBlank() && (cost == null || cost < 0)) costInvalid else null
        octaneError = if (octaneText.isNotBlank() && (octane == null || octane < 0)) octaneInvalid else null
        if (dateError != null || volumeError != null || odometerError != null || costError != null || octaneError != null) {
            scope.launch { scroll.animateScrollTo(0) }
            return null
        }
        return Refill(
            date = date,
            volume = volume!!,
            distance = distance?.takeIf { it > 0 },
            odometer = odometer?.takeIf { it > 0 },
            cost = cost,
            distanceUnit = state.lastDistanceUnit,
            volumeUnit = state.lastVolumeUnit,
            currency = state.lastInputCurrency,
            octane = octane,
            station = stationText.trim().takeIf { it.isNotEmpty() },
            fullTank = fullTank,
            missedPrevious = missedPrevious || markMissed,
            note = noteText.trim().takeIf { it.isNotEmpty() },
        )
    }

    fun save(force: Boolean, markMissed: Boolean, allowDuplicate: Boolean = false) {
        val refill = buildRefill(markMissed) ?: return
        if (!allowDuplicate && !force && isDuplicate(refill)) {
            warning = "duplicate"
            return
        }
        if (!force && refill.fullTank && !refill.missedPrevious) {
            val current = segmentLPer100For(refill, relevantRefills + refill)
            val average = pastAverageEfficiency(relevantRefills)
            if (current != null && average != null) {
                if (current > average * 1.5) {
                    warning = "high"
                    warningCurrent = current
                    warningAverage = average
                    return
                }
                if (current < average * 0.6) {
                    warning = "low"
                    warningCurrent = current
                    warningAverage = average
                    return
                }
            }
        }
        warning = ""
        actions.saveRefill(refill)
        clearForm()
    }

    LaunchedEffect(editing) {
        val source = editing ?: return@LaunchedEffect
        dateIso = source.date.toString()
        odometerText = source.odometer?.let { fieldNumber(it, 1) } ?: ""
        val prevOdo = previousOdometerForDate(source.date, source.distanceUnit, state.refills - source)
        distanceText = source.distance?.let { fieldNumber(it, 1) }
            ?: source.odometer?.let { odo -> prevOdo?.takeIf { odo >= it }?.let { fieldNumber(odo - it, 1) } }
            ?: ""
        volumeText = fieldNumber(source.volume, 3)
        costText = source.cost?.let { fieldNumber(it, 2) } ?: ""
        priceText = source.cost?.let { fieldNumber(it / source.volume, 3) } ?: ""
        autoField = if (source.cost != null) FIELD_PRICE else ""
        fullTank = source.fullTank
        missedPrevious = source.missedPrevious
        stationText = source.station ?: ""
        octaneText = source.octane?.toString() ?: ""
        noteText = source.note ?: ""
        showDetails = source.octane != null || !source.note.isNullOrBlank()
        dateError = null
        volumeError = null
        odometerError = null
        costError = null
        octaneError = null
    }

    LaunchedEffect(state.photoDrafts.size) {
        if (state.editingRefill != null) return@LaunchedEffect
        val drafts = state.photoDrafts
        if (drafts.isEmpty()) {
            appliedDraftCount = 0
            return@LaunchedEffect
        }
        drafts.drop(appliedDraftCount).forEach { applyDraft(it) }
        appliedDraftCount = drafts.size
    }

    if (showPicker) {
        val pickerState = androidx.compose.material3.rememberDatePickerState(
            initialSelectedDateMillis = date.toEpochDay() * DAY_MS,
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean =
                    utcTimeMillis <= LocalDate.now().toEpochDay() * DAY_MS
            },
        )
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(onClick = {
                    pickerState.selectedDateMillis?.let {
                        dateIso = Instant.ofEpochMilli(it).atZone(ZoneOffset.UTC).toLocalDate().toString()
                        dateError = null
                    }
                    showPicker = false
                }) { Text(stringResource(R.string.ok)) }
            },
            dismissButton = {
                TextButton(onClick = { showPicker = false }) { Text(stringResource(R.string.cancel)) }
            },
        ) {
            DatePicker(state = pickerState)
        }
    }

    if (warning == "duplicate") {
        AlertDialog(
            onDismissRequest = { warning = "" },
            title = { Text(stringResource(R.string.duplicate_title)) },
            text = { Text(stringResource(R.string.duplicate_body, formatDate(date))) },
            confirmButton = {
                TextButton(onClick = { save(force = false, markMissed = false, allowDuplicate = true) }) {
                    Text(stringResource(R.string.save_anyway))
                }
            },
            dismissButton = {
                TextButton(onClick = { warning = "" }) { Text(stringResource(R.string.go_back)) }
            },
        )
    }

    if (warning == "high" || warning == "low") {
        val currentText = formatEconomy(warningCurrent, state.economyUnit)
        val averageText = formatEconomy(warningAverage, state.economyUnit)
        val high = warning == "high"
        AlertDialog(
            onDismissRequest = { warning = "" },
            title = { Text(stringResource(if (high) R.string.high_use_title else R.string.low_use_title)) },
            text = {
                Text(
                    stringResource(
                        if (high) R.string.high_use_body else R.string.low_use_body,
                        currentText,
                        averageText,
                    ),
                )
            },
            confirmButton = {
                Column(horizontalAlignment = Alignment.End) {
                    if (high) {
                        TextButton(onClick = { save(force = true, markMissed = true) }) {
                            Text(stringResource(R.string.mark_missed_save))
                        }
                    }
                    TextButton(onClick = { save(force = true, markMissed = false) }) {
                        Text(stringResource(R.string.save_as_is))
                    }
                    TextButton(onClick = { warning = "" }) { Text(stringResource(R.string.go_back)) }
                }
            },
        )
    }

    Column(Modifier.fillMaxSize()) {
    Column(
        Modifier
            .fillMaxWidth()
            .weight(1f)
            .verticalScroll(scroll)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        if (!state.historyWritable) {
            Text(
                stringResource(R.string.history_locked),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
            )
        }

        if (!state.firstRunDone && editing == null && state.refills.isEmpty()) {
            FirstRunCard(state, actions)
        }

        if (editing != null) {
            Text(
                stringResource(R.string.log_title_edit, formatDate(editing.date)),
                style = MaterialTheme.typography.titleMedium,
            )
        } else {
            Text(stringResource(R.string.log_title_new), style = MaterialTheme.typography.titleMedium)
        }

        OutlinedButton(
            onClick = { showPicker = true },
            modifier = Modifier.fillMaxWidth().height(48.dp),
        ) {
            Text(stringResource(R.string.date_label) + ": " + formatDate(date))
        }
        dateError?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall) }

        OutlinedTextField(
            value = odometerText,
            onValueChange = {
                odometerText = it
                syncFromOdometer()
            },
            label = { Text(stringResource(R.string.odometer_label)) },
            isError = odometerError != null,
            supportingText = {
                Text(
                    odometerError ?: if (previousOdometer != null) {
                        stringResource(R.string.odometer_previous_v2, formatNumber(previousOdometer, 1), distanceLabel)
                    } else {
                        stringResource(R.string.odometer_first)
                    },
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal, imeAction = ImeAction.Next),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                Selector(
                    selected = state.lastDistanceUnit,
                    options = DistanceUnit.entries,
                    label = { it.label },
                    onSelect = { actions.setDistanceUnit(it) },
                    name = stringResource(R.string.unit_name_distance),
                )
            },
        )
        OutlinedTextField(
            value = distanceText,
            onValueChange = {
                distanceText = it
                syncFromDistance()
            },
            label = { Text(stringResource(R.string.trip_label)) },
            supportingText = { Text(stringResource(R.string.trip_supporting)) },
            suffix = { Text(distanceLabel) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal, imeAction = ImeAction.Next),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )

        OutlinedTextField(
            value = volumeText,
            onValueChange = {
                volumeText = it
                volumeError = null
                recompute(FIELD_VOLUME)
            },
            label = { Text(stringResource(R.string.amount_label)) },
            isError = volumeError != null,
            supportingText = {
                Text(volumeError ?: if (autoField == FIELD_VOLUME) stringResource(R.string.amount_auto) else "")
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal, imeAction = ImeAction.Next),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                Selector(
                    selected = state.lastVolumeUnit,
                    options = VolumeUnit.entries,
                    label = { volumeChoiceLabel(it) },
                    onSelect = { actions.setVolumeUnit(it) },
                    name = stringResource(R.string.unit_name_volume),
                )
            },
        )
        OutlinedTextField(
            value = priceText,
            onValueChange = {
                priceText = it
                recompute(FIELD_PRICE)
            },
            label = { Text(stringResource(R.string.price_label, state.lastVolumeUnit.label)) },
            isError = priceLooksHigh,
            supportingText = {
                Text(
                    when {
                        priceLooksHigh -> stringResource(
                            R.string.price_looks_high,
                            fieldNumber(enteredPrice!! / 100.0, 3),
                        )
                        autoField == FIELD_PRICE -> stringResource(R.string.price_auto)
                        else -> stringResource(R.string.price_supporting)
                    },
                )
            },
            suffix = { Text("${state.lastInputCurrency}/${state.lastVolumeUnit.label}") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal, imeAction = ImeAction.Next),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        if (priceLooksHigh) {
            val suggested = fieldNumber(enteredPrice!! / 100.0, 3)
            TextButton(onClick = {
                priceText = suggested
                recompute(FIELD_PRICE)
            }) { Text(stringResource(R.string.price_use_suggested, suggested)) }
        }
        OutlinedTextField(
            value = costText,
            onValueChange = {
                costText = it
                costError = null
                recompute(FIELD_COST)
            },
            label = { Text(stringResource(R.string.total_label)) },
            isError = costError != null,
            supportingText = {
                Text(
                    costError ?: if (autoField == FIELD_COST) {
                        stringResource(R.string.total_auto)
                    } else {
                        stringResource(R.string.optional)
                    },
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal, imeAction = ImeAction.Done),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                Selector(
                    selected = state.lastInputCurrency,
                    options = SUPPORTED_CURRENCIES,
                    label = { it },
                    onSelect = { actions.setInputCurrency(it) },
                    name = stringResource(R.string.unit_name_currency),
                )
            },
        )

        ToggleRow(
            title = stringResource(R.string.full_tank_label),
            help = stringResource(R.string.full_tank_help),
            checked = fullTank,
            onChange = { fullTank = it },
            switch = true,
        )
        ToggleRow(
            title = stringResource(R.string.missed_label),
            help = stringResource(R.string.missed_help),
            checked = missedPrevious,
            onChange = { missedPrevious = it },
            switch = false,
        )

        OutlinedTextField(
            value = stationText,
            onValueChange = { stationText = it },
            label = { Text(stringResource(R.string.station)) },
            supportingText = { Text(stringResource(R.string.optional)) },
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        if (stations.isNotEmpty() && stationText.isBlank()) {
            Text(
                stringResource(R.string.station_recent),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                stations.forEach { name ->
                    AssistChip(onClick = { stationText = name }, label = { Text(name) })
                }
            }
        }

        TextButton(onClick = { showDetails = !showDetails }) {
            Text(stringResource(R.string.more_details))
        }
        if (showDetails) {
            OutlinedTextField(
                value = octaneText,
                onValueChange = {
                    octaneText = it
                    octaneError = null
                },
                label = { Text(stringResource(R.string.octane)) },
                isError = octaneError != null,
                supportingText = { Text(octaneError ?: stringResource(R.string.optional)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = noteText,
                onValueChange = { noteText = it },
                label = { Text(stringResource(R.string.note_label)) },
                supportingText = { Text(stringResource(R.string.optional)) },
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                modifier = Modifier.fillMaxWidth(),
            )
        }

        if (editing == null) {
            HorizontalDivider(Modifier.padding(vertical = 8.dp))
            TextButton(onClick = { showPhotos = !showPhotos }) {
                Text(stringResource(R.string.photo_section))
            }
            if (showPhotos || state.photoDrafts.isNotEmpty() || state.photoLoading) {
                Text(
                    stringResource(R.string.photo_section_help),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = {
                            cameraFile.parentFile?.mkdirs()
                            cameraFile.createNewFile()
                            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", cameraFile)
                            cameraLauncher.launch(uri)
                        },
                        modifier = Modifier.weight(1f).height(48.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                    ) {
                        Text(stringResource(R.string.take_photo), style = MaterialTheme.typography.labelMedium)
                    }
                    OutlinedButton(
                        onClick = {
                            galleryLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                        },
                        modifier = Modifier.weight(1f).height(48.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                    ) {
                        Text(stringResource(R.string.pick_photo), style = MaterialTheme.typography.labelMedium)
                    }
                }
                if (state.photoLoading) {
                    CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally).size(24.dp))
                }
                state.photoError?.let {
                    Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                }
                state.photoDrafts.forEach { draft ->
                    PhotoDraftCard(
                        draft = draft,
                        currency = state.lastInputCurrency,
                        distanceUnit = state.lastDistanceUnit,
                        onRemove = { actions.deletePhotoDraft(draft) },
                    )
                }
            }
        }
        Spacer(Modifier.height(24.dp))
    }
    androidx.compose.material3.Surface(tonalElevation = 3.dp, shadowElevation = 6.dp) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (editing != null) {
                OutlinedButton(
                    onClick = {
                        actions.cancelEditing()
                        clearForm()
                    },
                    modifier = Modifier.weight(1f).height(52.dp),
                ) {
                    Text(stringResource(R.string.cancel_editing))
                }
            }
            Button(
                enabled = state.historyWritable,
                onClick = { save(force = false, markMissed = false) },
                modifier = Modifier.weight(1f).height(52.dp),
            ) {
                Text(stringResource(if (editing != null) R.string.save_changes else R.string.save_fillup))
            }
        }
    }
    }
}

@Composable
private fun ToggleRow(
    title: String,
    help: String,
    checked: Boolean,
    onChange: (Boolean) -> Unit,
    switch: Boolean,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(
                value = checked,
                role = if (switch) Role.Switch else Role.Checkbox,
                onValueChange = onChange,
            )
            .padding(vertical = 4.dp),
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(help, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (switch) {
            Switch(checked = checked, onCheckedChange = null)
        } else {
            Checkbox(checked = checked, onCheckedChange = null)
        }
    }
}

@Composable
private fun FirstRunCard(state: UiState, actions: GasTrackerActions) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(stringResource(R.string.first_run_title), style = MaterialTheme.typography.titleLarge)
            Text(stringResource(R.string.first_run_body), style = MaterialTheme.typography.bodyMedium)
            SetupRow(stringResource(R.string.first_run_distance)) {
                Selector(
                    state.displayDistanceUnit,
                    DistanceUnit.entries,
                    { it.label },
                    { actions.setDisplayDistanceUnit(it) },
                    name = stringResource(R.string.first_run_distance),
                )
            }
            SetupRow(stringResource(R.string.first_run_volume)) {
                Selector(
                    state.displayVolumeUnit,
                    VolumeUnit.entries,
                    { volumeChoiceLabel(it) },
                    { actions.setDisplayVolumeUnit(it) },
                    name = stringResource(R.string.first_run_volume),
                )
            }
            SetupRow(stringResource(R.string.first_run_currency)) {
                Selector(state.homeCurrency, SUPPORTED_CURRENCIES, { it }, {
                    actions.setHomeCurrency(it)
                    actions.setInputCurrency(it)
                }, name = stringResource(R.string.first_run_currency))
            }
            SetupRow(stringResource(R.string.first_run_economy)) {
                Selector(
                    state.economyUnit,
                    EconomyUnit.entries,
                    { it.label },
                    { actions.setEconomyUnit(it) },
                    name = stringResource(R.string.first_run_economy),
                )
            }
            Button(onClick = actions::finishFirstRun, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.first_run_done))
            }
        }
    }
}

@Composable
private fun SetupRow(label: String, control: @Composable () -> Unit) {
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        control()
    }
}

@Composable
private fun PhotoDraftCard(
    draft: PhotoDraft,
    currency: String,
    distanceUnit: DistanceUnit,
    onRemove: () -> Unit,
) {
    val kind = draft.target.name.lowercase().replaceFirstChar { it.uppercase() }
    Card(Modifier.fillMaxWidth().semantics { contentDescription = kind }) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            val thumbnail = remember(draft.imagePath) { loadThumbnail(draft.imagePath) }
            thumbnail?.let {
                Image(
                    bitmap = it.asImageBitmap(),
                    contentDescription = stringResource(R.string.photo_draft_desc, kind),
                    modifier = Modifier.size(64.dp),
                )
            }
            Column(Modifier.weight(1f)) {
                Text(kind, style = MaterialTheme.typography.labelLarge)
                Text(
                    when (draft.target) {
                        OcrTarget.PUMP, OcrTarget.RECEIPT -> {
                            listOfNotNull(
                                draft.volume?.let { formatNumber(it, 2) + " L" },
                                draft.cost?.let { formatNumber(it, 2, 2) + " " + currency },
                                draft.station,
                                draft.receiptDate,
                            ).joinToString(" / ").ifEmpty { stringResource(R.string.no_values_found) }
                        }
                        OcrTarget.ODOMETER -> {
                            val odo = draft.odometer?.let { formatNumber(it, 1) + " " + distanceUnit.label }
                                ?: stringResource(R.string.no_odometer_found)
                            val dist = draft.distanceKm?.let {
                                formatNumber(fromKm(it, distanceUnit), 1) + " " + distanceUnit.label
                            }
                            listOfNotNull(odo, dist).joinToString(" / ")
                        }
                    },
                    style = MaterialTheme.typography.bodySmall,
                )
            }
            TextButton(onClick = onRemove, modifier = Modifier.height(48.dp)) { Text(stringResource(R.string.remove)) }
        }
    }
}
