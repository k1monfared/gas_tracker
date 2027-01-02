# Simulated session: p03-priya

Persona: Priya, 27, Manchester student on a tight budget, puts in a fixed 20 pounds, uses the trip meter, thinks in miles and UK mpg.

Setup: seed=manual-distance-gbp.json, home currency GBP, distance unit MILE, volume unit LITER, input currency GBP, phone language en-GB, economy unit MPG_UK
Screen: phone, 393 x 851 dp, font scale 1.0, light mode. Today is 2026-12-31.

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
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: GBP | GBP
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 1: note
> Put £20 in at Sainsbury's like usual. I don't fill the tank, can't afford it. Trip meter says 187 miles since I last filled. Pump said 142.9 a litre.
Screen now: (unchanged)

### Step 2: see
Screen now: (unchanged)
Screenshot: screen-1.png

### Step 3: note
> I never use the odometer box, I reset the trip meter every time. There's 'Distance since last fill-up', I'll use that.
Screen now: (unchanged)

### Step 4: fill "Distance since last fill-up" "187"
Result: typed "187" into field "Distance since last fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "187" (focused)
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: GBP | GBP
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 5: note
> I didn't look at the litres, just the price and the £20. It says fill in any two.
Screen now: (unchanged)

### Step 6: fill "Price per" "142.9"
Result: typed "142.9" into field "Price per L"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "187"
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | GBP/L | That looks like cents. Did you mean 1.429? = "142.9" (error: Invalid input, focused)
[field] Total paid | optional = ""
[button] Currency: GBP | GBP
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 7: fill "Total paid" "20"
Result: typed "20" into field "Total paid"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "187"
[field] Fuel amount | worked out from the price and total = "0.14"
[button] Fuel amount unit: L | L
[field] Price per L | GBP/L | That looks like cents. Did you mean 1.429? = "142.9" (error: Invalid input)
[field] Total paid | optional = "20" (focused)
[button] Currency: GBP | GBP
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 8: see
Screen now: (unchanged)
Screenshot: screen-2.png

### Step 9: note
> Hang on, how many litres did it work out? That looks wrong. Oh, the pump says pence, the box wants pounds.
Screen now: (unchanged)

### Step 10: fill "Price per" "1.429"
Result: typed "1.429" into field "Price per L"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, 31 Dec 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "187"
[field] Fuel amount | worked out from the price and total = "14"
[button] Fuel amount unit: L | L
[field] Price per L | GBP/L | optional, fill in any two of amount, price and total = "1.429" (focused)
[field] Total paid | optional = "20"
[button] Currency: GBP | GBP
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 11: see
Screen now: (unchanged)
Screenshot: screen-3.png

### Step 12: note
> That should be about 14 litres. 20 divided by 1.429 is 13.99.
Screen now: (unchanged)

### Step 13: note
> And I didn't fill the tank, so I'll switch that off.
Screen now: (unchanged)

### Step 14: tap "Filled the tank"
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
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "187"
[field] Fuel amount | worked out from the price and total = "14"
[button] Fuel amount unit: L | L
[field] Price per L | GBP/L | optional, fill in any two of amount, price and total = "1.429" (focused)
[field] Total paid | optional = "20"
[button] Currency: GBP | GBP
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (off)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 15: see
Screen now: (unchanged)
Screenshot: screen-4.png

### Step 16: tap "Sainsbury"
Result: tapped button "Sainsbury's"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "187"
[field] Fuel amount | worked out from the price and total = "14"
[button] Fuel amount unit: L | L
[field] Price per L | GBP/L | optional, fill in any two of amount, price and total = "1.429" (focused)
[field] Total paid | optional = "20"
[button] Currency: GBP | GBP
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (off)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Sainsbury's"
[button] More details
[button] Save fill-up
```

### Step 17: see
Screen now: (unchanged)
Screenshot: screen-5.png

### Step 18: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | GBP/L | optional, fill in any two of amount, price and total = "" (focused)
[field] Total paid | optional = ""
[button] Currency: GBP | GBP
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Tesco
[button] Sainsbury's
[button] BP
[button] Save fill-up
Partial fill saved. Fuel economy is worked out at your next full tank.
[button] Dismiss
```

### Step 19: see
Screen now: (unchanged)
Screenshot: screen-6.png

### Step 20: note
> What did it say? I want to be sure the £20 still counts toward what I spend even though it's not a full tank.
Screen now: (unchanged)

