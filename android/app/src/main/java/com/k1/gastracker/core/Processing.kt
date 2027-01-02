package com.k1.gastracker.core

import java.time.LocalDate

data class Sample(
    val date: LocalDate,
    val volumeL: Double,
    val distanceKm: Double? = null,
    val cost: Double? = null,
    val currency: String = "USD",
    val odometerKm: Double? = null,
    val interpolateCost: Boolean = true,
    val fullTank: Boolean = true,
    val missedPrevious: Boolean = false,
    val distanceEstimated: Boolean = false,
)

data class Segment(
    val endDate: LocalDate,
    val distanceKm: Double,
    val volumeL: Double,
    val cost: Double?,
    val fills: Int,
    val endOdometerKm: Double? = null,
)

data class Dataset(val samples: List<Sample>) {
    val currency: String?
        get() = samples.firstOrNull()?.currency
}

fun economySegments(samples: List<Sample>): List<Segment> {
    val segments = mutableListOf<Segment>()
    val group = mutableListOf<Sample>()
    for (s in samples) {
        group.add(s)
        if (!s.fullTank) continue
        val valid = group.all { it.distanceKm != null && !it.distanceEstimated } && group.none { it.missedPrevious }
        if (valid) {
            val distance = group.sumOf { it.distanceKm!! }
            if (distance > 0) {
                val cost = if (group.any { it.cost == null }) null else group.sumOf { it.cost!! }
                segments.add(
                    Segment(
                        endDate = s.date,
                        distanceKm = distance,
                        volumeL = group.sumOf { it.volumeL },
                        cost = cost,
                        fills = group.size,
                        endOdometerKm = s.odometerKm,
                    )
                )
            }
        }
        group.clear()
    }
    return segments
}

fun pairedDistanceVolume(samples: List<Sample>): Pair<Double, Double>? {
    val segments = economySegments(samples)
    if (segments.isEmpty()) return null
    return segments.sumOf { it.distanceKm } to segments.sumOf { it.volumeL }
}

fun pairedCostDistance(samples: List<Sample>): Pair<Double, Double>? {
    val priced = economySegments(samples).filter { it.cost != null }
    if (priced.isEmpty()) return null
    return priced.sumOf { it.cost!! } to priced.sumOf { it.distanceKm }
}

private fun canonical(refill: Refill): Sample = Sample(
    date = refill.date,
    volumeL = refill.volumeL,
    distanceKm = refill.distanceKm,
    cost = refill.cost,
    currency = refill.currency,
    odometerKm = refill.odometerKm,
    interpolateCost = refill.interpolateCost,
    fullTank = refill.fullTank,
    missedPrevious = refill.missedPrevious,
)

private fun distancesFromOdometer(samples: List<Sample>): List<Sample> {
    val out = ArrayList<Sample>(samples.size)
    var prev: Double? = null
    for (s in samples) {
        var distance = s.distanceKm
        val odo = s.odometerKm
        if (distance == null && odo != null && prev != null) {
            distance = odo - prev
            if (distance < 0) distance = null
        }
        out.add(s.copy(distanceKm = distance))
        if (odo != null) prev = odo
    }
    return out
}

private fun mergeGroup(date: LocalDate, group: List<Sample>): Sample {
    val currencies = group.map { it.currency }.toSet()
    require(currencies.size == 1) { "mixed currencies on $date: ${currencies.sorted()}" }

    fun coalesce(field: (Sample) -> Double?): Double? =
        if (group.any { field(it) == null }) null else group.sumOf { field(it)!! }

    val odometers = group.mapNotNull { it.odometerKm }
    val mergedOdometer = if (odometers.isEmpty()) null else odometers.max()
    val mergedDistance = if (mergedOdometer != null) null else coalesce { it.distanceKm }

    return Sample(
        date = date,
        volumeL = group.sumOf { it.volumeL },
        distanceKm = mergedDistance,
        cost = coalesce { it.cost },
        currency = currencies.first(),
        odometerKm = mergedOdometer,
        interpolateCost = group.all { it.interpolateCost },
        fullTank = group.any { it.fullTank },
        missedPrevious = group.any { it.missedPrevious },
    )
}

