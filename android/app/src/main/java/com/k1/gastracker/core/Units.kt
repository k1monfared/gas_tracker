package com.k1.gastracker.core

enum class DistanceUnit(val label: String) {
    KM("km"),
    MILE("mi"),
}

enum class VolumeUnit(val label: String) {
    LITER("L"),
    GALLON("gal"),
}

const val KM_PER_MILE = 1.609344
const val LITERS_PER_GALLON = 3.785411784

fun milesToKm(miles: Double): Double = miles * KM_PER_MILE

fun kmToMiles(km: Double): Double = km / KM_PER_MILE

fun gallonsToLiters(gallons: Double): Double = gallons * LITERS_PER_GALLON

fun litersToGallons(liters: Double): Double = liters / LITERS_PER_GALLON

fun toKm(value: Double, unit: DistanceUnit): Double = when (unit) {
    DistanceUnit.KM -> value
    DistanceUnit.MILE -> milesToKm(value)
}

fun fromKm(value: Double, unit: DistanceUnit): Double = when (unit) {
    DistanceUnit.KM -> value
    DistanceUnit.MILE -> kmToMiles(value)
}

fun toLiters(value: Double, unit: VolumeUnit): Double = when (unit) {
    VolumeUnit.LITER -> value
    VolumeUnit.GALLON -> gallonsToLiters(value)
}

fun fromLiters(value: Double, unit: VolumeUnit): Double = when (unit) {
    VolumeUnit.LITER -> value
    VolumeUnit.GALLON -> litersToGallons(value)
}

const val LITERS_PER_IMPERIAL_GALLON = 4.54609

enum class EconomyUnit(val label: String) {
    L_PER_100_KM("L/100 km"),
    KM_PER_L("km/L"),
    MPG_US("mpg (US)"),
    MPG_UK("mpg (UK)"),
}

fun economyFromLPer100Km(lPer100Km: Double, unit: EconomyUnit): Double {
    require(lPer100Km > 0) { "consumption must be positive" }
    return when (unit) {
        EconomyUnit.L_PER_100_KM -> lPer100Km
        EconomyUnit.KM_PER_L -> 100.0 / lPer100Km
        EconomyUnit.MPG_US -> 100.0 * LITERS_PER_GALLON / (KM_PER_MILE * lPer100Km)
        EconomyUnit.MPG_UK -> 100.0 * LITERS_PER_IMPERIAL_GALLON / (KM_PER_MILE * lPer100Km)
    }
}

val SUPPORTED_CURRENCIES = listOf(
    "EUR", "USD", "GBP", "CAD", "AUD", "NZD", "CHF", "SEK", "NOK", "DKK",
    "PLN", "CZK", "HUF", "RON", "TRY", "JPY", "MXN", "BRL", "INR", "ZAR",
)
