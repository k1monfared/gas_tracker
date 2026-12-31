# Simulated session: p01-maya

Persona: Maya, 34, Toronto nurse, weekly Costco fill-up on the commute home, km/L/CAD, wants to know her monthly spend.

Setup: seed=commuter-km-cad.json, home currency CAD, distance unit KM, volume unit LITER, input currency CAD, phone language en-CA, economy unit L_PER_100_KM
Screen: phone, 393 x 851 dp, font scale 1.0, light mode. Today is 2026-12-31.

### Step 0: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 1: note
> Just got home from a 12-hour shift, filled up at Costco on the way. Receipt in hand: 48.370 L, $70.18. Odometer said 109,257 when I parked. Let me log it quickly before I forget.
Screen now: (unchanged)

### Step 2: see
Screen now: (unchanged)
Screenshot: screen-1.png

### Step 3: note
> It shows the last odometer I logged, good. Date is today, which is right.
Screen now: (unchanged)

### Step 4: fill "Odometer" "109257"
Result: typed "109257" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109257" (focused)
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "562"
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 5: note
> It worked out the distance since last time by itself. 562 km sounds about right, I've been on nights and drove less.
Screen now: (unchanged)

### Step 6: fill "Fuel amount" "48.37"
Result: typed "48.37" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109257"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "562"
[field] Fuel amount = "48.37" (focused)
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 7: fill "Total paid" "70.18"
Result: typed "70.18" into field "Total paid"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109257"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "562"
[field] Fuel amount = "48.37"
[button] Fuel amount unit: L | L
[field] Price per L | CAD/L | worked out from the amount and total = "1.451"
[field] Total paid | optional = "70.18" (focused)
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 8: see
Screen now: (unchanged)
Screenshot: screen-2.png

### Step 9: note
> Price per litre should come out at about $1.451, that's what the Costco sign said.
Screen now: (unchanged)

### Step 10: tap "Costco"
Result: tapped button "Costco"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 108,695 km = "109257"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "562"
[field] Fuel amount = "48.37"
[button] Fuel amount unit: L | L
[field] Price per L | CAD/L | worked out from the amount and total = "1.451"
[field] Total paid | optional = "70.18" (focused)
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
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
[field] Odometer | last logged: 108,695 km = "109257"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "562"
[field] Fuel amount = "48.37"
[button] Fuel amount unit: L | L
[field] Price per L | CAD/L | worked out from the amount and total = "1.451"
[field] Total paid | optional = "70.18" (focused)
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = ""
[button] Save fill-up
```

### Step 12: fill "Octane" "87"
Result: typed "87" into field "Octane"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "562"
[field] Fuel amount = "48.37"
[button] Fuel amount unit: L | L
[field] Price per L | CAD/L | worked out from the amount and total = "1.451"
[field] Total paid | optional = "70.18"
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = "87" (focused)
[button] Save fill-up
```

### Step 13: see
Screen now: (unchanged)
Screenshot: screen-3.png

### Step 14: tap "Save fill-up"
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
[field] Total paid | optional = ""
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Costco
[button] Petro-Canada
[button] Esso
[button] Shell
[button] More details
[button] Save fill-up
Fill-up saved. This tank: 8.6 L/100 km.
[button] Dismiss
```

### Step 15: see
Screen now: (unchanged)
Screenshot: screen-4.png

### Step 16: note
> Did it save? I want to see what this tank came to. 48.37 L over 562 km should be around 8.6 L/100 km.
Screen now: (unchanged)

### Step 17: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: CAD | CAD
Fuel economy, all time: 8.9 L/100 km
Last full tank: 8.6 L/100 km, Thu, Dec 31, 2026
Spent this month: 147.33 CAD
Average price: 1.614 CAD/L
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 3 months · 10 fill-ups
Monthly spend: 215.33 CAD, estimated
Monthly distance: 1,562 km, estimated
Fuel economy in this period: 8.8 L/100 km
Cost per km: 0.137 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 147.33 CAD.
```

### Step 18: see
Screen now: (unchanged)
Screenshot: screen-5.png

### Step 19: note
> What I really want: how much am I spending on gas a month? Looking for this month and a normal month.
Screen now: (unchanged)