/** Two full tanks on one day count as separate tanks only this far apart. */
const val SAME_DAY_SPLIT_KM = 100.0

private fun splitAtLastFull(date: LocalDate, group: List<Sample>): List<Sample> {
    val lastFull = group.indexOfLast { it.fullTank }
    return if (lastFull == -1 || lastFull == group.size - 1) {
        listOf(mergeGroup(date, group))
    } else {
        listOf(
            mergeGroup(date, group.subList(0, lastFull + 1)),
            mergeGroup(date, group.subList(lastFull + 1, group.size)),
        )
    }
}

/**
 * Merge fills logged on the same day. Mirrors merge_same_day in the Python core:
 * a top-up straight after a fill folds into it, partial fills after the day's last
 * full tank count toward the next one, and when every fill has an odometer reading,
 * a full tank followed by another fill at least [SAME_DAY_SPLIT_KM] further on
 * closes its own tank.
 */
fun mergeSameDay(samples: List<Sample>): List<Sample> = samples
    .sortedBy { it.date }
    .groupBy { it.date }
    .flatMap { (date, group) ->
        if (group.size > 1 && group.all { it.odometerKm != null }) {
            val byOdo = group.sortedBy { it.odometerKm!! }
            val out = mutableListOf<Sample>()
            val chunk = mutableListOf<Sample>()
            byOdo.forEachIndexed { i, s ->
                chunk.add(s)
                val next = byOdo.getOrNull(i + 1)
                if (s.fullTank && next != null && next.odometerKm!! - s.odometerKm!! >= SAME_DAY_SPLIT_KM) {
                    out.add(mergeGroup(date, chunk.toList()))
                    chunk.clear()
                }
            }
            if (chunk.isNotEmpty()) out.addAll(splitAtLastFull(date, chunk.toList()))
            out
        } else {
            splitAtLastFull(date, group)
        }
    }

private fun interpolateDistances(samples: List<Sample>): List<Sample> {
    val cums = ArrayList<Double?>(samples.size)
    var running = 0.0
    for (s in samples) {
        val d = s.distanceKm
        if (d == null) {
            cums.add(null)
        } else {
            running += d
            cums.add(running)
        }
    }
    val known = cums.withIndex().filter { it.value != null }.map { it.index }
    if (known.size >= 2) {
        for ((a, b) in known.zipWithNext()) {
            val ca = cums[a]!!
            val cb = cums[b]!!
            for (i in a + 1 until b) {
                val t = (i - a).toDouble() / (b - a)
                cums[i] = ca + (cb - ca) * t
            }
        }
    }
    var prev = 0.0
    return samples.mapIndexed { i, s ->
        val c = cums[i]
        if (c == null) {
            s
        } else {
            val d = c - prev
            prev = c
            val changed = s.distanceKm == null || kotlin.math.abs(d - s.distanceKm) > 1e-9
            s.copy(distanceKm = d, distanceEstimated = s.distanceEstimated || changed)
        }
    }
}

private fun interpolateCosts(samples: List<Sample>): List<Sample> {
    val ppls = samples.map { s -> s.cost?.div(s.volumeL) }
    val known = ppls.withIndex().filter { it.value != null }.map { it.index }
    return samples.mapIndexed { i, s ->
        if (s.cost != null || !s.interpolateCost) {
            s
        } else {
            val left = known.lastOrNull { it < i }
            val right = known.firstOrNull { it > i }
            val ppl: Double = when {
                left != null && right != null -> {
                    val t = (i - left).toDouble() / (right - left)
                    ppls[left]!! + (ppls[right]!! - ppls[left]!!) * t
                }
                left != null -> ppls[left]!!
                right != null -> ppls[right]!!
                else -> return@mapIndexed s
            }
            s.copy(cost = ppl * s.volumeL)
        }
    }
}

