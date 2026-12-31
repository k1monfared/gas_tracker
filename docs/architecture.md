# Architecture

Gas Tracker keeps a Python reference core and a Kotlin Android port. Both must stay behaviorally identical. Shared cases live in `tests/fixtures/core_cases.json` and are executed by both test suites.

## Pipeline

1. Canonicalize units to km and liters.
2. Merge same-day fill-ups. A top-up straight after a fill folds into it; partial fills after the day's last full tank form their own partial sample so their fuel counts toward the next tank. When every fill that day has an odometer reading, a full tank followed by another fill at least 100 km further on keeps its own sample (`SAME_DAY_SPLIT_KM`).
3. Derive missing distances from consecutive odometer readings.
4. Interpolate remaining interior distances over cumulative distance. Samples whose distance was filled in or changed this way are marked `distance_estimated`.
5. Interpolate originally missing costs from neighboring price-per-liter values.
6. Convert foreign-currency costs before building a dataset. Failed conversions are marked not interpolatable so they never become estimated home-currency amounts.

## Fuel economy: full-tank segments

Each fill-up has `full_tank` (default true) and `missed_previous` (default false). A segment ends at a full tank and holds every fill since the previous full tank: that fuel was burnt over that distance. A segment is skipped when any distance in it is unknown or estimated, when any fill in it says the fill before it was never logged, or when its distance is 0. Fuel economy (all time, per period, per tank and the high/low warning) is computed from segments only. Each segment records the date and odometer it ends at, so the Android app can show its figure on the fill-up that ended it (`economyByRefill`).

The high/low consumption warning compares against `past_average_efficiency`, which ignores costs and currencies so mixed currencies never get in the way.

## Metrics

Total volume and total cost report every fill-up. Projections (weekly, monthly, yearly) use a rate basis: days from the first to the last fill-up in view, and the distance and cost of every fill-up after the first, because the first fill-up's fuel and distance belong to the time before the view. There is no projection when there are fewer than two fill-ups, fewer than seven days between the first and last, or when the last fill-up is older than both that span and 28 days (the car may not be in use); the real totals are shown instead. The yearly projection needs 28 days and is hidden once a full year of data is logged. On the dashboard, cost per distance uses the same basis as the spend and distance shown beside it.

## Android storage

- Refills: `files/refills.json` (schema version 1) with `refills.json.bak` and atomic writes.
- FX cache: `files/fx_cache.json`
- Photo drafts: `files/photo_cache.json` and `files/photos/`
- Preferences: SharedPreferences (`home_currency`, units, input currency)
- Tesseract English model: `assets/tessdata/eng.traineddata.gzip`, decompressed to `files/tessdata/eng.traineddata` on first OCR. The extra `p` in `.gzip` is required; AAPT2 would otherwise inflate a `.gz` asset and undo the size win.

A failed refill load is an error, not an empty history. Preference changes never rewrite refill history. Export/import uses versioned JSON through the system document picker.

## Mirrored files

| Python | Kotlin |
| --- | --- |
| `gas_tracker/models.py` | `android/.../core/Models.kt` |
| `gas_tracker/processing.py` | `android/.../core/Processing.kt` |
| `gas_tracker/metrics.py` | `android/.../core/Metrics.kt` |
| `gas_tracker/window.py` | `android/.../core/Windowing.kt` |
| `gas_tracker/fx.py` | `android/.../core/Fx.kt` |
| `gas_tracker/units.py` | `android/.../core/Units.kt` |
