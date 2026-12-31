# Simulated session: p04-lukas

Persona: Lukas, 52, Stuttgart engineer and economy enthusiast, logs precisely, notes tyre changes, wants charts and a CSV export; spots wrong numbers.

Setup: seed=steady-km-eur.json, home currency EUR, distance unit KM, volume unit LITER, input currency EUR, phone language de-DE, economy unit L_PER_100_KM
Screen: phone, 393 x 851 dp, font scale 1.0, light mode. Today is 2026-12-31.

### Step 0: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Do., 31.12.2026
[field] Odometer | last logged: 54.633 km = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 1: note
> Fill-up today at Aral. Odometer 55.148 km, 35,61 L, 1,779 EUR/L. Winter tyres went on last week, I want that in the log so I can compare winter consumption later.
Screen now: (unchanged)

### Step 2: see
Screen now: (unchanged)
Screenshot: screen-1.png

### Step 3: fill "Odometer" "55148"
Result: typed "55148" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Do., 31.12.2026
[field] Odometer | last logged: 54.633 km = "55148" (focused)
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "515"
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 4: see
Screen now: (unchanged)
Screenshot: screen-2.png

### Step 5: note
> Distance since last should be 515 km (55.148 minus 54.633).
Screen now: (unchanged)

### Step 6: fill "Fuel amount" "35,61"
Result: typed "35,61" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Do., 31.12.2026
[field] Odometer | last logged: 54.633 km = "55148"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "515"
[field] Fuel amount = "35,61" (focused)
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 7: fill "Price per" "1,779"
Result: typed "1,779" into field "Price per L"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Do., 31.12.2026
[field] Odometer | last logged: 54.633 km = "55148"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "515"
[field] Fuel amount = "35,61"
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | optional, fill in any two of amount, price and total = "1,779" (focused)
[field] Total paid | worked out from the amount and price = "63,35"
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 8: see
Screen now: (unchanged)
Screenshot: screen-3.png

### Step 9: note
> Total should be 63,35 EUR. I type decimals with a comma, as everyone here does. Let's see if it copes.
Screen now: (unchanged)

### Step 10: tap "Aral"
Result: tapped button "Aral"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 54.633 km = "55148"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "515"
[field] Fuel amount = "35,61"
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | optional, fill in any two of amount, price and total = "1,779" (focused)
[field] Total paid | worked out from the amount and price = "63,35"
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Aral"
[button] More details
[button] Save fill-up
```

### Step 11: tap "More details"
Result: tapped button "More details"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 54.633 km = "55148"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "515"
[field] Fuel amount = "35,61"
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | optional, fill in any two of amount, price and total = "1,779" (focused)
[field] Total paid | worked out from the amount and price = "63,35"
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Aral"
[button] More details
[field] Octane | optional = ""
[button] Save fill-up
```

### Step 12: see
Screen now: (unchanged)
Screenshot: screen-4.png

### Step 13: fill "Octane" "95"
Result: typed "95" into field "Octane"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "515"
[field] Fuel amount = "35,61"
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | optional, fill in any two of amount, price and total = "1,779"
[field] Total paid | worked out from the amount and price = "63,35"
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Aral"
[button] More details
[field] Octane | optional = "95" (focused)
[button] Save fill-up
```

### Step 14: fill "Note" "Winterreifen montiert (Conti TS 870), 2,4 bar"
Result: typed "Winterreifen montiert (Conti TS 870), 2,4 bar" into field "Note"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Fuel amount = "35,61"
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | optional, fill in any two of amount, price and total = "1,779"
[field] Total paid | worked out from the amount and price = "63,35"
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Aral"
[button] More details
[field] Octane | optional = "95"
[field] Note | optional = "Winterreifen montiert (Conti TS 870), 2,4 bar" (focused)
[button] Save fill-up
```

### Step 15: see
Screen now: (unchanged)
Screenshot: screen-5.png