private fun odometerAtDateKm(date: LocalDate, refills: List<Refill>): Double? {
    val prior = refills.sortedBy { it.date }.filter { !it.date.isAfter(date) }
    if (prior.isEmpty()) return null
    return if (prior.last().odometer != null) {
        prior.last().odometerKm!!
    } else {
        val anchorIndex = prior.indexOfLast { it.odometer != null }
        if (anchorIndex == -1) return null
        var sum = prior[anchorIndex].odometerKm!!
        for (i in anchorIndex + 1 until prior.size) {
            val d = prior[i].distanceKm ?: return null
            sum += d
        }
        sum
    }
}

fun inferDistanceFromOdometer(
    currentOdometer: Double,
    currentDate: LocalDate,
    currentUnit: DistanceUnit,
    refills: List<Refill>,
): Double? {
    val prevKm = odometerAtDateKm(currentDate, refills) ?: return null
    val distanceKm = toKm(currentOdometer, currentUnit) - prevKm
    return if (distanceKm >= 0) distanceKm else null
}

fun previousOdometerForDate(
    date: LocalDate,
    unit: DistanceUnit,
    refills: List<Refill>,
): Double? {
    val prevKm = odometerAtDateKm(date, refills) ?: return null
    return fromKm(prevKm, unit)
}

fun pastAverageEfficiency(refills: List<Refill>): Double? {
    val neutral = refills.map { it.copy(currency = "XXX", cost = null, interpolateCost = false) }
    val segments = economySegments(buildDataset(neutral).samples)
    if (segments.isEmpty()) return null
    return segments.map { it.volumeL / it.distanceKm * 100.0 }.average()
}

fun buildDataset(refills: List<Refill>): Dataset {
    if (refills.isEmpty()) return Dataset(emptyList())
    val currencies = refills.map { it.currency }.toSet()
    require(currencies.size == 1) { "mixed currencies in dataset: ${currencies.sorted()}" }
    val ordered = refills.map(::canonical).sortedBy { it.date }
    val merged = mergeSameDay(ordered)
    val computed = distancesFromOdometer(merged)
    return Dataset(interpolateCosts(interpolateDistances(computed)))
}

fun applyConvertedCost(refill: Refill, converted: ConvertedCost?, targetCurrency: String): Refill {
    if (refill.currency == targetCurrency) {
        return refill.copy(currency = targetCurrency)
    }
    return when (converted) {
        is ConvertedCost.Ready -> refill.copy(
            cost = converted.amount,
            currency = targetCurrency,
            interpolateCost = true,
        )
        ConvertedCost.Missing -> refill.copy(
            cost = null,
            currency = targetCurrency,
            interpolateCost = true,
        )
        ConvertedCost.Unavailable, null -> refill.copy(
            cost = null,
            currency = targetCurrency,
            interpolateCost = false,
        )
    }
}

/**
 * Fuel economy (L/100 km) for each full-tank fill-up that ends a valid segment,
 * keyed by the fill-up itself. Costs and currencies are ignored, so mixed
 * currencies never get in the way.
 */
fun economyByRefill(refills: List<Refill>): Map<Refill, Double> {
    val neutral = refills.map { it.copy(currency = "XXX", cost = null, interpolateCost = false) }
    val dataset = runCatching { buildDataset(neutral) }.getOrNull() ?: return emptyMap()
    val fullByDate = refills.filter { it.fullTank }.groupBy { it.date }
    val out = mutableMapOf<Refill, Double>()
    for (segment in economySegments(dataset.samples)) {
        val candidates = fullByDate[segment.endDate] ?: continue
        val endOdo = segment.endOdometerKm
        val owner = if (endOdo != null) {
            candidates.firstOrNull { r -> r.odometer?.let { kotlin.math.abs(toKm(it, r.distanceUnit) - endOdo) < 1e-6 } == true }
        } else {
            null
        } ?: candidates.lastOrNull { it !in out } ?: continue
        out[owner] = segment.volumeL / segment.distanceKm * 100.0
    }
    return out
}
