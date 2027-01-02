# Changelog

## v0.4.0

Completed the app around what people need to do with it, then tested it with ten simulated users over three rounds and fixed what they found. Details, round by round, are in the pull request and in `sim/rounds/`.

- Partial fills and forgotten fill-ups: fuel economy is worked out per full tank, and a stretch with a forgotten fill-up is left out instead of spoiling the averages. Tanks whose distance had to be estimated are left out too.
- Log form: any two of amount, price and total fill in the third; recent stations; note field; date picker that refuses future dates; warnings for unusual consumption, likely duplicates and prices typed in cents or pence; fixed Save bar.
- First run picks units and currency from the phone's region. Fuel economy in L/100 km, km/L, mpg (US) or mpg (UK).
- Dashboard: all-time and per-period fuel economy, last tank, spend this month, weekly, monthly and yearly projections that no longer count the first fill-up in view and stop when the car has not been filled for a long time, cost per distance that matches the spend and distance beside it, and charts of cost per month, economy per tank and price per unit.
- History: grouped by month with each month's spend, per-tank economy, partial and missed tags, Edit and Delete on each row, Undo after Delete, exchange rate shown for converted costs.
- Settings: display units separate from the log form's units; restore can add a backup to your history or replace it; CSV export; dated backup file names.
- Fixes: saving no longer fails when history mixes currencies; a failed restore is reported as a failure; the exchange-rate refresh cannot crash the app; two full tanks on one long day keep their own economy; tabs fit at any text size; screen-reader labels for unit pickers, tiles and row buttons.
- Developer: a simulated-user rig in `sim/` and a GitHub Actions workflow that runs it; CI uses the runner's Android SDK, caches Gradle and Robolectric, and retries Maven Central rate limits.

## v0.3.0

- Fail-closed refill persistence with schema versioning, atomic writes, backup recovery, and JSON export/import.
- Damaged history is no longer treated as an empty log; settings changes cannot overwrite it.
- FX conversion fails closed: missing rates are shown as unavailable and are not interpolated into costs.
- Consumption ratios use only volume paired with known distance; sparse history no longer invents extreme run rates.
- Refill models reject NaN and infinity; the log form validates cost and octane before save.
- Form state survives rotation; FX requests are cancelled on newer currency changes; photos are downsampled before OCR.
- Delete asks for confirmation; photo drafts clear when editing is cancelled.
- Cloud backup includes refill history and excludes receipt photos and OCR drafts.
- User-facing copy moved to string resources; charts expose TalkBack summaries.
- CI runs Python tests and Android JVM tests plus a debug APK on JDK 21.
- Debug APK dropped from about 68 MB to about 24 MB: gzipped Tesseract model, compressed native libs and dex, no 32-bit x86, R8 shrinking. Unsigned release is about 20.5 MB. OCR quality is unchanged.

## v0.2.0

- Odometer photo drafts infer distance travelled from previous refills, including through manually entered distance refills.
- Manual form shows both distance and odometer fields and updates one from the other in real time.
- Odometer reading is validated against the previous logged value.
- Warn when fuel efficiency is more than 1.5x the past average, with save anyway / cancel options.
- Camera capture and photo auto-classification (pump / odometer / receipt).

## v0.1.0

- Manual refill entry: volume, cost, distance, date, octane, station.
- Odometer-based input with automatic distance computation.
- Photo / OCR entry using on-device Tesseract.
- Auto-classification of pump, odometer, and receipt photos.
- Cached photo drafts that survive app restarts.
- Dashboard with cost, efficiency, and usage metrics.
- Refill history with edit and delete.
- FX conversion to home currency with cached ECB rates.
- Settings for home currency, default distance/volume/currency units.
