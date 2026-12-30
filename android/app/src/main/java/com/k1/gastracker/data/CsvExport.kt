package com.k1.gastracker.data

import com.k1.gastracker.core.Refill
import java.util.Locale

private val CSV_HEADER = listOf(
    "date", "odometer", "distance", "distance_unit", "volume", "volume_unit", "cost", "currency",
    "price_per_unit", "full_tank", "missed_previous", "octane", "station", "note",
)

private fun csvField(value: String): String =
    if (value.any { it == ',' || it == '"' || it == '\n' || it == '\r' }) {
        "\"" + value.replace("\"", "\"\"") + "\""
    } else {
        value
    }

private fun num(v: Double?): String = v?.let { String.format(Locale.US, "%.3f", it).trimEnd('0').trimEnd('.') } ?: ""

fun refillsToCsv(refills: List<Refill>): String {
    val sb = StringBuilder()
    sb.append(CSV_HEADER.joinToString(",")).append("\n")
    refills.sortedBy { it.date }.forEach { r ->
        val price = r.cost?.let { it / r.volume }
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
        )
        sb.append(row.joinToString(",") { csvField(it) }).append("\n")
    }
    return sb.toString()
}
