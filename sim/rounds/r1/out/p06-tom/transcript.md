# Simulated session: p06-tom

Persona: 45, lives in Vancouver, home currency CAD, on a road trip through Washington and Oregon paying in USD per gallon at US pumps. Sometimes has no data signal. Wants to log a US fill-up correctly and see his trip costs in CAD.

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
[button] km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 1: note
> Tom here. Chevron in Centralia, Washington, day two of the road trip. Paid in US dollars, pump counts US gallons. My odometer is in km and read 108,695 at my last Costco fill back home; now it says 109,310.
Screen now: (unchanged)

### Step 2: see
Screen now: (unchanged)
Screenshot: screen-1.png

### Step 3: fill "Odometer" "109310"
Result: typed "109310" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109310" (focused)
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = ""
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 4: note
> Pump says 10.6 gallons at 3.899 a gallon, 41.33 USD. The form is in litres and CAD. Let me switch the fuel unit for this one.
Screen now: (unchanged)

### Step 5: tap "L"
Result: tapped button "L"
Screen now:
```
== Pop-up menu ==
[tappable] L
[tappable] gal
== Behind it ==
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109310" (focused)
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = ""
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 6: see
Screen now: (unchanged)
Screenshot: screen-2.png

### Step 7: tap "gal"
Result: tapped tappable "gal"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109310" (focused)
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = ""
[button] gal
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 8: fill "Fuel amount" "10.6"
Result: typed "10.6" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109310"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6" (focused)
[button] gal
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 9: fill "Price per" "3.899"
Result: typed "3.899" into field "Price per gal"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109310"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] gal
[field] Price per gal | CAD/gal | optional, fill in any two of amount, price and total = "3.899" (focused)
[field] Total paid | worked out from the amount and price = "41.33"
[button] CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 10: tap "CAD"
Result: tapped button "CAD"
Screen now:
```
== Pop-up menu ==
[tappable] EUR
[tappable] USD
[tappable] GBP
[tappable] CAD
[tappable] AUD
[tappable] NZD
[tappable] CHF
[tappable] SEK
[tappable] NOK
[tappable] DKK
[tappable] PLN
[tappable] CZK
[tappable] HUF
[tappable] RON
[tappable] TRY
[tappable] JPY
[tappable] MXN
[tappable] BRL
== Behind it ==
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109310"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] gal
[field] Price per gal | CAD/gal | optional, fill in any two of amount, price and total = "3.899" (focused)
[field] Total paid | worked out from the amount and price = "41.33"
[button] CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 11: see
Screen now: (unchanged)
Screenshot: screen-3.png

### Step 12: tap "USD"
Result: tapped tappable "USD"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109310"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.899" (focused)
[field] Total paid | worked out from the amount and price = "41.33"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 13: see
Screen now: (unchanged)
Screenshot: screen-4.png

### Step 14: fill "Station" "Chevron"
Result: typed "Chevron" into field "Station"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109310"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.899"
[field] Total paid | worked out from the amount and price = "41.33"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Chevron" (focused)
```

### Step 15: tap "More details"
Result: tapped button "More details"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 108,695 km = "109310"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.899"
[field] Total paid | worked out from the amount and price = "41.33"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Chevron" (focused)
[button] More details
```

### Step 16: fill "Octane" "87"
Result: typed "87" into field "Octane"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 108,695 km = "109310"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.899"
[field] Total paid | worked out from the amount and price = "41.33"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Chevron"
[button] More details
[field] Octane | optional = "87" (focused)
```

### Step 17: fill "Note" "Road trip, Centralia WA"
Result: typed "Road trip, Centralia WA" into field "Note"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.899"
[field] Total paid | worked out from the amount and price = "41.33"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Chevron"
[button] More details
[field] Octane | optional = "87"
[field] Note | optional = "Road trip, Centralia WA" (focused)
```

### Step 18: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Total paid | worked out from the amount and price = "41.33"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Chevron"
[button] More details
[field] Octane | optional = "87"
[field] Note | optional = "Road trip, Centralia WA" (focused)
[button] Save fill-up
[button] Read numbers from a photo (experimental)
```

### Step 19: see
Screen now: (unchanged)
Screenshot: screen-5.png

### Step 20: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Total paid | optional = ""
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Costco
[button] Petro-Canada
[button] Esso
[button] Shell
[button] More details
[field] Octane | optional = ""
[field] Note | optional = "" (focused)
[button] Save fill-up
[button] Read numbers from a photo (experimental)
Fill-up saved. This tank: 6.5 L/100 km.
[button] Dismiss
```

