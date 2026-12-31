# Simulated session: p10-kai

Persona: 29, delivery driver in Melbourne, uses dark mode. Their car's odometer display is hard to read so they reset the trip meter at every fill-up and type the trip distance. AUD, km, litres. Has history from 13 months.

Setup: seed=trip-km-aud.json, home currency AUD, distance unit KM, volume unit LITER, input currency AUD, phone language en-AU, economy unit L_PER_100_KM
Screen: phone, 393 x 851 dp, font scale 1.0, dark mode. Today is 2026-12-31.

### Step 0: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 1: note
> Kai. Delivery driver in Melbourne, dark mode on. I can't read my odometer half the time so I reset the trip meter at every fill. Trip says 318.4 km since yesterday's fill at Ampol.
Screen now: (unchanged)

### Step 2: see
Screen now: (unchanged)
Screenshot: screen-1.png

### Step 3: fill "Distance since last fill-up" "318.4"
Result: typed "318.4" into field "Distance since last fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "318.4" (focused)
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 4: fill "Fuel amount" "29.61"
Result: typed "29.61" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "318.4"
[field] Fuel amount = "29.61" (focused)
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 5: fill "Total paid" "57.43"
Result: typed "57.43" into field "Total paid"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "318.4"
[field] Fuel amount = "29.61"
[button] Fuel amount unit: L | L
[field] Price per L | AUD/L | worked out from the amount and total = "1.94"
[field] Total paid | optional = "57.43" (focused)
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 6: see
Screen now: (unchanged)
Screenshot: screen-2.png

### Step 7: note
> Price per litre should work itself out, about 1.94.
Screen now: (unchanged)

### Step 8: tap "BP"
Result: tapped button "BP"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "318.4"
[field] Fuel amount = "29.61"
[button] Fuel amount unit: L | L
[field] Price per L | AUD/L | worked out from the amount and total = "1.94"
[field] Total paid | optional = "57.43" (focused)
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "BP"
[button] More details
[button] Save fill-up
```

### Step 9: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "318.4"
[field] Fuel amount = "29.61"
[button] Fuel amount unit: L | L
[field] Price per L | AUD/L | worked out from the amount and total = "1.94"
[field] Total paid | optional = "57.43" (focused)
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "BP"
[button] More details
[button] Read numbers from a photo (experimental)
[button] Save fill-up
```

### Step 10: see
Screen now: (unchanged)
Screenshot: screen-3.png

### Step 11: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = "" (focused)
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] BP
[button] Ampol
[button] 7-Eleven
[button] More details
[button] Read numbers from a photo (experimental)
[button] Save fill-up
Fill-up saved. This tank: 9.3 L/100 km.
[button] Dismiss
```

### Step 12: see
Screen now: (unchanged)
Screenshot: screen-4.png

### Step 13: note
> 29.61 litres over 318.4 km is about 9.3 L/100 km. That's what I want it to say.
Screen now: (unchanged)

### Step 14: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
31 fill-ups · 2,439.50 AUD
December 2026
392.73 AUD spent
[tappable] Thu, 31 Dec 2026 | 29.61 L  ·  57.43 AUD  ·  1.94 AUD/L | 318.4 km driven | 9.3 L/100 km  ·  BP
[button] Edit fill-up from Thu, 31 Dec 2026 | Edit
[button] Delete fill-up from Thu, 31 Dec 2026 | Delete
[tappable] Wed, 30 Dec 2026 | 48.05 L  ·  91.35 AUD  ·  1.901 AUD/L | 570.4 km driven | 8.4 L/100 km  ·  Ampol
[button] Edit fill-up from Wed, 30 Dec 2026 | Edit
[button] Delete fill-up from Wed, 30 Dec 2026 | Delete
[tappable] Sat, 26 Dec 2026 | 40.32 L  ·  77.67 AUD  ·  1.926 AUD/L | 524.7 km driven | 7.7 L/100 km  ·  BP
[button] Edit fill-up from Sat, 26 Dec 2026 | Edit
[button] Delete fill-up from Sat, 26 Dec 2026 | Delete
[tappable] Sat, 12 Dec 2026 | 45.56 L  ·  93.35 AUD  ·  2.049 AUD/L | 538.2 km driven | 8.5 L/100 km  ·  BP
[button] Edit fill-up from Sat, 12 Dec 2026 | Edit
[button] Delete fill-up from Sat, 12 Dec 2026 | Delete
[tappable] Tue, 1 Dec 2026 | 36.08 L  ·  72.93 AUD  ·  2.021 AUD/L | 470.6 km driven | 7.7 L/100 km  ·  BP
[button] Edit fill-up from Tue, 1 Dec 2026 | Edit
[button] Delete fill-up from Tue, 1 Dec 2026 | Delete
```