### Step 16: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Aral
[button] Shell
[button] Total
[button] More details
[field] Octane | optional = ""
[button] Save fill-up
Fill-up saved. This tank: 6,9 L/100 km.
[button] Dismiss
```

### Step 17: see
Screen now: (unchanged)
Screenshot: screen-6.png

### Step 18: note
> Expected: 35,61 L / 515 km = 6,91 L/100 km, so 6,9 shown.
Screen now: (unchanged)

### Step 19: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: EUR | EUR
Fuel economy, all time: 6,9 L/100 km
Last full tank: 6,9 L/100 km, Do., 31.12.2026
Spent this month: 188,63 EUR
Average price: 1,823 EUR/L
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on since 17 Okt. · 6 fill-ups
Monthly spend: 130,15 EUR, estimated
Monthly distance: 1.060 km, estimated
Fuel economy in this period: 6,7 L/100 km
Cost per km: 0,123 EUR/km
Cost per month (EUR)
Chart of Cost per month. 12 points. Latest value 188,63 EUR.
```

### Step 20: see
Screen now: (unchanged)
Screenshot: screen-7.png

### Step 21: note
> Fuel economy and last full tank should both reflect today now. Cost per km should be near 0,12 EUR.
Screen now: (unchanged)

### Step 22: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: 6,7 L/100 km
Cost per km: 0,123 EUR/km
Cost per month (EUR)
Chart of Cost per month. 12 points. Latest value 188,63 EUR.
Fuel economy per tank (L/100 km)
Chart of Fuel economy per tank (L/100 km). 26 points. Latest value 6,9 L/100 km.
Price per L (EUR)
Chart of Price per L (EUR). 26 points. Latest value 1,779 EUR/L.
```

### Step 23: see
Screen now: (unchanged)
Screenshot: screen-8.png

### Step 24: scroll "down"
Result: scrolled down
Screen now: (unchanged)

### Step 25: see
Screen now: (unchanged)
Screenshot: screen-9.png

### Step 26: note
> The consumption and price charts. I want to compare summer with winter. Do they show the whole year or only the last dozen tanks?
Screen now: (unchanged)

### Step 27: scroll "down"
Result: scrolled down
Screen now: (unchanged)

### Step 28: see
Screen now: (unchanged)
Screenshot: screen-10.png

### Step 29: tap "Yearly"
Result: tapped checkbox "Yearly"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
[checkbox] Weekly
[checkbox] Monthly
[checkbox] Yearly (selected)
Based on last year · 23 fill-ups
Past year spend: 1.504,71 EUR
Past year distance: 11.976 km
Fuel economy in this period: 6,9 L/100 km
Cost per km: 0,126 EUR/km
Cost per month (EUR)
Chart of Cost per month. 12 points. Latest value 188,63 EUR.
Fuel economy per tank (L/100 km)
Chart of Fuel economy per tank (L/100 km). 26 points. Latest value 6,9 L/100 km.
Price per L (EUR)
Chart of Price per L (EUR). 26 points. Latest value 1,779 EUR/L.
```

### Step 30: see
Screen now: (unchanged)
Screenshot: screen-11.png