### Step 21: see
Screen now: (unchanged)
Screenshot: screen-6.png

### Step 22: note
> 615 km on 10.6 US gallons, that's about 40 litres, so roughly 6.5 L/100 km. Let's see if it agrees.
Screen now: (unchanged)

### Step 23: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
41 fill-ups · 3,042.49 CAD
December 2026
133.77 CAD spent
[tappable] Thu, Dec 31, 2026 | 10.6 gal  ·  41.33 USD  ·  3.899 USD/gal  ≈  56.62 CAD | Odometer 109,310 km  ·  615 km driven | 6.5 L/100 km  ·  Chevron  ·  Octane 87 | Road trip, Centralia WA
[button] Edit
[button] Delete
[tappable] Fri, Dec 11, 2026 | 50.53 L  ·  77.15 CAD  ·  1.527 CAD/L | Odometer 108,695 km | 8.8 L/100 km  ·  Costco  ·  Octane 87
[button] Edit
[button] Delete
November 2026
244.18 CAD spent
[tappable] Mon, Nov 30, 2026 | 41.21 L  ·  64.45 CAD  ·  1.564 CAD/L | Odometer 108,122 km | 9.1 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit
[button] Delete
[tappable] Sat, Nov 21, 2026 | 36.34 L  ·  56.87 CAD  ·  1.565 CAD/L | Odometer 107,668 km | 8.6 L/100 km  ·  Esso  ·  Octane 87
[button] Edit
[button] Delete
[tappable] Sun, Nov 15, 2026 | 37.29 L  ·  58.53 CAD  ·  1.57 CAD/L | Odometer 107,244 km | 9.2 L/100 km  ·  Costco  ·  Octane 87
[button] Edit
[button] Delete
```

### Step 24: see
Screen now: (unchanged)
Screenshot: screen-7.png

### Step 25: note
> I want to see this one in Canadian dollars, about 56 or 57 CAD at today's rate, and ideally the 41.33 USD I actually paid too.
Screen now: (unchanged)

### Step 26: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] CAD
Fuel economy: 8.8 L/100 km | Fuel economy | 8.8 L/100 km
Last full tank: 6.5 L/100 km, Thu, Dec 31, 2026 | Last full tank | 6.5 L/100 km | Thu, Dec 31, 2026
Spent this month: 133.77 CAD | Spent this month | 133.77 CAD
Average price: 6.11 CAD/gal | Average price | 6.11 CAD/gal
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 21 days · 2 fill-ups
Monthly spend: 193.89 CAD, estimated | Monthly spend | 193.89 CAD | Projected from your recent fill-ups
Monthly distance: 1,722 km, estimated | Monthly distance | 1,722 km | Projected from your recent fill-ups
Fuel economy: 7.6 L/100 km | Fuel economy | 7.6 L/100 km
Cost per km: 0.113 CAD/km | Cost per km | 0.113 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 133.77 CAD.
Jan
Feb
Mar
Apr
May
Jun
Jul
Aug
Sep
Oct
Nov
Dec
Fuel economy per tank (L/100 km)
```

### Step 27: see
Screen now: (unchanged)
Screenshot: screen-8.png

### Step 28: note
> Spent this month was 77 and change before the trip. Now it should be around 134 CAD, not 77 + 41.
Screen now: (unchanged)