### Step 21: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: GBP | GBP
Fuel economy, all time: 46.1 mpg (UK)
Last full tank: 42.3 mpg (UK), Sun, 20 Dec 2026
Spent this month: 103.46 GBP
Average price: 1.459 GBP/L
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 3 months · 7 fill-ups
Monthly spend: 94.33 GBP, estimated
Monthly distance: 649 mi, estimated
Fuel economy in this period: 45.2 mpg (UK)
Cost per mi: 0.147 GBP/mi
Cost per month (GBP)
Chart of Cost per month. 9 points. Latest value 103.46 GBP.
```

### Step 22: see
Screen now: (unchanged)
Screenshot: screen-7.png

### Step 23: note
> I want to see miles per gallon, the UK kind, and pounds. Not km.
Screen now: (unchanged)

### Step 24: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: 45.2 mpg (UK)
Cost per mi: 0.147 GBP/mi
Cost per month (GBP)
Chart of Cost per month. 9 points. Latest value 103.46 GBP.
Fuel economy per tank (mpg (UK))
Chart of Fuel economy per tank (mpg (UK)). 18 points. Latest value 42.3 mpg (UK).
Price per L (GBP)
Chart of Price per L (GBP). 19 points. Latest value 1.429 GBP/L.
```

### Step 25: see
Screen now: (unchanged)
Screenshot: screen-8.png

### Step 26: note
> Cost per mile in pounds would be really useful for my budget.
Screen now: (unchanged)

### Step 27: tap "Weekly"
Result: tapped checkbox "Weekly"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
[checkbox] Weekly (selected)
[checkbox] Monthly
[checkbox] Yearly
Based on last 25 days · 3 fill-ups
Weekly spend: 19.60 GBP, estimated
Weekly distance: 146 mi, estimated
Fuel economy in this period: 44.7 mpg (UK)
Cost per mi: 0.147 GBP/mi
Cost per month (GBP)
Chart of Cost per month. 9 points. Latest value 103.46 GBP.
Fuel economy per tank (mpg (UK))
Chart of Fuel economy per tank (mpg (UK)). 18 points. Latest value 42.3 mpg (UK).
Price per L (GBP)
Chart of Price per L (GBP). 19 points. Latest value 1.429 GBP/L.
```

### Step 28: see
Screen now: (unchanged)
Screenshot: screen-9.png

### Step 29: note
> I budget weekly. How much does petrol cost me a week?
Screen now: (unchanged)

### Step 30: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: 44.7 mpg (UK)
Cost per mi: 0.147 GBP/mi
Cost per month (GBP)
Chart of Cost per month. 9 points. Latest value 103.46 GBP.
Fuel economy per tank (mpg (UK))
Chart of Fuel economy per tank (mpg (UK)). 18 points. Latest value 42.3 mpg (UK).
Price per L (GBP)
Chart of Price per L (GBP). 19 points. Latest value 1.429 GBP/L.
```

### Step 31: see
Screen now: (unchanged)
Screenshot: screen-10.png

### Step 32: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
19 fill-ups · 815.90 GBP
December 2026
103.46 GBP spent
[tappable] Thu, 31 Dec 2026 | 14 L  ·  20.00 GBP  ·  1.429 GBP/L | 187 mi driven | Partial fill  ·  Sainsbury's
[button] Edit fill-up from Thu, 31 Dec 2026 | Edit
[button] Delete fill-up from Thu, 31 Dec 2026 | Delete
[tappable] Sun, 20 Dec 2026 | 33.56 L  ·  47.20 GBP  ·  1.406 GBP/L | 312.5 mi driven | 42.3 mpg (UK)  ·  Sainsbury's
[button] Edit fill-up from Sun, 20 Dec 2026 | Edit
[button] Delete fill-up from Sun, 20 Dec 2026 | Delete
[tappable] Mon, 7 Dec 2026 | 24.09 L  ·  36.26 GBP  ·  1.505 GBP/L | 253.9 mi driven | 47.9 mpg (UK)  ·  Sainsbury's
[button] Edit fill-up from Mon, 7 Dec 2026 | Edit
[button] Delete fill-up from Mon, 7 Dec 2026 | Delete
November 2026
96.00 GBP spent
[tappable] Wed, 25 Nov 2026 | 35.75 L  ·  53.13 GBP  ·  1.486 GBP/L | 361.6 mi driven | 46.0 mpg (UK)  ·  BP
[button] Edit fill-up from Wed, 25 Nov 2026 | Edit
[button] Delete fill-up from Wed, 25 Nov 2026 | Delete
[tappable] Tue, 10 Nov 2026 | 29.86 L  ·  42.87 GBP  ·  1.436 GBP/L | 296.4 mi driven | 45.1 mpg (UK)  ·  Sainsbury's
[button] Edit fill-up from Tue, 10 Nov 2026 | Edit
[button] Delete fill-up from Tue, 10 Nov 2026 | Delete
```

### Step 33: see
Screen now: (unchanged)
Screenshot: screen-11.png

### Step 34: note
> Is today's one marked as a partial fill? And are the distances in miles? My last one was 312 miles on the trip meter.
Screen now: (unchanged)

### Step 35: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Mon, 22 Jun 2026 | 29.95 L  ·  44.82 GBP  ·  1.496 GBP/L | 277.8 mi driven | 42.2 mpg (UK)  ·  Tesco
[button] Edit fill-up from Mon, 22 Jun 2026 | Edit
[button] Delete fill-up from Mon, 22 Jun 2026 | Delete
[tappable] Mon, 8 Jun 2026 | 32.1 L  ·  43.83 GBP  ·  1.365 GBP/L | 317.2 mi driven | 44.9 mpg (UK)  ·  Tesco
[button] Edit fill-up from Mon, 8 Jun 2026 | Edit
[button] Delete fill-up from Mon, 8 Jun 2026 | Delete
May 2026
81.36 GBP spent
[tappable] Mon, 25 May 2026 | 22.72 L  ·  32.43 GBP  ·  1.427 GBP/L | 243.9 mi driven | 48.8 mpg (UK)  ·  Tesco
[button] Edit fill-up from Mon, 25 May 2026 | Edit
[button] Delete fill-up from Mon, 25 May 2026 | Delete
[tappable] Sat, 9 May 2026 | 33.89 L  ·  48.93 GBP  ·  1.444 GBP/L | 373.7 mi driven | 50.1 mpg (UK)  ·  Tesco
[button] Edit fill-up from Sat, 9 May 2026 | Edit
[button] Delete fill-up from Sat, 9 May 2026 | Delete
April 2026
51.59 GBP spent
[tappable] Thu, 23 Apr 2026 | 34.37 L  ·  51.59 GBP  ·  1.501 GBP/L | 329 mi driven | 43.5 mpg (UK)  ·  BP
[button] Edit fill-up from Thu, 23 Apr 2026 | Edit
[button] Delete fill-up from Thu, 23 Apr 2026 | Delete
```