### Step 31: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
27 fill-ups · 1.758,00 EUR
Dezember 2026
188,63 EUR spent
[tappable] Do., 31.12.2026 | 35,61 L  ·  63,35 EUR  ·  1,779 EUR/L | Odometer 55.148 km  ·  515 km driven | 6,9 L/100 km  ·  Aral  ·  Octane 95 | Winterreifen montiert (Conti TS 870), 2,4 bar
[button] Edit fill-up from Do., 31.12.2026 | Edit
[button] Delete fill-up from Do., 31.12.2026 | Delete
[tappable] Sa., 19.12.2026 | 36,73 L  ·  66,51 EUR  ·  1,811 EUR/L | Odometer 54.633 km | 6,9 L/100 km  ·  Aral
[button] Edit fill-up from Sa., 19.12.2026 | Edit
[button] Delete fill-up from Sa., 19.12.2026 | Delete
[tappable] Mi., 02.12.2026 | 32,9 L  ·  58,77 EUR  ·  1,786 EUR/L | Odometer 54.103 km | 6,6 L/100 km  ·  Total
[button] Edit fill-up from Mi., 02.12.2026 | Edit
[button] Delete fill-up from Mi., 02.12.2026 | Delete
November 2026
132,07 EUR spent
[tappable] Mo., 16.11.2026 | 32,89 L  ·  60,25 EUR  ·  1,832 EUR/L | Odometer 53.607 km | 6,6 L/100 km  ·  Total
[button] Edit fill-up from Mo., 16.11.2026 | Edit
[button] Delete fill-up from Mo., 16.11.2026 | Delete
[tappable] Di., 03.11.2026 | 39,17 L  ·  71,82 EUR  ·  1,834 EUR/L | Odometer 53.111 km | 6,8 L/100 km  ·  Shell
[button] Edit fill-up from Di., 03.11.2026 | Edit
[button] Delete fill-up from Di., 03.11.2026 | Delete
```

### Step 32: see
Screen now: (unchanged)
Screenshot: screen-12.png

### Step 33: note
> My paper log says the Shell fill on 02.11.2026 was 70,82 EUR, not 71,82. A typo I made back then. Let me fix it.
Screen now: (unchanged)

### Step 34: tap "Edit" (match 4)
Result: tapped button "Edit fill-up from Di., 03.11.2026 | Edit" (5 matches, used match 4)
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Di., 03.11.2026
[button] Date: Di., 03.11.2026
[field] Odometer | last logged: 52.537 km = "53111"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "574"
[field] Fuel amount = "39,17"
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | worked out from the amount and total = "1,834"
[field] Total paid | optional = "71,82"
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Shell"
[button] Cancel editing
[button] Save changes
```

### Step 35: see
Screen now: (unchanged)
Screenshot: screen-13.png

### Step 36: fill "Total paid" "70,82"
Result: typed "70,82" into field "Total paid"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Di., 03.11.2026
[button] Date: Di., 03.11.2026
[field] Odometer | last logged: 52.537 km = "53111"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "574"
[field] Fuel amount = "39,17"
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | worked out from the amount and total = "1,808"
[field] Total paid | optional = "70,82" (focused)
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Shell"
[button] Cancel editing
[button] Save changes
```

### Step 37: see
Screen now: (unchanged)
Screenshot: screen-14.png

### Step 38: note
> Which number does it adjust now, price or litres? The litres were correct (39,17). The price should become 1,808 EUR/L.
Screen now: (unchanged)

### Step 39: tap "Save"
Result: tapped button "Save changes"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
27 fill-ups · 1.757,00 EUR
Dezember 2026
188,63 EUR spent
[tappable] Do., 31.12.2026 | 35,61 L  ·  63,35 EUR  ·  1,779 EUR/L | Odometer 55.148 km  ·  515 km driven | 6,9 L/100 km  ·  Aral  ·  Octane 95 | Winterreifen montiert (Conti TS 870), 2,4 bar
[button] Edit fill-up from Do., 31.12.2026 | Edit
[button] Delete fill-up from Do., 31.12.2026 | Delete
[tappable] Sa., 19.12.2026 | 36,73 L  ·  66,51 EUR  ·  1,811 EUR/L | Odometer 54.633 km | 6,9 L/100 km  ·  Aral
[button] Edit fill-up from Sa., 19.12.2026 | Edit
[button] Delete fill-up from Sa., 19.12.2026 | Delete
[tappable] Mi., 02.12.2026 | 32,9 L  ·  58,77 EUR  ·  1,786 EUR/L | Odometer 54.103 km | 6,6 L/100 km  ·  Total
[button] Edit fill-up from Mi., 02.12.2026 | Edit
[button] Delete fill-up from Mi., 02.12.2026 | Delete
November 2026
131,07 EUR spent
[tappable] Mo., 16.11.2026 | 32,89 L  ·  60,25 EUR  ·  1,832 EUR/L | Odometer 53.607 km | 6,6 L/100 km  ·  Total
[button] Edit fill-up from Mo., 16.11.2026 | Edit
[button] Delete fill-up from Mo., 16.11.2026 | Delete
[tappable] Di., 03.11.2026 | 39,17 L  ·  70,82 EUR  ·  1,808 EUR/L | Odometer 53.111 km  ·  574 km driven | 6,8 L/100 km  ·  Shell
[button] Edit fill-up from Di., 03.11.2026 | Edit
[button] Delete fill-up from Di., 03.11.2026 | Delete
Changes saved.
[button] Dismiss
```