### Step 29: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Monthly spend: 193.89 CAD, estimated | Monthly spend | 193.89 CAD | Projected from your recent fill-ups
Monthly distance: 1,722 km, estimated | Monthly distance | 1,722 km | Projected from your recent fill-ups
Fuel economy: 7.6 L/100 km | Fuel economy | 7.6 L/100 km
Cost per km: 0.113 CAD/km | Cost per km | 0.113 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 133.77 CAD.
Jan
Feb
Mar
Apr
May
Jun
Jul
Aug
Sep
Oct
Nov
Dec
Fuel economy per tank (L/100 km)
Chart of Fuel economy per tank (L/100 km). 12 points. Latest value 6.5 L/100 km.
9/16
9/24
10/5
10/14
10/21
10/31
11/8
11/15
11/21
11/30
12/11
12/31
Price per gal (CAD)
Chart of Price per gal (CAD). 12 points. Latest value 5.342 CAD/gal.
9/16
9/24
10/5
10/14
10/21
10/31
11/8
11/15
11/21
11/30
12/11
12/31
```

### Step 30: see
Screen now: (unchanged)
Screenshot: screen-9.png

### Step 31: tap "Log"
Result: tapped tab "Log"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 109,310 km = ""
[button] km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] gal
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 32: see
Screen now: (unchanged)
Screenshot: screen-10.png

### Step 33: note
> Next stop, Oregon. Did the form remember gallons and USD, or is it back to litres and CAD? Both would be fine as long as it is obvious.
Screen now: (unchanged)

### Step 34: fill "Odometer" "109792"
Result: typed "109792" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 109,310 km = "109792" (focused)
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "482"
[field] Fuel amount = ""
[button] gal
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 35: fill "Fuel amount" "11.9"
Result: typed "11.9" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 109,310 km = "109792"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "482"
[field] Fuel amount = "11.9" (focused)
[button] gal
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 36: fill "Total paid" "50.57"
Result: typed "50.57" into field "Total paid"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 109,310 km = "109792"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "482"
[field] Fuel amount = "11.9"
[button] gal
[field] Price per gal | USD/gal | worked out from the amount and total = "4.25"
[field] Total paid | optional = "50.57" (focused)
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 37: fill "Station" "Shell"
Result: typed "Shell" into field "Station"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 109,310 km = "109792"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "482"
[field] Fuel amount = "11.9"
[button] gal
[field] Price per gal | USD/gal | worked out from the amount and total = "4.25"
[field] Total paid | optional = "50.57"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Shell" (focused)
```

### Step 38: see
Screen now: (unchanged)
Screenshot: screen-11.png

### Step 39: note
> If I were up in the Cascades with no signal right now I'd expect it to still save this in USD and tell me plainly which costs it couldn't convert yet. I can't test that today, I have bars here.
Screen now: (unchanged)

### Step 40: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Fuel amount = "11.9"
[button] gal
[field] Price per gal | USD/gal | worked out from the amount and total = "4.25"
[field] Total paid | optional = "50.57"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Shell" (focused)
[button] More details
[button] Save fill-up
[button] Read numbers from a photo (experimental)
```

### Step 41: tap "Save fill-up"
Result: FAILED: IllegalArgumentException: mixed currencies in dataset: [CAD, USD]
Screen now: (unchanged)
Screenshot: screen-12.png

### Step 42: see
Screen now: (unchanged)
Screenshot: screen-13.png

### Step 43: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
41 fill-ups · 3,042.49 CAD
December 2026
133.77 CAD spent
[tappable] Thu, Dec 31, 2026 | 10.6 gal  ·  41.33 USD  ·  3.899 USD/gal  ≈  56.62 CAD | Odometer 109,310 km  ·  615 km driven | 6.5 L/100 km  ·  Chevron  ·  Octane 87 | Road trip, Centralia WA
[button] Edit
[button] Delete
[tappable] Fri, Dec 11, 2026 | 50.53 L  ·  77.15 CAD  ·  1.527 CAD/L | Odometer 108,695 km | 8.8 L/100 km  ·  Costco  ·  Octane 87
[button] Edit
[button] Delete
November 2026
244.18 CAD spent
[tappable] Mon, Nov 30, 2026 | 41.21 L  ·  64.45 CAD  ·  1.564 CAD/L | Odometer 108,122 km | 9.1 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit
[button] Delete
[tappable] Sat, Nov 21, 2026 | 36.34 L  ·  56.87 CAD  ·  1.565 CAD/L | Odometer 107,668 km | 8.6 L/100 km  ·  Esso  ·  Octane 87
[button] Edit
[button] Delete
[tappable] Sun, Nov 15, 2026 | 37.29 L  ·  58.53 CAD  ·  1.57 CAD/L | Odometer 107,244 km | 9.2 L/100 km  ·  Costco  ·  Octane 87
[button] Edit
[button] Delete
```

### Step 44: see
Screen now: (unchanged)
Screenshot: screen-14.png

### Step 45: note
> What did the trip cost in US dollars? I'll change home currency to USD in Settings, then back to CAD. The totals should come back exactly where they were.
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
[button] CAD
Distance
[button] km
Fuel amount
[button] gal
Fuel economy
[button] L/100 km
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
Screenshot: screen-15.png