### Step 20: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: 8.8 L/100 km
Cost per km: 0.137 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 147.33 CAD.
Fuel economy per tank (L/100 km)
Chart of Fuel economy per tank (L/100 km). 26 points. Latest value 8.6 L/100 km.
Price per L (CAD)
Chart of Price per L (CAD). 26 points. Latest value 1.451 CAD/L.
```

### Step 21: see
Screen now: (unchanged)
Screenshot: screen-6.png

### Step 22: tap "Yearly"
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
Based on last year · 41 fill-ups
Past year spend: 3,056.05 CAD
Past year distance: 20,648 km
Fuel economy in this period: 8.9 L/100 km
Cost per km: 0.144 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 147.33 CAD.
Fuel economy per tank (L/100 km)
Chart of Fuel economy per tank (L/100 km). 26 points. Latest value 8.6 L/100 km.
Price per L (CAD)
Chart of Price per L (CAD). 26 points. Latest value 1.451 CAD/L.
```

### Step 23: see
Screen now: (unchanged)
Screenshot: screen-7.png

### Step 24: note
> And over the whole year? I want to tell my partner what the car costs us in gas per year.
Screen now: (unchanged)

### Step 25: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: 8.9 L/100 km
Cost per km: 0.144 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 147.33 CAD.
Fuel economy per tank (L/100 km)
Chart of Fuel economy per tank (L/100 km). 26 points. Latest value 8.6 L/100 km.
Price per L (CAD)
Chart of Price per L (CAD). 26 points. Latest value 1.451 CAD/L.
```

### Step 26: see
Screen now: (unchanged)
Screenshot: screen-8.png

### Step 27: tap "Monthly"
Result: tapped checkbox "Monthly"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 3 months · 10 fill-ups
Monthly spend: 215.33 CAD, estimated
Monthly distance: 1,562 km, estimated
Fuel economy in this period: 8.8 L/100 km
Cost per km: 0.137 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 147.33 CAD.
Fuel economy per tank (L/100 km)
Chart of Fuel economy per tank (L/100 km). 26 points. Latest value 8.6 L/100 km.
Price per L (CAD)
Chart of Price per L (CAD). 26 points. Latest value 1.451 CAD/L.
```

### Step 28: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: 8.8 L/100 km
Cost per km: 0.137 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 147.33 CAD.
Fuel economy per tank (L/100 km)
Chart of Fuel economy per tank (L/100 km). 26 points. Latest value 8.6 L/100 km.
Price per L (CAD)
Chart of Price per L (CAD). 26 points. Latest value 1.451 CAD/L.
```

### Step 29: see
Screen now: (unchanged)
Screenshot: screen-9.png

### Step 30: note
> Checking the cost-per-month chart. Are the months sensible?
Screen now: (unchanged)

### Step 31: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
41 fill-ups · 3,056.05 CAD
December 2026
147.33 CAD spent
[tappable] Thu, Dec 31, 2026 | 48.37 L  ·  70.18 CAD  ·  1.451 CAD/L | Odometer 109,257 km  ·  562 km driven | 8.6 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Thu, Dec 31, 2026 | Edit
[button] Delete fill-up from Thu, Dec 31, 2026 | Delete
[tappable] Fri, Dec 11, 2026 | 50.53 L  ·  77.15 CAD  ·  1.527 CAD/L | Odometer 108,695 km | 8.8 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Fri, Dec 11, 2026 | Edit
[button] Delete fill-up from Fri, Dec 11, 2026 | Delete
November 2026
244.18 CAD spent
[tappable] Mon, Nov 30, 2026 | 41.21 L  ·  64.45 CAD  ·  1.564 CAD/L | Odometer 108,122 km | 9.1 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Mon, Nov 30, 2026 | Edit
[button] Delete fill-up from Mon, Nov 30, 2026 | Delete
[tappable] Sat, Nov 21, 2026 | 36.34 L  ·  56.87 CAD  ·  1.565 CAD/L | Odometer 107,668 km | 8.6 L/100 km  ·  Esso  ·  Octane 87
[button] Edit fill-up from Sat, Nov 21, 2026 | Edit
[button] Delete fill-up from Sat, Nov 21, 2026 | Delete
[tappable] Sun, Nov 15, 2026 | 37.29 L  ·  58.53 CAD  ·  1.57 CAD/L | Odometer 107,244 km | 9.2 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Sun, Nov 15, 2026 | Edit
[button] Delete fill-up from Sun, Nov 15, 2026 | Delete
```

