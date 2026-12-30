# Simulated session: explore-fresh

Persona: Baseline walk-through of a fresh install (no history) of the original app.

Setup: seed=none (fresh install)
Screen: phone, 393 x 851 dp, font scale 1.0, light mode. Today is 2026-12-30.

### Step 0: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Photo entry
[button] Take photo
[button] Pick photo
[field] Distance driven | since previous refill = ""
[button] km
[field] Odometer reading | current mileage on the car = ""
[button] km
[field] Fuel filled = ""
[button] L
[field] Total cost = ""
[button] EUR
[field] Octane | optional = ""
[field] Station | optional = ""
[button] 2026-12-30
[button] Save refill
```

### Step 1: see
Screen now: (unchanged)
Screenshot: unavailable (ComposeTimeoutException: Condition still not satisfied after 2000 ms)

### Step 2: scroll
Result: scrolled down
Screen now: (unchanged)

### Step 3: see
Screen now: (unchanged)
Screenshot: unavailable (ComposeTimeoutException: Condition still not satisfied after 2000 ms)

### Step 4: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Chart currency
[checkbox] EUR (selected)
[checkbox] USD
[checkbox] GBP
[checkbox] CAD
[checkbox] CHF
[checkbox] SEK
[checkbox] NOK
[checkbox] DKK
[checkbox] PLN
[checkbox] CZK
[checkbox] TRY
[checkbox] Daily
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on no data
Spend in view: -. unavailable
Spend in view
-
Unavailable because a conversion or value is missing
Distance in view: -. unavailable
Distance in view
-
Unavailable because a conversion or value is missing
Consumption: -. unavailable
Consumption
-
Unavailable because a conversion or value is missing
Efficiency: -. unavailable
Efficiency
-
Unavailable because a conversion or value is missing
Cost per km: -. unavailable
Cost per km
-
Unavailable because a conversion or value is missing
Avg price: -/L
Avg price
-/L
Cost per month
Chart of Cost per month. 0 points. Latest value -.
```

### Step 5: see
Screen now: (unchanged)
Screenshot: unavailable (ComposeTimeoutException: Condition still not satisfied after 2000 ms)

### Step 6: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
No refills logged yet.
```

### Step 7: see
Screen now: (unchanged)
Screenshot: unavailable (ComposeTimeoutException: Condition still not satisfied after 2000 ms)

### Step 8: tap "Settings"
Result: tapped tab "Settings"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Settings
Home currency
[button] EUR
Default distance unit
[button] km
Default volume unit
[button] L
FX rates
Rates cached locally when available.
Backup and restore
Exports a versioned JSON copy of your refills. Photos and OCR drafts are not included.
[button] Export history
[button] Import history
Refill history is stored on this device. Exchange rates are requested from frankfurter.dev. Receipt photos stay local and are excluded from cloud backup.
```

### Step 9: see
Screen now: (unchanged)
Screenshot: unavailable (ComposeTimeoutException: Condition still not satisfied after 2000 ms)

### Step 10: tap "Log"
Result: tapped tab "Log"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Photo entry
[button] Take photo
[button] Pick photo
[field] Distance driven | since previous refill = ""
[button] km
[field] Odometer reading | current mileage on the car = ""
[button] km
[field] Fuel filled = ""
[button] L
[field] Total cost = ""
[button] EUR
[field] Octane | optional = ""
[field] Station | optional = ""
[button] 2026-12-30
[button] Save refill
```

### Step 11: fill "Fuel filled" "42.5"
Result: typed "42.5" into field "Fuel filled"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Photo entry
[button] Take photo
[button] Pick photo
[field] Distance driven | since previous refill = ""
[button] km
[field] Odometer reading | current mileage on the car = ""
[button] km
[field] Fuel filled = "42.5" (focused)
[button] L
[field] Total cost = ""
[button] EUR
[field] Octane | optional = ""
[field] Station | optional = ""
[button] 2026-12-30
[button] Save refill
```

### Step 12: fill "Total cost" "74.10"
Result: typed "74.10" into field "Total cost"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Photo entry
[button] Take photo
[button] Pick photo
[field] Distance driven | since previous refill = ""
[button] km
[field] Odometer reading | current mileage on the car = ""
[button] km
[field] Fuel filled = "42.5"
[button] L
[field] Total cost = "74.10" (focused)
[button] EUR
[field] Octane | optional = ""
[field] Station | optional = ""
[button] 2026-12-30
[button] Save refill
```

### Step 13: fill "Odometer reading" "51234"
Result: typed "51234" into field "Odometer reading"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Photo entry
[button] Take photo
[button] Pick photo
[field] Distance driven | since previous refill = ""
[button] km
[field] Odometer reading | current mileage on the car = "51234" (focused)
[button] km
[field] Fuel filled = "42.5"
[button] L
[field] Total cost = "74.10"
[button] EUR
[field] Octane | optional = ""
[field] Station | optional = ""
[button] 2026-12-30
[button] Save refill
```

### Step 14: tap "Save refill"
Result: tapped button "Save refill"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Photo entry
[button] Take photo
[button] Pick photo
[field] Distance driven | since previous refill = ""
[button] km
[field] Odometer reading | previous logged: 51234.0 km = "" (focused)
[button] km
[field] Fuel filled = ""
[button] L
[field] Total cost = ""
[button] EUR
[field] Octane | optional = ""
[field] Station | optional = ""
[button] 2026-12-30
[button] Save refill
```

### Step 15: see
Screen now: (unchanged)
Screenshot: unavailable (ComposeTimeoutException: Condition still not satisfied after 2000 ms)

### Step 16: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] 2026-12-30 42.50 L 74.10 EUR | 2026-12-30 | 42.50 L  ·  51234 km  ·  74.10 EUR  ≈  74.10 EUR
[button] Delete
```

### Step 17: see
Screen now: (unchanged)
Screenshot: unavailable (ComposeTimeoutException: Condition still not satisfied after 2000 ms)

### Step 18: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Chart currency
[checkbox] EUR (selected)
[checkbox] USD
[checkbox] GBP
[checkbox] CAD
[checkbox] CHF
[checkbox] SEK
[checkbox] NOK
[checkbox] DKK
[checkbox] PLN
[checkbox] CZK
[checkbox] TRY
[checkbox] Daily
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 1 days · 1 refill
Spend in view: 74.10 EUR
Spend in view
74.10 EUR
Distance in view: -. unavailable
Distance in view
-
Unavailable because a conversion or value is missing
Too little history to estimate a rate. Showing totals for the refills in view, not a projected monthly amount.
Consumption: -. unavailable
Consumption
-
Unavailable because a conversion or value is missing
Efficiency: -. unavailable
Efficiency
-
Unavailable because a conversion or value is missing
Cost per km: -. unavailable
Cost per km
-
Unavailable because a conversion or value is missing
Avg price: 1.74 EUR/L
Avg price
1.74 EUR/L
Cost per month
Chart of Cost per month. 1 points. Latest value 74.10 EUR.
```

### Step 19: see
Screen now: (unchanged)
Screenshot: unavailable (ComposeTimeoutException: Condition still not satisfied after 2000 ms)

