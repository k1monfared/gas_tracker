# Data format

Refill history is a JSON object:

```json
{
  "version": 1,
  "refills": [
    {
      "date": "2026-01-01",
      "volume": 40.0,
      "distance": 500.0,
      "cost": 80.0,
      "distanceUnit": "KM",
      "volumeUnit": "LITER",
      "currency": "EUR",
      "octane": 95,
      "station": "Shell",
      "odometer": 125000.0,
      "fullTank": true,
      "missedPrevious": false,
      "note": "Road trip"
    }
  ]
}
```

`fullTank` (default `true`), `missedPrevious` (default `false`) and `note` (optional) were added in v0.4.0. They are optional, so older files load unchanged and the schema stays version 1. `fullTank: false` marks a partial fill, whose fuel counts toward the next full tank. `missedPrevious: true` says a fill-up before this one was never logged, so that stretch is left out of fuel economy.

`version` is required for new writes. Files written before versioning (`{"refills":[...]}`) still load as version 1.

Unsupported future versions fail closed: the file is left in place and the app does not treat the result as an empty history.

## Migrations

- v1: initial versioned schema. Same fields as the unversioned format.
- On write, the previous good file is copied to `refills.json.bak` before the new file is published.
- Unreadable files are copied to `refills.json.corrupt` and must be repaired or replaced via import.

## Backup and restore

Settings can export this JSON (named `gas-tracker-backup-YYYY-MM-DD.json`) and restore it later. A file is restored only after it parses as a valid v1 document. When history already exists, the app asks whether to add the backup's fill-ups to it (fill-ups already present are skipped) or replace it. A file that is not a backup is reported as a failure and nothing is written. Photos and OCR drafts are not part of the export.

## Spreadsheet export

Settings can also export a CSV (`gas-tracker-YYYY-MM-DD.csv`) with columns `date, odometer, distance, distance_unit, volume, volume_unit, cost, currency, price_per_unit, full_tank, missed_previous, octane, station, note, trip_distance, l_per_100km`. `trip_distance` is the typed distance or the odometer difference to the previous fill-up, in that fill-up's unit; `l_per_100km` is set on the fill-up that ends a full-tank segment. Text fields that start with `=`, `+` or `@` get a leading `'` so spreadsheet apps do not run them as formulas. CSV is export only.