### Step 40: see
Screen now: (unchanged)
Screenshot: screen-15.png

### Step 41: tap "History"
Result: tapped tab "History"
Screen now: (unchanged)

### Step 42: see
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
27 fill-ups · 1.757,00 EUR
Dezember 2026
188,63 EUR spent
[tappable] Do., 31.12.2026 | 35,61 L  ·  63,35 EUR  ·  1,779 EUR/L | Odometer 55.148 km  ·  515 km driven | 6,9 L/100 km  ·  Aral  ·  Octane 95 | Winterreifen montiert (Conti TS 870), 2,4 bar
[button] Edit fill-up from Do., 31.12.2026 | Edit
[button] Delete fill-up from Do., 31.12.2026 | Delete
[tappable] Sa., 19.12.2026 | 36,73 L  ·  66,51 EUR  ·  1,811 EUR/L | Odometer 54.633 km | 6,9 L/100 km  ·  Aral
[button] Edit fill-up from Sa., 19.12.2026 | Edit
[button] Delete fill-up from Sa., 19.12.2026 | Delete
[tappable] Mi., 02.12.2026 | 32,9 L  ·  58,77 EUR  ·  1,786 EUR/L | Odometer 54.103 km | 6,6 L/100 km  ·  Total
[button] Edit fill-up from Mi., 02.12.2026 | Edit
[button] Delete fill-up from Mi., 02.12.2026 | Delete
November 2026
131,07 EUR spent
[tappable] Mo., 16.11.2026 | 32,89 L  ·  60,25 EUR  ·  1,832 EUR/L | Odometer 53.607 km | 6,6 L/100 km  ·  Total
[button] Edit fill-up from Mo., 16.11.2026 | Edit
[button] Delete fill-up from Mo., 16.11.2026 | Delete
[tappable] Di., 03.11.2026 | 39,17 L  ·  70,82 EUR  ·  1,808 EUR/L | Odometer 53.111 km  ·  574 km driven | 6,8 L/100 km  ·  Shell
[button] Edit fill-up from Di., 03.11.2026 | Edit
[button] Delete fill-up from Di., 03.11.2026 | Delete
```
Screenshot: screen-16.png

### Step 43: note
> Check: 02.11. row should read 39,17 L, 70,82 EUR, 1,808 EUR/L. November total 131,07 EUR. Today's row should show 6,9 L/100 km and my note.
Screen now: (unchanged)

### Step 44: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Sa., 18.04.2026 | 32,49 L  ·  60,63 EUR  ·  1,866 EUR/L | Odometer 46.766 km | 7,1 L/100 km  ·  Shell
[button] Edit fill-up from Sa., 18.04.2026 | Edit
[button] Delete fill-up from Sa., 18.04.2026 | Delete
März 2026
186,36 EUR spent
[tappable] Di., 31.03.2026 | 31,38 L  ·  59,59 EUR  ·  1,899 EUR/L | Odometer 46.306 km | 7,4 L/100 km  ·  Aral
[button] Edit fill-up from Di., 31.03.2026 | Edit
[button] Delete fill-up from Di., 31.03.2026 | Delete
[tappable] Mi., 18.03.2026 | 40,35 L  ·  77,11 EUR  ·  1,911 EUR/L | Odometer 45.882 km | 6,7 L/100 km  ·  Total
[button] Edit fill-up from Mi., 18.03.2026 | Edit
[button] Delete fill-up from Mi., 18.03.2026 | Delete
[tappable] Di., 03.03.2026 | 28,24 L  ·  49,66 EUR  ·  1,758 EUR/L | Odometer 45.279 km | 6,5 L/100 km  ·  Shell
[button] Edit fill-up from Di., 03.03.2026 | Edit
[button] Delete fill-up from Di., 03.03.2026 | Delete
Februar 2026
71,10 EUR spent
[tappable] Sa., 14.02.2026 | 37,87 L  ·  71,10 EUR  ·  1,877 EUR/L | Odometer 44.843 km | 6,8 L/100 km  ·  Shell
[button] Edit fill-up from Sa., 14.02.2026 | Edit
[button] Delete fill-up from Sa., 14.02.2026 | Delete
Januar 2026
142,93 EUR spent
[tappable] Do., 29.01.2026 | 37,36 L  ·  67,03 EUR  ·  1,794 EUR/L | Odometer 44.289 km | 7,3 L/100 km  ·  Aral
[button] Edit fill-up from Do., 29.01.2026 | Edit
[button] Delete fill-up from Do., 29.01.2026 | Delete
```

