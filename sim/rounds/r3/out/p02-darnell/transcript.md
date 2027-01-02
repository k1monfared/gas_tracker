# Simulated session: p02-darnell

Persona: Darnell, 41, Ohio electrician, just installed the app, miles/US gallons/dollars, thinks in mpg, impatient with setup.

Setup: seed=none (fresh install), phone language en-US, first launch
Screen: phone, 393 x 851 dp, font scale 1.0, light mode. Today is 2026-12-31.

### Step 0: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Welcome to Gas Tracker
Pick the units you use. You can change them later in Settings.
Distance
[button] Distance: mi | mi
Fuel
[button] Fuel: gal (US) | gal (US)
Currency
[button] Currency: USD | USD
Fuel economy
[button] Fuel economy: mpg (US) | mpg (US)
[button] Save and start
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[button] Save fill-up
```

### Step 1: note
> Just installed this. At the pump at the Speedway, F-150. Don't want to read a manual. Let's go.
Screen now: (unchanged)

### Step 2: see
Screen now: (unchanged)
Screenshot: screen-1.png

### Step 3: note
> Welcome thing. mi, gal, USD, mpg (US). That's already what I use. Just hit the button.
Screen now: (unchanged)

### Step 4: tap "Save and start"
Result: tapped button "Save and start"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 5: see
Screen now: (unchanged)
Screenshot: screen-2.png

### Step 6: note
> Odometer reads 87,412. Pump says 19.842 gallons, $59.33.
Screen now: (unchanged)

### Step 7: fill "Odometer" "87412"
Result: typed "87412" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | total distance on the car, for example 48210 = "87412" (focused)
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 8: fill "Fuel amount" "19.842"
Result: typed "19.842" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | total distance on the car, for example 48210 = "87412"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "19.842" (focused)
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 9: fill "Total paid" "59.33"
Result: typed "59.33" into field "Total paid"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | total distance on the car, for example 48210 = "87412"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "19.842"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "2.99"
[field] Total paid | optional = "59.33" (focused)
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 10: see
Screen now: (unchanged)
Screenshot: screen-3.png

### Step 11: note
> It figured out the price per gallon. Should be about $2.99, which is what the sign says.
Screen now: (unchanged)

### Step 12: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 87,412 mi = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = "" (focused)
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
First fill-up saved. Fuel economy shows up after your next full tank.
[button] Dismiss
```

### Step 13: see
Screen now: (unchanged)
Screenshot: screen-4.png

### Step 14: note
> OK did that work? What does it say?
Screen now: (unchanged)

### Step 15: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: USD | USD
Fuel economy, all time: not available yet
Last full tank: not available yet
Fuel economy shows up after two full tanks with odometer readings.
Spent this month: 59.33 USD
Average price: 2.99 USD/gal
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on today · 1 fill-up
Spend in view: 59.33 USD
Distance in view: not available yet
Not enough history yet to estimate a monthly amount, so these are totals for the fill-ups in view.
Fuel economy in this period: not available yet
Cost per mi: not available yet
Cost per month (USD)
Chart of Cost per month. 1 points. Latest value 59.33 USD.
```

### Step 16: see
Screen now: (unchanged)
Screenshot: screen-5.png

### Step 17: note
> First fill-up so I don't expect mpg yet. Does it at least tell me what it needs, or just a bunch of dashes?
Screen now: (unchanged)

### Step 18: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: not available yet
Cost per mi: not available yet
Cost per month (USD)
Chart of Cost per month. 1 points. Latest value 59.33 USD.
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 0 points. Latest value -.
Price per gal (USD)
Chart of Price per gal (USD). 1 points. Latest value 2.99 USD/gal.
```

### Step 19: see
Screen now: (unchanged)
Screenshot: screen-6.png