### Step 48: tap "CAD"
Result: tapped button "CAD"
Screen now:
```
== Pop-up menu ==
[tappable] EUR
[tappable] USD
[tappable] GBP
[tappable] CAD
[tappable] AUD
[tappable] NZD
[tappable] CHF
[tappable] SEK
[tappable] NOK
[tappable] DKK
[tappable] PLN
[tappable] CZK
[tappable] HUF
[tappable] RON
[tappable] TRY
[tappable] JPY
[tappable] MXN
[tappable] BRL
== Behind it ==
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Settings
Units and currency
Home currency
[button] CAD
Distance
[button] km
Fuel amount
[button] gal
Fuel economy
[button] L/100 km
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

### Step 49: tap "USD"
Result: tapped tappable "USD"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Settings
Units and currency
Home currency
[button] USD
Distance
[button] km
Fuel amount
[button] gal
Fuel economy
[button] L/100 km
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

### Step 50: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] USD
Fuel economy: 8.8 L/100 km | Fuel economy | 8.8 L/100 km
Last full tank: 6.5 L/100 km, Thu, Dec 31, 2026 | Last full tank | 6.5 L/100 km | Thu, Dec 31, 2026
Spent this month: 97.64 USD | Spent this month | 97.64 USD
Average price: 4.46 USD/gal | Average price | 4.46 USD/gal
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 21 days · 2 fill-ups
Monthly spend: 141.53 USD, estimated | Monthly spend | 141.53 USD | Projected from your recent fill-ups
Monthly distance: 1,722 km, estimated | Monthly distance | 1,722 km | Projected from your recent fill-ups
Fuel economy: 7.6 L/100 km | Fuel economy | 7.6 L/100 km
Cost per km: 0.082 USD/km | Cost per km | 0.082 USD/km
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 97.64 USD.
Jan
Feb
Mar
Apr
May
Jun
Jul
Aug
Sep
Oct
Nov
Dec
Fuel economy per tank (L/100 km)
```

### Step 51: see
Screen now: (unchanged)
Screenshot: screen-16.png

### Step 52: tap "Settings"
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
[button] USD
Distance
[button] km
Fuel amount
[button] gal
Fuel economy
[button] L/100 km
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

### Step 53: tap "USD"
Result: tapped button "USD"
Screen now:
```
== Pop-up menu ==
[tappable] EUR
[tappable] USD
[tappable] GBP
[tappable] CAD
[tappable] AUD
[tappable] NZD
[tappable] CHF
[tappable] SEK
[tappable] NOK
[tappable] DKK
[tappable] PLN
[tappable] CZK
[tappable] HUF
[tappable] RON
[tappable] TRY
[tappable] JPY
[tappable] MXN
[tappable] BRL
== Behind it ==
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Settings
Units and currency
Home currency
[button] USD
Distance
[button] km
Fuel amount
[button] gal
Fuel economy
[button] L/100 km
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

### Step 54: tap "CAD"
Result: tapped tappable "CAD"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Settings
Units and currency
Home currency
[button] CAD
Distance
[button] km
Fuel amount
[button] gal
Fuel economy
[button] L/100 km
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

### Step 55: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] CAD
Fuel economy: 8.8 L/100 km | Fuel economy | 8.8 L/100 km
Last full tank: 6.5 L/100 km, Thu, Dec 31, 2026 | Last full tank | 6.5 L/100 km | Thu, Dec 31, 2026
Spent this month: 133.77 CAD | Spent this month | 133.77 CAD
Average price: 6.11 CAD/gal | Average price | 6.11 CAD/gal
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 21 days · 2 fill-ups
Monthly spend: 193.89 CAD, estimated | Monthly spend | 193.89 CAD | Projected from your recent fill-ups
Monthly distance: 1,722 km, estimated | Monthly distance | 1,722 km | Projected from your recent fill-ups
Fuel economy: 7.6 L/100 km | Fuel economy | 7.6 L/100 km
Cost per km: 0.113 CAD/km | Cost per km | 0.113 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 133.77 CAD.
Jan
Feb
Mar
Apr
May
Jun
Jul
Aug
Sep
Oct
Nov
Dec
Fuel economy per tank (L/100 km)
```

### Step 56: see
Screen now: (unchanged)
Screenshot: screen-17.png

### Step 57: note
> Same CAD numbers as before I switched? That's what I'm checking.
Screen now: (unchanged)

### Step 58: tap "Log"
Result: tapped tab "Log"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 109,310 km = ""
[button] km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] gal
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 59: see
Screen now: (unchanged)
Screenshot: screen-18.png

### Step 60: note
> At home I'll want litres and CAD again. Is it obvious which units the form is on now?
Screen now: (unchanged)