### Step 32: see
Screen now: (unchanged)
Screenshot: screen-10.png

### Step 33: note
> Scanning my history. I want date, litres, what I paid, price per litre, and the L/100 km for each tank, all on one line.
Screen now: (unchanged)

### Step 34: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Thu, Jul 30, 2026 | 47.84 L  ·  73.25 CAD  ·  1.531 CAD/L | Odometer 100,763 km | 8.8 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Thu, Jul 30, 2026 | Edit
[button] Delete fill-up from Thu, Jul 30, 2026 | Delete
[tappable] Mon, Jul 20, 2026 | 40.94 L  ·  63.60 CAD  ·  1.553 CAD/L | Odometer 100,217 km | 9.3 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Mon, Jul 20, 2026 | Edit
[button] Delete fill-up from Mon, Jul 20, 2026 | Delete
[tappable] Sun, Jul 12, 2026 | 50.74 L  ·  84.46 CAD  ·  1.665 CAD/L | Odometer 99,776 km | 8.3 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Sun, Jul 12, 2026 | Edit
[button] Delete fill-up from Sun, Jul 12, 2026 | Delete
[tappable] Mon, Jul 6, 2026 | 39.72 L  ·  65.68 CAD  ·  1.654 CAD/L | Odometer 99,167 km | 8.5 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Mon, Jul 6, 2026 | Edit
[button] Delete fill-up from Mon, Jul 6, 2026 | Delete
June 2026
310.18 CAD spent
[tappable] Tue, Jun 30, 2026 | 54.51 L  ·  83.65 CAD  ·  1.535 CAD/L | Odometer 98,700 km | 9.4 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Tue, Jun 30, 2026 | Edit
[button] Delete fill-up from Tue, Jun 30, 2026 | Delete
[tappable] Tue, Jun 23, 2026 | 49.73 L  ·  80.78 CAD  ·  1.624 CAD/L | Odometer 98,122 km | 8.4 L/100 km  ·  Shell  ·  Octane 87
[button] Edit fill-up from Tue, Jun 23, 2026 | Edit
[button] Delete fill-up from Tue, Jun 23, 2026 | Delete
[tappable] Fri, Jun 12, 2026 | 36.45 L  ·  55.85 CAD  ·  1.532 CAD/L | Odometer 97,532 km | 9.0 L/100 km  ·  Petro-Canada  ·  Octane 87
```

### Step 35: see
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Mon, Jul 20, 2026 | 40.94 L  ·  63.60 CAD  ·  1.553 CAD/L | Odometer 100,217 km | 9.3 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Mon, Jul 20, 2026 | Edit
[button] Delete fill-up from Mon, Jul 20, 2026 | Delete
[tappable] Sun, Jul 12, 2026 | 50.74 L  ·  84.46 CAD  ·  1.665 CAD/L | Odometer 99,776 km | 8.3 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Sun, Jul 12, 2026 | Edit
[button] Delete fill-up from Sun, Jul 12, 2026 | Delete
[tappable] Mon, Jul 6, 2026 | 39.72 L  ·  65.68 CAD  ·  1.654 CAD/L | Odometer 99,167 km | 8.5 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Mon, Jul 6, 2026 | Edit
[button] Delete fill-up from Mon, Jul 6, 2026 | Delete
June 2026
310.18 CAD spent
[tappable] Tue, Jun 30, 2026 | 54.51 L  ·  83.65 CAD  ·  1.535 CAD/L | Odometer 98,700 km | 9.4 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Tue, Jun 30, 2026 | Edit
[button] Delete fill-up from Tue, Jun 30, 2026 | Delete
[tappable] Tue, Jun 23, 2026 | 49.73 L  ·  80.78 CAD  ·  1.624 CAD/L | Odometer 98,122 km | 8.4 L/100 km  ·  Shell  ·  Octane 87
[button] Edit fill-up from Tue, Jun 23, 2026 | Edit
[button] Delete fill-up from Tue, Jun 23, 2026 | Delete
[tappable] Fri, Jun 12, 2026 | 36.45 L  ·  55.85 CAD  ·  1.532 CAD/L | Odometer 97,532 km | 9.0 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Fri, Jun 12, 2026 | Edit
[button] Delete fill-up from Fri, Jun 12, 2026 | Delete
```
Screenshot: screen-11.png