### Step 20: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
1 fill-up · 59.33 USD
December 2026
59.33 USD spent
[tappable] Thu, Dec 31, 2026 | 19.842 gal  ·  59.33 USD  ·  2.99 USD/gal | Odometer 87,412 mi
[button] Edit fill-up from Thu, Dec 31, 2026 | Edit
[button] Delete fill-up from Thu, Dec 31, 2026 | Delete
```

### Step 21: see
Screen now: (unchanged)
Screenshot: screen-7.png

### Step 22: note
> Wait. I write the odometer on my receipts for work mileage. Last Monday's receipt is in the truck: 87,061 miles, 21.317 gallons, $65.23. If I put that in I should get my mpg right away.
Screen now: (unchanged)

### Step 23: tap "Log"
Result: tapped tab "Log"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 87,412 mi = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 24: tap "Date"
Result: tapped button "Date: Thu, Dec 31, 2026"
Screen now:
```
== Dialog (covers the screen) ==
Select date
Current selection: Thursday, December 31, 2026 | Dec 31, 2026
[button] Switch to text input mode
[button] December 2026 | Switch to selecting a year
[button] Change to previous month
[button] Change to next month
Sunday
Monday
Tuesday
Wednesday
Thursday
Friday
Saturday
[button] Tuesday, December 1, 2026
[button] Wednesday, December 2, 2026
[button] Thursday, December 3, 2026
[button] Friday, December 4, 2026
[button] Saturday, December 5, 2026
[button] Sunday, December 6, 2026
[button] Monday, December 7, 2026
[button] Tuesday, December 8, 2026
[button] Wednesday, December 9, 2026
[button] Thursday, December 10, 2026
[button] Friday, December 11, 2026
[button] Saturday, December 12, 2026
[button] Sunday, December 13, 2026
[button] Monday, December 14, 2026
[button] Tuesday, December 15, 2026
[button] Wednesday, December 16, 2026
[button] Thursday, December 17, 2026
[button] Friday, December 18, 2026
[button] Saturday, December 19, 2026
[button] Sunday, December 20, 2026
[button] Monday, December 21, 2026
[button] Tuesday, December 22, 2026
[button] Wednesday, December 23, 2026
[button] Thursday, December 24, 2026
[button] Friday, December 25, 2026
[button] Saturday, December 26, 2026
[button] Sunday, December 27, 2026
[button] Monday, December 28, 2026
[button] Tuesday, December 29, 2026
[button] Wednesday, December 30, 2026
[button] Today, Thursday, December 31, 2026 (selected)
[button] Cancel
[button] OK
== Behind it ==
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 87,412 mi = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 25: see
Screen now: (unchanged)
Screenshot: screen-8.png

### Step 26: tap "December 21"
Result: tapped button "Monday, December 21, 2026"
Screen now:
```
== Dialog (covers the screen) ==
Select date
Current selection: Monday, December 21, 2026 | Dec 21, 2026
[button] Switch to text input mode
[button] December 2026 | Switch to selecting a year
[button] Change to previous month
[button] Change to next month
Sunday
Monday
Tuesday
Wednesday
Thursday
Friday
Saturday
[button] Tuesday, December 1, 2026
[button] Wednesday, December 2, 2026
[button] Thursday, December 3, 2026
[button] Friday, December 4, 2026
[button] Saturday, December 5, 2026
[button] Sunday, December 6, 2026
[button] Monday, December 7, 2026
[button] Tuesday, December 8, 2026
[button] Wednesday, December 9, 2026
[button] Thursday, December 10, 2026
[button] Friday, December 11, 2026
[button] Saturday, December 12, 2026
[button] Sunday, December 13, 2026
[button] Monday, December 14, 2026
[button] Tuesday, December 15, 2026
[button] Wednesday, December 16, 2026
[button] Thursday, December 17, 2026
[button] Friday, December 18, 2026
[button] Saturday, December 19, 2026
[button] Sunday, December 20, 2026
[button] Monday, December 21, 2026 (selected)
[button] Tuesday, December 22, 2026
[button] Wednesday, December 23, 2026
[button] Thursday, December 24, 2026
[button] Friday, December 25, 2026
[button] Saturday, December 26, 2026
[button] Sunday, December 27, 2026
[button] Monday, December 28, 2026
[button] Tuesday, December 29, 2026
[button] Wednesday, December 30, 2026
[button] Today, Thursday, December 31, 2026
[button] Cancel
[button] OK
== Behind it ==
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 87,412 mi = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 27: tap "OK"
Result: tapped button "OK"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Mon, Dec 21, 2026
[field] Odometer | total distance on the car, for example 48210 = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 28: see
Screen now: (unchanged)
Screenshot: screen-9.png

### Step 29: fill "Odometer" "87061"
Result: typed "87061" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Mon, Dec 21, 2026
[field] Odometer | total distance on the car, for example 48210 = "87061" (focused)
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 30: fill "Fuel amount" "21.317"
Result: typed "21.317" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Mon, Dec 21, 2026
[field] Odometer | total distance on the car, for example 48210 = "87061"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "21.317" (focused)
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 31: fill "Total paid" "65.23"
Result: typed "65.23" into field "Total paid"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Mon, Dec 21, 2026
[field] Odometer | total distance on the car, for example 48210 = "87061"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "21.317"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "3.06"
[field] Total paid | optional = "65.23" (focused)
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 32: see
Screen now: (unchanged)
Screenshot: screen-10.png

### Step 33: note
> Hope it doesn't yell at me because the odometer is lower than the one I just put in. It's an older date.
Screen now: (unchanged)

### Step 34: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 87,412 mi = ""
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = "" (focused)
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
Fill-up saved.
[button] Dismiss
```