### Step 15: see
Screen now: (unchanged)
Screenshot: screen-5.png

### Step 16: note
> Does the entry show 318.4 km driven, even without an odometer?
Screen now: (unchanged)

### Step 17: note
> Midday top-up, didn't fill all the way. Trip meter reset again this morning, now 142 km.
Screen now: (unchanged)

### Step 18: tap "Log"
Result: tapped tab "Log"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 19: fill "Distance since last fill-up" "142"
Result: typed "142" into field "Distance since last fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "142" (focused)
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 20: fill "Fuel amount" "15"
Result: typed "15" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "142"
[field] Fuel amount = "15" (focused)
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 21: fill "Total paid" "29.10"
Result: typed "29.10" into field "Total paid"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "142"
[field] Fuel amount = "15"
[button] Fuel amount unit: L | L
[field] Price per L | AUD/L | worked out from the amount and total = "1.94"
[field] Total paid | optional = "29.10" (focused)
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 22: tap "Filled the tank"
Result: tapped switch "Filled the tank | Turn off if you did not fill up all the way. Fuel economy is t"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "142"
[field] Fuel amount = "15"
[button] Fuel amount unit: L | L
[field] Price per L | AUD/L | worked out from the amount and total = "1.94"
[field] Total paid | optional = "29.10" (focused)
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (off)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 23: tap "Ampol"
Result: tapped button "Ampol"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "142"
[field] Fuel amount = "15"
[button] Fuel amount unit: L | L
[field] Price per L | AUD/L | worked out from the amount and total = "1.94"
[field] Total paid | optional = "29.10" (focused)
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (off)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Ampol"
[button] More details
[button] Save fill-up
```

### Step 24: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "142"
[field] Fuel amount = "15"
[button] Fuel amount unit: L | L
[field] Price per L | AUD/L | worked out from the amount and total = "1.94"
[field] Total paid | optional = "29.10" (focused)
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (off)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Ampol"
[button] More details
[button] Read numbers from a photo (experimental)
[button] Save fill-up
```

### Step 25: see
Screen now: (unchanged)
Screenshot: screen-6.png

### Step 26: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = "" (focused)
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] BP
[button] Ampol
[button] 7-Eleven
[button] More details
[button] Read numbers from a photo (experimental)
[button] Save fill-up
Partial fill saved. Fuel economy is worked out at your next full tank.
[button] Dismiss
```

### Step 27: see
Screen now: (unchanged)
Screenshot: screen-7.png

### Step 28: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
32 fill-ups · 2,468.60 AUD
December 2026
421.83 AUD spent
[tappable] Thu, 31 Dec 2026 | 29.61 L  ·  57.43 AUD  ·  1.94 AUD/L | 318.4 km driven | 9.3 L/100 km  ·  BP
[button] Edit fill-up from Thu, 31 Dec 2026 | Edit
[button] Delete fill-up from Thu, 31 Dec 2026 | Delete
[tappable] Thu, 31 Dec 2026 | 15 L  ·  29.10 AUD  ·  1.94 AUD/L | 142 km driven | Partial fill  ·  Ampol
[button] Edit fill-up from Thu, 31 Dec 2026 | Edit
[button] Delete fill-up from Thu, 31 Dec 2026 | Delete
[tappable] Wed, 30 Dec 2026 | 48.05 L  ·  91.35 AUD  ·  1.901 AUD/L | 570.4 km driven | 8.4 L/100 km  ·  Ampol
[button] Edit fill-up from Wed, 30 Dec 2026 | Edit
[button] Delete fill-up from Wed, 30 Dec 2026 | Delete
[tappable] Sat, 26 Dec 2026 | 40.32 L  ·  77.67 AUD  ·  1.926 AUD/L | 524.7 km driven | 7.7 L/100 km  ·  BP
[button] Edit fill-up from Sat, 26 Dec 2026 | Edit
[button] Delete fill-up from Sat, 26 Dec 2026 | Delete
[tappable] Sat, 12 Dec 2026 | 45.56 L  ·  93.35 AUD  ·  2.049 AUD/L | 538.2 km driven | 8.5 L/100 km  ·  BP
[button] Edit fill-up from Sat, 12 Dec 2026 | Edit
[button] Delete fill-up from Sat, 12 Dec 2026 | Delete
[tappable] Tue, 1 Dec 2026 | 36.08 L  ·  72.93 AUD  ·  2.021 AUD/L | 470.6 km driven | 7.7 L/100 km  ·  BP
Partial fill saved. Fuel economy is worked out at your next full tank.
[button] Dismiss
```

