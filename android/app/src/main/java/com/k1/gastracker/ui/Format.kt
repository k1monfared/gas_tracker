package com.k1.gastracker.ui

import com.k1.gastracker.core.DistanceUnit
import com.k1.gastracker.core.EconomyUnit
import com.k1.gastracker.core.VolumeUnit
import com.k1.gastracker.core.economyFromLPer100Km
import com.k1.gastracker.core.fromKm
import com.k1.gastracker.core.fromLiters
import com.k1.gastracker.core.toKm
import com.k1.gastracker.core.toLiters
import java.text.NumberFormat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.time.format.TextStyle
import java.util.Locale

fun formatNumber(v: Double, maxDecimals: Int = 2, minDecimals: Int = 0): String =
    NumberFormat.getNumberInstance(Locale.getDefault()).apply {
        maximumFractionDigits = maxDecimals
        minimumFractionDigits = minDecimals
    }.format(v)

fun plainNumber(v: Double, maxDecimals: Int): String {
    val s = String.format(Locale.US, "%.${maxDecimals}f", v)
    return if (s.contains('.')) s.trimEnd('0').trimEnd('.') else s
}

fun parseNumber(s: String): Double? {
    val cleaned = s.filter { it.isDigit() || it == '.' || it == ',' || it == '-' }
    if (cleaned.isEmpty()) return null
    val normalized = if (cleaned.contains('.') && cleaned.contains(',')) {
        if (cleaned.lastIndexOf(',') > cleaned.lastIndexOf('.')) {
            cleaned.replace(".", "").replace(',', '.')
        } else {
            cleaned.replace(",", "")
        }
    } else {
        cleaned.replace(',', '.')
    }
    val v = normalized.toDoubleOrNull() ?: return null
    return v.takeIf { it.isFinite() }
}

fun fieldNumber(v: Double, maxDecimals: Int): String {
    val sep = java.text.DecimalFormatSymbols.getInstance(Locale.getDefault()).decimalSeparator
    return plainNumber(v, maxDecimals).replace('.', sep)
}

fun volumeChoiceLabel(unit: VolumeUnit): String = when (unit) {
    VolumeUnit.LITER -> "L"
    VolumeUnit.GALLON -> "gal (US)"
}

/** Short day and month in the phone's own order: "Dec 31" in the US, "31 Dec" in the UK. */
fun chartDateLabel(date: LocalDate): String {
    val locale = Locale.getDefault()
    val pattern = java.time.format.DateTimeFormatterBuilder.getLocalizedDateTimePattern(
        java.time.format.FormatStyle.MEDIUM, null, java.time.chrono.IsoChronology.INSTANCE, locale,
    )
    val monthFirst = pattern.indexOf('M').let { m -> m >= 0 && (pattern.indexOf('d') < 0 || m < pattern.indexOf('d')) }
    return date.format(DateTimeFormatter.ofPattern(if (monthFirst) "MMM d" else "d MMM", locale))
}

fun sparseLabels(labels: List<String>, maxShown: Int = 6): List<String> {
    if (labels.size <= maxShown) return labels
    val step = (labels.size + maxShown - 1) / maxShown
    return labels.mapIndexed { i, l -> if ((labels.size - 1 - i) % step == 0) l else "" }
}

fun formatMoney(v: Double?, currency: String): String =
    if (v == null) "-" else "${formatNumber(v, 2, 2)} $currency"

fun formatDistance(km: Double?, unit: DistanceUnit): String =
    if (km == null) "-" else "${formatNumber(fromKm(km, unit), 0)} ${unit.label}"

fun formatVolumeL(liters: Double?, unit: VolumeUnit): String =
    if (liters == null) "-" else "${formatNumber(fromLiters(liters, unit), 1)} ${unit.label}"

fun formatEconomy(lPer100Km: Double?, unit: EconomyUnit): String {
    if (lPer100Km == null || lPer100Km <= 0) return "-"
    return "${formatNumber(economyFromLPer100Km(lPer100Km, unit), 1, 1)} ${unit.label}"
}

fun pricePerUnitFromLiters(pricePerLiter: Double, unit: VolumeUnit): Double =
    pricePerLiter * toLiters(1.0, unit)

fun formatPricePerVolume(pricePerLiter: Double?, currency: String, unit: VolumeUnit): String =
    if (pricePerLiter == null) "-" else "${formatNumber(pricePerUnitFromLiters(pricePerLiter, unit), 3, 2)} $currency/${unit.label}"

fun formatCostPerDistance(costPerKm: Double?, currency: String, unit: DistanceUnit): String =
    if (costPerKm == null) "-" else "${formatNumber(costPerKm * toKm(1.0, unit), 3, 2)} $currency/${unit.label}"

fun formatDate(date: LocalDate): String {
    val locale = Locale.getDefault()
    val day = date.dayOfWeek.getDisplayName(TextStyle.SHORT, locale)
    return "$day, ${date.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(locale))}"
}

fun formatMonth(date: LocalDate): String =
    date.format(DateTimeFormatter.ofPattern("LLLL yyyy", Locale.getDefault()))

fun defaultEconomyUnit(distance: DistanceUnit, volume: VolumeUnit): EconomyUnit = when {
    distance == DistanceUnit.MILE && volume == VolumeUnit.GALLON -> EconomyUnit.MPG_US
    distance == DistanceUnit.MILE -> EconomyUnit.MPG_UK
    else -> EconomyUnit.L_PER_100_KM
}