### Step 35: see
Screen now: (unchanged)
Screenshot: screen-11.png

### Step 36: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: USD | USD
Fuel economy, all time: 17.7 mpg (US)
Last full tank: 17.7 mpg (US), Thu, Dec 31, 2026
Spent this month: 124.56 USD
Average price: 3.026 USD/gal
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on since 21 Dec · 2 fill-ups
Monthly spend: 180.59 USD, estimated
Monthly distance: 1,068 mi, estimated
Fuel economy in this period: 17.7 mpg (US)
Cost per mi: 0.169 USD/mi
Cost per month (USD)
Chart of Cost per month. 1 points. Latest value 124.56 USD.
Fill-up saved.
[button] Dismiss
```

### Step 37: see
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: USD | USD
Fuel economy, all time: 17.7 mpg (US)
Last full tank: 17.7 mpg (US), Thu, Dec 31, 2026
Spent this month: 124.56 USD
Average price: 3.026 USD/gal
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on since 21 Dec · 2 fill-ups
Monthly spend: 180.59 USD, estimated
Monthly distance: 1,068 mi, estimated
Fuel economy in this period: 17.7 mpg (US)
Cost per mi: 0.169 USD/mi
Cost per month (USD)
Chart of Cost per month. 1 points. Latest value 124.56 USD.
```
Screenshot: screen-12.png

### Step 38: note
> 351 miles on 19.842 gallons should be about 17.7 mpg. Let's see if it says that.
Screen now: (unchanged)

### Step 39: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: 17.7 mpg (US)
Cost per mi: 0.169 USD/mi
Cost per month (USD)
Chart of Cost per month. 1 points. Latest value 124.56 USD.
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 1 points. Latest value 17.7 mpg (US).
Price per gal (USD)
Chart of Price per gal (USD). 2 points. Latest value 2.99 USD/gal.
```

### Step 40: see
Screen now: (unchanged)
Screenshot: screen-13.png

### Step 41: scroll "down"
Result: scrolled down
Screen now: (unchanged)

### Step 42: see
Screen now: (unchanged)
Screenshot: screen-14.png

### Step 43: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
2 fill-ups · 124.56 USD
December 2026
124.56 USD spent
[tappable] Thu, Dec 31, 2026 | 19.842 gal  ·  59.33 USD  ·  2.99 USD/gal | Odometer 87,412 mi | 17.7 mpg (US)
[button] Edit fill-up from Thu, Dec 31, 2026 | Edit
[button] Delete fill-up from Thu, Dec 31, 2026 | Delete
[tappable] Mon, Dec 21, 2026 | 21.317 gal  ·  65.23 USD  ·  3.06 USD/gal | Odometer 87,061 mi
[button] Edit fill-up from Mon, Dec 21, 2026 | Edit
[button] Delete fill-up from Mon, Dec 21, 2026 | Delete
```

### Step 44: see
Screen now: (unchanged)
Screenshot: screen-15.png

### Step 45: note
> Both should be there, Monday's below today's, and today's should show the mpg.
Screen now: (unchanged)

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
[button] Home currency: USD | USD
Distance
[button] Distance: mi | mi
Fuel amount
[button] Fuel amount: gal (US) | gal (US)
Fuel economy
[button] Fuel economy: mpg (US) | mpg (US)
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

### Step 47: see
Screen now: (unchanged)
Screenshot: screen-16.png

### Step 48: note
> That's enough. If it shows mpg I'll keep using it.
Screen now: (unchanged)