### Step 36: see
Screen now: (unchanged)
Screenshot: screen-12.png

### Step 37: tap "Edit"
Result: tapped button "Edit fill-up from Mon, 22 Jun 2026 | Edit" (5 matches, used match 0)
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Mon, 22 Jun 2026
[button] Date: Mon, 22 Jun 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "277.8"
[field] Fuel amount = "29.95"
[button] Fuel amount unit: L | L
[field] Price per L | GBP/L | worked out from the amount and total = "1.496"
[field] Total paid | optional = "44.82"
[button] Currency: GBP | GBP
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Tesco"
[button] Cancel editing
[button] Save changes
```

### Step 38: see
Screen now: (unchanged)
Screenshot: screen-13.png

### Step 39: note
> Checking it kept 187 miles and about 14 litres.
Screen now: (unchanged)

### Step 40: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
19 fill-ups · 815.90 GBP
December 2026
103.46 GBP spent
[tappable] Thu, 31 Dec 2026 | 14 L  ·  20.00 GBP  ·  1.429 GBP/L | 187 mi driven | Partial fill  ·  Sainsbury's
[button] Edit fill-up from Thu, 31 Dec 2026 | Edit
[button] Delete fill-up from Thu, 31 Dec 2026 | Delete
[tappable] Sun, 20 Dec 2026 | 33.56 L  ·  47.20 GBP  ·  1.406 GBP/L | 312.5 mi driven | 42.3 mpg (UK)  ·  Sainsbury's
[button] Edit fill-up from Sun, 20 Dec 2026 | Edit
[button] Delete fill-up from Sun, 20 Dec 2026 | Delete
[tappable] Mon, 7 Dec 2026 | 24.09 L  ·  36.26 GBP  ·  1.505 GBP/L | 253.9 mi driven | 47.9 mpg (UK)  ·  Sainsbury's
[button] Edit fill-up from Mon, 7 Dec 2026 | Edit
[button] Delete fill-up from Mon, 7 Dec 2026 | Delete
November 2026
96.00 GBP spent
[tappable] Wed, 25 Nov 2026 | 35.75 L  ·  53.13 GBP  ·  1.486 GBP/L | 361.6 mi driven | 46.0 mpg (UK)  ·  BP
[button] Edit fill-up from Wed, 25 Nov 2026 | Edit
[button] Delete fill-up from Wed, 25 Nov 2026 | Delete
[tappable] Tue, 10 Nov 2026 | 29.86 L  ·  42.87 GBP  ·  1.436 GBP/L | 296.4 mi driven | 45.1 mpg (UK)  ·  Sainsbury's
[button] Edit fill-up from Tue, 10 Nov 2026 | Edit
[button] Delete fill-up from Tue, 10 Nov 2026 | Delete
```

### Step 41: tap "Settings"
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
[button] Home currency: GBP | GBP
Distance
[button] Distance: mi | mi
Fuel amount
[button] Fuel amount: L | L
Fuel economy
[button] Fuel economy: mpg (UK) | mpg (UK)
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

### Step 42: see
Screen now: (unchanged)
Screenshot: screen-14.png

### Step 43: note
> Just making sure it's set to miles, litres, pounds and UK mpg.
Screen now: (unchanged)

