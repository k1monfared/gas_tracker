# Simulated session: d4-warning

Setup: seed=few-refills.json, home currency EUR, input currency EUR, phone language en-IE
Screen: phone, 393 x 851 dp, font scale 1.0, light mode. Today is 2026-12-30.

### Step 0: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Wed, 30 Dec 2026
[field] Odometer | last logged: 13,337 km = ""
[button] km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 1: fill "Odometer" "14600"
Result: typed "14600" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Wed, 30 Dec 2026
[field] Odometer | last logged: 13,337 km = "14600" (focused)
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "1263"
[field] Fuel amount = ""
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 2: fill "Fuel amount" "10"
Result: typed "10" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Wed, 30 Dec 2026
[field] Odometer | last logged: 13,337 km = "14600"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "1263"
[field] Fuel amount = "10" (focused)
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 3: tap "Save fill-up"

HARNESS STALLED for 75 seconds during: ### Step 3: tap "Save fill-up"
