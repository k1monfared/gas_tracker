# Gas Tracker

<img src="docs/logo-512.png" alt="Gas Tracker logo" width="120" height="120">

**Fuel usage and cost tracking for one car**

[Website](http://k1monfared.com/gas_tracker/) | [Download APK](https://github.com/k1monfared/gas_tracker/releases/latest) | [Changelog](CHANGELOG.md)

**Status**: POC | **Version**: 0.4.0 | **License**: GPL-3.0 | **Min Android**: 10.0+

---

## What is Gas Tracker?

Gas Tracker is a simple, private Android app for tracking how much fuel your car uses and how much it costs. Log each fill-up in a few seconds; the app works out fuel economy per tank, what you spend per week, month and year, and what driving costs you per km or mile. Partial fills and forgotten fill-ups are handled without spoiling your averages.

All data stays on your device and the app works fully offline. There are no ads and no accounts. Two optional cloud touches, both avoidable:

- Currency conversion rates are fetched from frankfurter.dev only when you log a fill-up in a currency other than your home currency, and cached locally.
- Android's automatic cloud backup can include your refill history, settings, and cached rates. This follows your device's backup setting, so you can turn it off entirely in Android's backup settings. Receipt photos are never backed up.

---

## Features

### Logging a fill-up

- Type the odometer reading and the distance since the last fill-up is filled in, or type a trip reading instead.
- Enter any two of fuel amount, price per unit and total paid; the third is worked out.
- Mark a partial fill ("Filled the tank" off): its fuel counts toward the next full tank.
- Mark a forgotten fill-up ("I forgot to log a fill-up before this one"): that stretch is left out of fuel economy.
- Recent stations are one tap away; octane and a note are under "More details".
- Warnings for an unusually high or low consumption, a likely duplicate, and a price typed in cents or pence (with a one-tap fix).
- Units follow your phone's region on first run (km or miles, litres or US gallons, currency), and can be changed any time.

### Photo / OCR entry

- Take a photo of the pump display or odometer, or pick one from the gallery.
- Tesseract OCR runs on your device and extracts the numbers.
- The app auto-classifies the photo as pump, odometer, or receipt.
- Extracted values appear as drafts at the top of the form and are prefilled for you to review before saving.
- Drafts are cached locally, so they survive app restarts. Draft photos are stored downscaled to at most 1600 px to bound storage use.

### Dashboard and history

- Fuel economy all time and per tank, in L/100 km, km/L, mpg (US) or mpg (UK).
- Weekly, monthly and yearly spend and distance, projected from recent fill-ups when there are enough, with the real totals otherwise. The caption says exactly which fill-ups it is based on. Cost per km or mile always matches the spend and distance shown beside it.
- Charts of cost per month, fuel economy per tank and price per unit.
- History grouped by month, with each month's spend, the tank's fuel economy, partial and missed tags, and Edit and Delete on every row. Delete can be undone.
- Backup to a JSON file, restore that either adds the backup to your history or replaces it, and export to a spreadsheet (CSV) with trip distance and L/100 km per tank.
- Foreign costs are converted to your home currency using ECB reference rates cached locally, and the rate used is shown. Missing rates stay blank instead of being estimated.
- Fill-up history is versioned JSON with a backup copy. A damaged file is never treated as an empty log.

---

## Install

1. Download the latest APK from [GitHub Releases](https://github.com/k1monfared/gas_tracker/releases/latest).
2. Open the APK on your Android 10+ device and allow installation from your browser/file manager.
3. Open Gas Tracker and log your first refill.

For automatic updates, point [Obtainium](https://github.com/ImranR98/Obtainium) at this repository.

---

## Notes

- The debug APK is about 24 MB. The English Tesseract model is gzip-compressed in the APK and unpacked on first OCR use.
- OCR classification is rule-based. If a photo is misclassified, remove the draft and take a clearer photo.
- Camera capture works on real devices. The emulator camera app on the test AVD crashes, so the camera path has only been verified via intent setup there.

---

## Known issues and to do

Fixed in v0.4.0 from the v0.3.0 list: a failed import is now reported as a failure; the FX refresh is guarded against errors; window captions use string resources.

Still open:

- OCR is not doing its work. Tesseract accuracy on real pump, odometer, and receipt photos is inadequate, so photo entry is unreliable in practice and is marked experimental in the app. An LLM-based replacement will be tested before further investment in OCR heuristics.
- Stored photo drafts are the only surviving copy of the photo and are capped at 1600 px JPEG quality 85.
- One car only.
- `TessdataInstaller` first-run race: two overlapping first OCR runs share a temp path and can publish a truncated model.
- Export, import, and history load run on the main thread. Files are small, so this is a convention note.
- Simulated-user findings not yet addressed are listed in `sim/rounds/r3/issues.json` (see "Testing with simulated users" below).

---

## For developers

### Architecture

The project has two mirrored cores:

- `gas_tracker/`: Python reference implementation and tests.
- `android/app/src/main/java/com/k1/gastracker/core/`: Kotlin port used by the Android app.

Both cores implement the same processing pipeline: canonicalize units, merge same-day fill-ups, work out distances from odometer readings, interpolate missing distances (marking them as estimated), split fill-ups into full-tank segments for fuel economy, compute windowed metrics, and convert costs via cached FX rates. Shared numeric cases live in `tests/fixtures/core_cases.json`.

The Android UI is built with Jetpack Compose. State is held in `AppViewModel` and persisted with:

- `files/refills.json` for refills (schema version 1, plus `.bak`)
- `files/fx_cache.json` for exchange rates
- `files/photo_cache.json` and `files/photos/` for OCR drafts
- `SharedPreferences` for settings

Architecture, data format, privacy, and release notes live in `docs/`.

### Project structure

```
gas_tracker/
├── gas_tracker/                  # Python core library and tests
├── android/
│   ├── app/src/main/java/com/k1/gastracker/
│   │   ├── core/                 # Kotlin core (mirrors Python)
│   │   ├── data/                 # Persistence, FX, OCR, photo cache
│   │   └── ui/                   # Jetpack Compose screens
│   └── app/build.gradle.kts
├── docs/                         # GitHub Pages site plus architecture notes
├── README.md
├── readme.log                    # Spec, roadmap, and decision log
└── CHANGELOG.md
```

### Build and test

Python (from repo root):

```bash
python3 -m pip install -e ".[test]"
python3 -m pytest -q
```

Android (from `android/`, JDK 21):

```bash
./gradlew :app:testDebugUnitTest :app:assembleDebug
```

Use JDK 17 or 21 to run Gradle, not Android Studio's bundled JBR 25. CI pins Temurin 21.

### Testing with simulated users

`sim/` holds a test rig that drives the real app screens (Robolectric, JVM only) from JSON scripts, and records what a screen reader would announce after every step plus screenshots. Personas in `sim/personas.json` each write a script for what they want to do (Pass A), the rig runs it, and they review the transcript and screenshots in character (Pass B). The method is in `sim/AGENT-BRIEF.md`.

- Scripts: `sim/rounds/<round>/scripts/*.json`. Seed histories: `sim/fixtures/` (generated by `python3 sim/make_fixtures.py`).
- To run a round on GitHub Actions, edit `sim/run-request.json` (`scripts`, `out`, `label`) and push. The "Simulated users" workflow runs each script and commits the transcripts and screenshots to `out`.
- To run locally (needs the Android SDK), from `android/`, with absolute paths: `./gradlew :app:testDebugUnitTest --tests 'com.k1.gastracker.sim.SimRunTest' -Psim.dir=$PWD/../sim/rounds/r3/scripts -Psim.out=$PWD/../sim/rounds/r3/out -Psim.fixtures=$PWD/../sim/fixtures`. Without `-Psim.dir` the regular test run skips the rig.
- Each round's feedback is in `out/<persona>/feedback.md`, and all issues of a round are in `sim/rounds/<round>/issues.json`.

Debug APK output:

```
android/app/build/outputs/apk/debug/app-debug.apk
```

### Tech stack

| | |
|---|---|
| Language | Kotlin (Android), Python (reference core) |
| Min SDK | API 29 (Android 10) |
| Target SDK | API 36 |
| UI | Jetpack Compose |
| Persistence | kotlinx.serialization + SharedPreferences |
| OCR | Tesseract (tess-two) |
| FX rates | frankfurter.dev / ECB |

### Contributing

1. Fork the repository.
2. Create a feature branch from `master`.
3. Keep the Python and Kotlin cores behaviorally identical.
4. Add or update tests in both codebases.
5. Submit a pull request with a clear description.

### License

Gas Tracker is released under the **GNU General Public License v3.0** (GPL-3.0).

This means anyone can use, study, modify, and distribute the app, but any distributed derivative must also be released under GPL-3.0 and include its source code. This keeps the project and its improvements open.

The bundled Tesseract OCR model and the `tess-two` library are Apache-2.0 licensed, which is compatible with GPL-3.0. Jetpack Compose and Material3 dependencies are also Apache-2.0 and compatible.