### Step 29: see
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
32 fill-ups · 2,468.60 AUD
December 2026
421.83 AUD spent
[tappable] Thu, 31 Dec 2026 | 29.61 L  ·  57.43 AUD  ·  1.94 AUD/L | 318.4 km driven | 9.3 L/100 km  ·  BP
[button] Edit fill-up from Thu, 31 Dec 2026 | Edit
[button] Delete fill-up from Thu, 31 Dec 2026 | Delete
[tappable] Thu, 31 Dec 2026 | 15 L  ·  29.10 AUD  ·  1.94 AUD/L | 142 km driven | Partial fill  ·  Ampol
[button] Edit fill-up from Thu, 31 Dec 2026 | Edit
[button] Delete fill-up from Thu, 31 Dec 2026 | Delete
[tappable] Wed, 30 Dec 2026 | 48.05 L  ·  91.35 AUD  ·  1.901 AUD/L | 570.4 km driven | 8.4 L/100 km  ·  Ampol
[button] Edit fill-up from Wed, 30 Dec 2026 | Edit
[button] Delete fill-up from Wed, 30 Dec 2026 | Delete
[tappable] Sat, 26 Dec 2026 | 40.32 L  ·  77.67 AUD  ·  1.926 AUD/L | 524.7 km driven | 7.7 L/100 km  ·  BP
[button] Edit fill-up from Sat, 26 Dec 2026 | Edit
[button] Delete fill-up from Sat, 26 Dec 2026 | Delete
[tappable] Sat, 12 Dec 2026 | 45.56 L  ·  93.35 AUD  ·  2.049 AUD/L | 538.2 km driven | 8.5 L/100 km  ·  BP
[button] Edit fill-up from Sat, 12 Dec 2026 | Edit
[button] Delete fill-up from Sat, 12 Dec 2026 | Delete
[tappable] Tue, 1 Dec 2026 | 36.08 L  ·  72.93 AUD  ·  2.021 AUD/L | 470.6 km driven | 7.7 L/100 km  ·  BP
```
Screenshot: screen-8.png

### Step 30: note
> Partial fill should be marked as one and not give a crazy L/100 km.
Screen now: (unchanged)

### Step 31: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: AUD | AUD
Fuel economy, all time: 8.0 L/100 km
Last full tank: 9.3 L/100 km, Thu, 31 Dec 2026
Spent this month: 421.83 AUD
Average price: 1.959 AUD/L
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 3 months · 10 fill-ups
Monthly spend: 239.03 AUD, estimated
Monthly distance: 1,493 km, estimated
Fuel economy in this period: 7.9 L/100 km
Cost per km: 0.156 AUD/km
Cost per month (AUD)
Chart of Cost per month. 12 points. Latest value 421.83 AUD.
```

### Step 32: see
Screen now: (unchanged)
Screenshot: screen-9.png

### Step 33: note
> Spending: this month, a typical month, and the year. I spend heaps on fuel for work, need this for tax time.
Screen now: (unchanged)

### Step 34: tap "Weekly"
Result: tapped checkbox "Weekly"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: AUD | AUD
Fuel economy, all time: 8.0 L/100 km
Last full tank: 9.3 L/100 km, Thu, 31 Dec 2026
Spent this month: 421.83 AUD
Average price: 1.959 AUD/L
Show spending
[checkbox] Weekly (selected)
[checkbox] Monthly
[checkbox] Yearly
Based on last 20 days · 5 fill-ups
Weekly spend: 94.15 AUD, estimated
Weekly distance: 573 km, estimated
Fuel economy in this period: 8.4 L/100 km
Cost per km: 0.164 AUD/km
Cost per month (AUD)
Chart of Cost per month. 12 points. Latest value 421.83 AUD.
```

### Step 35: see
Screen now: (unchanged)
Screenshot: screen-10.png

### Step 36: tap "Yearly"
Result: tapped checkbox "Yearly"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: AUD | AUD
Fuel economy, all time: 8.0 L/100 km
Last full tank: 9.3 L/100 km, Thu, 31 Dec 2026
Spent this month: 421.83 AUD
Average price: 1.959 AUD/L
Show spending
[checkbox] Weekly
[checkbox] Monthly
[checkbox] Yearly (selected)
Based on last year · 32 fill-ups
Past year spend: 2,468.60 AUD
Past year distance: 15,798 km
Fuel economy in this period: 8.0 L/100 km
Cost per km: 0.156 AUD/km
Cost per month (AUD)
Chart of Cost per month. 12 points. Latest value 421.83 AUD.
Fuel economy per tank (L/100 km)
Chart of Fuel economy per tank (L/100 km). 26 points. Latest value 9.3 L/100 km.
```