### Step 36: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Mon, Feb 9, 2026 | 53.82 L  ·  91.39 CAD  ·  1.698 CAD/L | Odometer 90,853 km | 8.9 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Mon, Feb 9, 2026 | Edit
[button] Delete fill-up from Mon, Feb 9, 2026 | Delete
January 2026
337.43 CAD spent
[tappable] Fri, Jan 30, 2026 | 49.4 L  ·  83.49 CAD  ·  1.69 CAD/L | Odometer 90,249 km | 9.3 L/100 km  ·  Shell  ·  Octane 87
[button] Edit fill-up from Fri, Jan 30, 2026 | Edit
[button] Delete fill-up from Fri, Jan 30, 2026 | Delete
[tappable] Wed, Jan 21, 2026 | 47.44 L  ·  77.60 CAD  ·  1.636 CAD/L | Odometer 89,715 km | 9.0 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Wed, Jan 21, 2026 | Edit
[button] Delete fill-up from Wed, Jan 21, 2026 | Delete
[tappable] Tue, Jan 13, 2026 | 53.31 L  ·  88.12 CAD  ·  1.653 CAD/L | Odometer 89,190 km | 9.2 L/100 km  ·  Shell  ·  Octane 87
[button] Edit fill-up from Tue, Jan 13, 2026 | Edit
[button] Delete fill-up from Tue, Jan 13, 2026 | Delete
[tappable] Mon, Jan 5, 2026 | 57.52 L  ·  88.22 CAD  ·  1.534 CAD/L | Odometer 88,609 km | Costco  ·  Octane 87
[button] Edit fill-up from Mon, Jan 5, 2026 | Edit
[button] Delete fill-up from Mon, Jan 5, 2026 | Delete
```

### Step 37: see
Screen now: (unchanged)
Screenshot: screen-12.png

### Step 38: note
> Does the month heading show what I spent that month? That's the number I care about.
Screen now: (unchanged)

### Step 39: scroll "up"
Result: scrolled up
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Thu, Jul 30, 2026 | 47.84 L  ·  73.25 CAD  ·  1.531 CAD/L | Odometer 100,763 km | 8.8 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Thu, Jul 30, 2026 | Edit
[button] Delete fill-up from Thu, Jul 30, 2026 | Delete
[tappable] Mon, Jul 20, 2026 | 40.94 L  ·  63.60 CAD  ·  1.553 CAD/L | Odometer 100,217 km | 9.3 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Mon, Jul 20, 2026 | Edit
[button] Delete fill-up from Mon, Jul 20, 2026 | Delete
[tappable] Sun, Jul 12, 2026 | 50.74 L  ·  84.46 CAD  ·  1.665 CAD/L | Odometer 99,776 km | 8.3 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Sun, Jul 12, 2026 | Edit
[button] Delete fill-up from Sun, Jul 12, 2026 | Delete
[tappable] Mon, Jul 6, 2026 | 39.72 L  ·  65.68 CAD  ·  1.654 CAD/L | Odometer 99,167 km | 8.5 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Mon, Jul 6, 2026 | Edit
[button] Delete fill-up from Mon, Jul 6, 2026 | Delete
June 2026
310.18 CAD spent
[tappable] Tue, Jun 30, 2026 | 54.51 L  ·  83.65 CAD  ·  1.535 CAD/L | Odometer 98,700 km | 9.4 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Tue, Jun 30, 2026 | Edit
[button] Delete fill-up from Tue, Jun 30, 2026 | Delete
[tappable] Tue, Jun 23, 2026 | 49.73 L  ·  80.78 CAD  ·  1.624 CAD/L | Odometer 98,122 km | 8.4 L/100 km  ·  Shell  ·  Octane 87
[button] Edit fill-up from Tue, Jun 23, 2026 | Edit
[button] Delete fill-up from Tue, Jun 23, 2026 | Delete
[tappable] Fri, Jun 12, 2026 | 36.45 L  ·  55.85 CAD  ·  1.532 CAD/L | Odometer 97,532 km | 9.0 L/100 km  ·  Petro-Canada  ·  Octane 87
```