### Step 45: see
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Di., 31.03.2026 | 31,38 L  ·  59,59 EUR  ·  1,899 EUR/L | Odometer 46.306 km | 7,4 L/100 km  ·  Aral
[button] Edit fill-up from Di., 31.03.2026 | Edit
[button] Delete fill-up from Di., 31.03.2026 | Delete
[tappable] Mi., 18.03.2026 | 40,35 L  ·  77,11 EUR  ·  1,911 EUR/L | Odometer 45.882 km | 6,7 L/100 km  ·  Total
[button] Edit fill-up from Mi., 18.03.2026 | Edit
[button] Delete fill-up from Mi., 18.03.2026 | Delete
[tappable] Di., 03.03.2026 | 28,24 L  ·  49,66 EUR  ·  1,758 EUR/L | Odometer 45.279 km | 6,5 L/100 km  ·  Shell
[button] Edit fill-up from Di., 03.03.2026 | Edit
[button] Delete fill-up from Di., 03.03.2026 | Delete
Februar 2026
71,10 EUR spent
[tappable] Sa., 14.02.2026 | 37,87 L  ·  71,10 EUR  ·  1,877 EUR/L | Odometer 44.843 km | 6,8 L/100 km  ·  Shell
[button] Edit fill-up from Sa., 14.02.2026 | Edit
[button] Delete fill-up from Sa., 14.02.2026 | Delete
Januar 2026
142,93 EUR spent
[tappable] Do., 29.01.2026 | 37,36 L  ·  67,03 EUR  ·  1,794 EUR/L | Odometer 44.289 km | 7,3 L/100 km  ·  Aral
[button] Edit fill-up from Do., 29.01.2026 | Edit
[button] Delete fill-up from Do., 29.01.2026 | Delete
[tappable] So., 11.01.2026 | 44,19 L  ·  75,90 EUR  ·  1,718 EUR/L | Odometer 43.779 km | 7,3 L/100 km  ·  Aral
```
Screenshot: screen-17.png

### Step 46: tap "Settings"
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
[button] Home currency: EUR | EUR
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

### Step 47: tap "Export spreadsheet"
Result: tapped button "Export spreadsheet (CSV)"
System: the system save dialog is open, suggested file name "gas-tracker-2026-12-31.csv" (use pick with a file name, or cancelpicker)
Screen now: (unchanged)

### Step 48: pick file=verbrauch-2026.csv
Result: saved the file as "verbrauch-2026.csv" (2045 characters). Start of file: date,odometer,distance,distance_unit,volume,volume_unit,cost,currency,price_per_unit,full_tank,missed_previous,octane,station,note,trip_distance,l_per_100km\n2025-11-10,41612,,km,29.75,L,55.86,EUR,1.878,yes,no,,Shell,,,\n2025-11-23,42111,,km,33.62,L,62.31,EUR,1.853,yes,no,,Aral,,499,6.74\n2025-12-06,42
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Settings
Units and currency
Home currency
[button] Home currency: EUR | EUR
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
Spreadsheet saved with 27 fill-ups.
[button] Dismiss
```

### Step 49: see
Screen now: (unchanged)
Screenshot: screen-18.png

### Step 50: note
> I'll open this in LibreOffice. Want to see the note, octane, the corrected total, and whether decimals use a point (fine for import) consistently.
Screen now: (unchanged)

