package com.k1.gastracker.data

import com.k1.gastracker.core.Refill
import com.k1.gastracker.core.economyByRefill
import com.k1.gastracker.core.fromKm
import com.k1.gastracker.core.toKm
import java.util.Locale

private val CSV_HEADER = listOf(
    "date", "odometer", "distance", "distance_unit", "volume", "volume_unit", "cost", "currency",
    "price_per_unit", "full_tank", "missed_previous", "octane", "station", "note",
    "trip_distance", "l_per_100km",
)

private fun csvField(raw: String): String {
    // A leading = + or @ makes spreadsheet apps treat text as a formula.
    val value = if (raw.isNotEmpty() && raw[0] in "=+@") "'$raw" else raw
    return if (value.any { it == ',' || it == '"' || it == '\n' || it == '\r' }) {
        "\"" + value.replace("\"", "\"\"") + "\""
    } else {
        value
    }
}

private fun num(v: Double?): String = v?.let { String.format(Locale.US, "%.3f", it).trimEnd('0').trimEnd('.') } ?: ""

fun refillsToCsv(refills: List<Refill>): String {
    val sb = StringBuilder()
    sb.append(CSV_HEADER.joinToString(",")).append("\n")
    val sorted = refills.sortedWith(compareBy<Refill> { it.date }.thenBy { it.odometer ?: 0.0 })
    val economy = economyByRefill(sorted)
    var previous: Refill? = null
    sorted.forEach { r ->
        val price = r.cost?.let { it / r.volume }
        val prev = previous
        val trip = r.distance ?: run {
            val odo = r.odometer
            val prevOdo = prev?.odometer
            if (odo != null && prevOdo != null && prev != null) {
                val km = toKm(odo, r.distanceUnit) - toKm(prevOdo, prev.distanceUnit)
                if (km > 0) fromKm(km, r.distanceUnit) else null
            } else null
        }
        val tankEconomy = economy[r]
        previous = r
        val row = listOf(
            r.date.toString(),
            num(r.odometer),
            num(r.distance),
            r.distanceUnit.label,
            num(r.volume),
            r.volumeUnit.label,
            num(r.cost),
            r.currency,
            num(price),
            if (r.fullTank) "yes" else "no",
            if (r.missedPrevious) "yes" else "no",
            r.octane?.toString() ?: "",
            r.station ?: "",
            r.note ?: "",
            num(trip),
            tankEconomy?.let { String.format(Locale.US, "%.2f", it) } ?: "",
        )
        sb.append(row.joinToString(",") { csvField(it) }).append("\n")
    }
    return sb.toString()
}