### Step 37: see
Screen now: (unchanged)
Screenshot: screen-11.png

### Step 38: note
> The year should be roughly 2,400 dollars plus today's two.
Screen now: (unchanged)

### Step 39: tap "Monthly"
Result: tapped checkbox "Monthly"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: AUD | AUD
Fuel economy, all time: 8.0 L/100 km
Last full tank: 9.3 L/100 km, Thu, 31 Dec 2026
Spent this month: 421.83 AUD
Average price: 1.959 AUD/L
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 3 months · 10 fill-ups
Monthly spend: 239.03 AUD, estimated
Monthly distance: 1,493 km, estimated
Fuel economy in this period: 7.9 L/100 km
Cost per km: 0.156 AUD/km
Cost per month (AUD)
Chart of Cost per month. 12 points. Latest value 421.83 AUD.
```

### Step 40: see
Screen now: (unchanged)
Screenshot: screen-12.png

### Step 41: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: 7.9 L/100 km
Cost per km: 0.156 AUD/km
Cost per month (AUD)
Chart of Cost per month. 12 points. Latest value 421.83 AUD.
Fuel economy per tank (L/100 km)
Chart of Fuel economy per tank (L/100 km). 26 points. Latest value 9.3 L/100 km.
Price per L (AUD)
Chart of Price per L (AUD). 26 points. Latest value 1.94 AUD/L.
```

### Step 42: see
Screen now: (unchanged)
Screenshot: screen-13.png

### Step 43: note
> Dark mode charts. Can I read the lines, axis numbers and month labels at night in the car?
Screen now: (unchanged)

### Step 44: scroll "down"
Result: scrolled down
Screen now: (unchanged)

### Step 45: see
Screen now: (unchanged)
Screenshot: screen-14.png

### Step 46: scroll "down"
Result: scrolled down
Screen now: (unchanged)

### Step 47: see
Screen now: (unchanged)
Screenshot: screen-15.png

### Step 48: scroll "down"
Result: scrolled down
Screen now: (unchanged)

### Step 49: see
Screen now: (unchanged)
Screenshot: screen-16.png

### Step 50: scroll "up"
Result: scrolled up
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: AUD | AUD
Fuel economy, all time: 8.0 L/100 km
Last full tank: 9.3 L/100 km, Thu, 31 Dec 2026
Spent this month: 421.83 AUD
Average price: 1.959 AUD/L
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 3 months · 10 fill-ups
Monthly spend: 239.03 AUD, estimated
Monthly distance: 1,493 km, estimated
Fuel economy in this period: 7.9 L/100 km
Cost per km: 0.156 AUD/km
Cost per month (AUD)
Chart of Cost per month. 12 points. Latest value 421.83 AUD.
```

### Step 51: scroll "up"
Result: scrolled up
Screen now: (unchanged)

### Step 52: scroll "up"
Result: scrolled up
Screen now: (unchanged)

### Step 53: see
Screen now: (unchanged)
Screenshot: screen-17.png

### Step 54: tap "Settings"
Result: tapped tab "Settings"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Settings
Units and currency
Home currency
[button] Home currency: AUD | AUD
Distance
[button] Distance: km | km
Fuel amount
[button] Fuel amount: L | L
Fuel economy
[button] Fuel economy: L/100 km | L/100 km
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

### Step 55: see
Screen now: (unchanged)
Screenshot: screen-18.png

### Step 56: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Home currency
[button] Home currency: AUD | AUD
Distance
[button] Distance: km | km
Fuel amount
[button] Fuel amount: L | L
Fuel economy
[button] Fuel economy: L/100 km | L/100 km
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

### Step 57: see
Screen now: (unchanged)
Screenshot: screen-19.png

### Step 58: note
> Overall: is anything grey-on-black I can't read? The tabs at the top?
Screen now: (unchanged)

### Step 59: tap "Log"
Result: tapped tab "Log"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: AUD | AUD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 60: see
Screen now: (unchanged)
Screenshot: screen-20.png