### Step 40: scroll "up"
Result: scrolled up
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
41 fill-ups · 3,056.05 CAD
December 2026
147.33 CAD spent
[tappable] Thu, Dec 31, 2026 | 48.37 L  ·  70.18 CAD  ·  1.451 CAD/L | Odometer 109,257 km  ·  562 km driven | 8.6 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Thu, Dec 31, 2026 | Edit
[button] Delete fill-up from Thu, Dec 31, 2026 | Delete
[tappable] Fri, Dec 11, 2026 | 50.53 L  ·  77.15 CAD  ·  1.527 CAD/L | Odometer 108,695 km | 8.8 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Fri, Dec 11, 2026 | Edit
[button] Delete fill-up from Fri, Dec 11, 2026 | Delete
November 2026
244.18 CAD spent
[tappable] Mon, Nov 30, 2026 | 41.21 L  ·  64.45 CAD  ·  1.564 CAD/L | Odometer 108,122 km | 9.1 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Mon, Nov 30, 2026 | Edit
[button] Delete fill-up from Mon, Nov 30, 2026 | Delete
[tappable] Sat, Nov 21, 2026 | 36.34 L  ·  56.87 CAD  ·  1.565 CAD/L | Odometer 107,668 km | 8.6 L/100 km  ·  Esso  ·  Octane 87
[button] Edit fill-up from Sat, Nov 21, 2026 | Edit
[button] Delete fill-up from Sat, Nov 21, 2026 | Delete
[tappable] Sun, Nov 15, 2026 | 37.29 L  ·  58.53 CAD  ·  1.57 CAD/L | Odometer 107,244 km | 9.2 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Sun, Nov 15, 2026 | Edit
[button] Delete fill-up from Sun, Nov 15, 2026 | Delete
```

### Step 41: see
Screen now: (unchanged)
Screenshot: screen-13.png

### Step 42: note
> Let me check today's entry has Costco and 87 on it. I'll tap the top one.
Screen now: (unchanged)

### Step 43: tap "Edit"
Result: tapped button "Edit fill-up from Thu, Dec 31, 2026 | Edit" (5 matches, used match 0)
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Thu, Dec 31, 2026
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109257"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "562"
[field] Fuel amount = "48.37"
[button] Fuel amount unit: L | L
[field] Price per L | CAD/L | worked out from the amount and total = "1.451"
[field] Total paid | optional = "70.18"
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] Cancel editing
[button] Save changes
```

### Step 44: see
Screen now: (unchanged)
Screenshot: screen-14.png

### Step 45: note
> Everything looks as I typed it. I don't want to change anything, just leave.
Screen now: (unchanged)

### Step 46: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
41 fill-ups · 3,056.05 CAD
December 2026
147.33 CAD spent
[tappable] Thu, Dec 31, 2026 | 48.37 L  ·  70.18 CAD  ·  1.451 CAD/L | Odometer 109,257 km  ·  562 km driven | 8.6 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Thu, Dec 31, 2026 | Edit
[button] Delete fill-up from Thu, Dec 31, 2026 | Delete
[tappable] Fri, Dec 11, 2026 | 50.53 L  ·  77.15 CAD  ·  1.527 CAD/L | Odometer 108,695 km | 8.8 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Fri, Dec 11, 2026 | Edit
[button] Delete fill-up from Fri, Dec 11, 2026 | Delete
November 2026
244.18 CAD spent
[tappable] Mon, Nov 30, 2026 | 41.21 L  ·  64.45 CAD  ·  1.564 CAD/L | Odometer 108,122 km | 9.1 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Mon, Nov 30, 2026 | Edit
[button] Delete fill-up from Mon, Nov 30, 2026 | Delete
[tappable] Sat, Nov 21, 2026 | 36.34 L  ·  56.87 CAD  ·  1.565 CAD/L | Odometer 107,668 km | 8.6 L/100 km  ·  Esso  ·  Octane 87
[button] Edit fill-up from Sat, Nov 21, 2026 | Edit
[button] Delete fill-up from Sat, Nov 21, 2026 | Delete
[tappable] Sun, Nov 15, 2026 | 37.29 L  ·  58.53 CAD  ·  1.57 CAD/L | Odometer 107,244 km | 9.2 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Sun, Nov 15, 2026 | Edit
[button] Delete fill-up from Sun, Nov 15, 2026 | Delete
```

### Step 47: see
Screen now: (unchanged)
Screenshot: screen-15.png

### Step 48: note
> OK, done. Back to bed.
Screen now: (unchanged)

