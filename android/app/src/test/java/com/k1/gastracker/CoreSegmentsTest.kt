package com.k1.gastracker

import com.k1.gastracker.core.EconomyUnit
import com.k1.gastracker.core.Refill
import com.k1.gastracker.core.buildDataset
import com.k1.gastracker.core.economyFromLPer100Km
import com.k1.gastracker.core.economySegments
import com.k1.gastracker.core.pastAverageEfficiency
import com.k1.gastracker.core.priceSeries
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class CoreSegmentsTest {
    private fun d(s: String) = LocalDate.parse(s)

    @Test
    fun partialFillCountsTowardNextFullTank() {
        val refills = listOf(
            Refill(date = d("2026-03-01"), volume = 40.0, odometer = 1000.0),
            Refill(date = d("2026-03-08"), volume = 20.0, odometer = 1250.0, fullTank = false),
            Refill(date = d("2026-03-15"), volume = 20.0, odometer = 1500.0),
        )
        val segments = economySegments(buildDataset(refills).samples)
        assertEquals(1, segments.size)
        assertEquals(500.0, segments[0].distanceKm, 1e-9)
        assertEquals(40.0, segments[0].volumeL, 1e-9)
        assertEquals(2, segments[0].fills)
    }

    @Test
    fun missedPreviousFillIsNotUsedForConsumption() {
        val refills = listOf(
            Refill(date = d("2026-03-01"), volume = 40.0, odometer = 1000.0),
            Refill(date = d("2026-03-15"), volume = 40.0, odometer = 1500.0),
            Refill(date = d("2026-04-15"), volume = 40.0, odometer = 2500.0, missedPrevious = true),
        )
        val segments = economySegments(buildDataset(refills).samples)
        assertEquals(listOf(d("2026-03-15")), segments.map { it.endDate })
    }

    @Test
    fun pastAverageEfficiencyUsesSegments() {
        val refills = listOf(
            Refill(date = d("2026-03-01"), volume = 40.0, odometer = 1000.0),
            Refill(date = d("2026-03-08"), volume = 10.0, odometer = 1250.0, fullTank = false),
            Refill(date = d("2026-03-15"), volume = 30.0, odometer = 1500.0),
            Refill(date = d("2026-03-30"), volume = 50.0, odometer = 2000.0),
        )
        assertEquals(9.0, pastAverageEfficiency(refills)!!, 1e-9)
    }

    @Test
    fun priceSeriesIncludesPartialFills() {
        val refills = listOf(
            Refill(date = d("2026-03-01"), volume = 40.0, cost = 80.0, odometer = 1000.0),
            Refill(date = d("2026-03-08"), volume = 10.0, cost = 21.0, odometer = 1250.0, fullTank = false),
        )
        val prices = priceSeries(buildDataset(refills))
        assertEquals(listOf(2.0, 2.1), prices.map { it.pricePerLiter })
    }

    @Test
    fun rateIgnoresTheFirstFillInView() {
        val samples = listOf(
            com.k1.gastracker.core.Sample(d("2026-08-01"), 40.0, 500.0, 80.0),
            com.k1.gastracker.core.Sample(d("2026-08-11"), 40.0, 500.0, 80.0),
            com.k1.gastracker.core.Sample(d("2026-08-21"), 40.0, 500.0, 80.0),
        )
        val result = com.k1.gastracker.core.recentWindow(samples, d("2026-08-30"))
        assertEquals(true, result.canExtrapolate)
        assertEquals(50.0, result.distancePerDay!!, 1e-9)
        assertEquals(8.0, result.costPerDay!!, 1e-9)
    }

    @Test
    fun twoFullTanksOnOneLongDayStaySeparate() {
        val refills = listOf(
            Refill(date = d("2026-04-01"), volume = 40.0, odometer = 1000.0),
            Refill(date = d("2026-04-10"), volume = 45.05, odometer = 2097.0),
            Refill(date = d("2026-04-10"), volume = 40.13, odometer = 1615.0),
        )
        val segments = economySegments(buildDataset(refills).samples)
        assertEquals(listOf(6.5, 9.3), segments.map { Math.round(it.volumeL / it.distanceKm * 1000) / 10.0 })
        assertEquals(listOf(1615.0, 2097.0), segments.map { it.endOdometerKm })
    }

    @Test
    fun noProjectionWhenTheCarHasNotBeenFilledForMonths() {
        val samples = listOf(
            com.k1.gastracker.core.Sample(d("2026-07-30"), 40.0, 500.0, 60.0),
            com.k1.gastracker.core.Sample(d("2026-08-19"), 40.0, 500.0, 60.0),
        )
        val result = com.k1.gastracker.core.recentWindow(samples, d("2026-12-31"), primaryDays = 90, expandedDays = 180)
        assertEquals(2, result.nRefills)
        assertEquals(false, result.canExtrapolate)
    }

    @Test
    fun mixedCurrenciesDoNotBreakPastAverage() {
        val refills = listOf(
            Refill(date = d("2026-03-01"), volume = 40.0, odometer = 1000.0, cost = 60.0, currency = "CAD"),
            Refill(date = d("2026-03-15"), volume = 40.0, odometer = 1500.0, cost = 50.0, currency = "USD"),
        )
        assertEquals(8.0, pastAverageEfficiency(refills)!!, 1e-9)
    }

    @Test
    fun economyUnits() {
        assertEquals(8.0, economyFromLPer100Km(8.0, EconomyUnit.L_PER_100_KM), 1e-9)
        assertEquals(12.5, economyFromLPer100Km(8.0, EconomyUnit.KM_PER_L), 1e-9)
        assertEquals(29.40, economyFromLPer100Km(8.0, EconomyUnit.MPG_US), 0.01)
        assertEquals(35.31, economyFromLPer100Km(8.0, EconomyUnit.MPG_UK), 0.01)
    }
}
