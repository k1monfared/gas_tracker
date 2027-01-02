# Simulated session: p06-tom

Persona: 45, lives in Vancouver, home currency CAD, on a road trip through Washington and Oregon paying in USD per gallon at US pumps. Sometimes has no data signal. Wants to log a US fill-up correctly and see his trip costs in CAD.

Setup: seed=commuter-km-cad.json, home currency CAD, distance unit KM, volume unit LITER, input currency CAD, phone language en-CA, economy unit L_PER_100_KM
Screen: phone, 393 x 851 dp, font scale 1.0, light mode. Today is 2027-01-02.

### Step 0: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Sat, Jan 2, 2027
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
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 108,695 km = "109310" (focused)
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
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

### Step 4: note
> Pump says 10.6 gallons at 3.899 a gallon, 41.33 USD. The form is in litres and CAD. Let me switch the fuel unit for this one.
Screen now: (unchanged)

### Step 5: tap "L"
Result: tapped button "Fuel amount unit: L | L"
Screen now:
```
== Pop-up menu ==
[tappable] L
[tappable] gal (US)
== Behind it ==
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 108,695 km = "109310" (focused)
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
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

### Step 6: see
Screen now: (unchanged)
Screenshot: screen-2.png

### Step 7: tap "gal"
Result: tapped tappable "gal (US)"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 108,695 km = "109310" (focused)
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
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
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 108,695 km = "109310"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6" (focused)
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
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
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 108,695 km = "109310"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | CAD/gal | optional, fill in any two of amount, price and total = "3.899" (focused)
[field] Total paid | worked out from the amount and price = "41.33"
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 10: tap "CAD"
Result: tapped button "Currency: CAD | CAD"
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
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 108,695 km = "109310"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | CAD/gal | optional, fill in any two of amount, price and total = "3.899" (focused)
[field] Total paid | worked out from the amount and price = "41.33"
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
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
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 108,695 km = "109310"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.899" (focused)
[field] Total paid | worked out from the amount and price = "41.33"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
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
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 108,695 km = "109310"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.899"
[field] Total paid | worked out from the amount and price = "41.33"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Chevron" (focused)
[button] Save fill-up
```

### Step 15: tap "More details"
Result: tapped button "More details"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 108,695 km = "109310"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.899"
[field] Total paid | worked out from the amount and price = "41.33"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Chevron" (focused)
[button] More details
[button] Save fill-up
```

### Step 16: fill "Octane" "87"
Result: typed "87" into field "Octane"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "615"
[field] Fuel amount = "10.6"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.899"
[field] Total paid | worked out from the amount and price = "41.33"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Chevron"
[button] More details
[field] Octane | optional = "87" (focused)
[button] Save fill-up
```

### Step 17: fill "Note" "Road trip, Centralia WA"
Result: typed "Road trip, Centralia WA" into field "Note"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Fuel amount = "10.6"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.899"
[field] Total paid | worked out from the amount and price = "41.33"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Chevron"
[button] More details
[field] Octane | optional = "87"
[field] Note | optional = "Road trip, Centralia WA" (focused)
[button] Save fill-up
```

### Step 18: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.899"
[field] Total paid | worked out from the amount and price = "41.33"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Chevron"
[button] More details
[field] Octane | optional = "87"
[field] Note | optional = "Road trip, Centralia WA" (focused)
[button] Read numbers from a photo (experimental)
[button] Save fill-up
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
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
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
[button] Read numbers from a photo (experimental)
[button] Save fill-up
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
January 2027
56.62 CAD spent
[tappable] Sat, Jan 2, 2027 | 40.13 L  ·  41.33 USD  ·  1.03 USD/L | ≈ 56.62 CAD (1 USD = 1.37 CAD) | Odometer 109,310 km  ·  615 km driven | 6.5 L/100 km  ·  Chevron  ·  Octane 87 | Road trip, Centralia WA
[button] Edit fill-up from Sat, Jan 2, 2027 | Edit
[button] Delete fill-up from Sat, Jan 2, 2027 | Delete
December 2026
141.60 CAD spent
[tappable] Sun, Dec 13, 2026 | 50.53 L  ·  77.15 CAD  ·  1.527 CAD/L | Odometer 108,695 km | 8.8 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Sun, Dec 13, 2026 | Edit
[button] Delete fill-up from Sun, Dec 13, 2026 | Delete
[tappable] Wed, Dec 2, 2026 | 41.21 L  ·  64.45 CAD  ·  1.564 CAD/L | Odometer 108,122 km | 9.1 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Wed, Dec 2, 2026 | Edit
[button] Delete fill-up from Wed, Dec 2, 2026 | Delete
November 2026
261.88 CAD spent
[tappable] Mon, Nov 23, 2026 | 36.34 L  ·  56.87 CAD  ·  1.565 CAD/L | Odometer 107,668 km | 8.6 L/100 km  ·  Esso  ·  Octane 87
[button] Edit fill-up from Mon, Nov 23, 2026 | Edit
[button] Delete fill-up from Mon, Nov 23, 2026 | Delete
[tappable] Tue, Nov 17, 2026 | 37.29 L  ·  58.53 CAD  ·  1.57 CAD/L | Odometer 107,244 km | 9.2 L/100 km  ·  Costco  ·  Octane 87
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
[button] Show costs in: CAD | CAD
Fuel economy, all time: 8.8 L/100 km
Last full tank: 6.5 L/100 km, Sat, Jan 2, 2027
Spent this month: 56.62 CAD
Average price: 1.614 CAD/L
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on the period since Oct 7 · 10 fill-ups
Monthly spend: 210.58 CAD, estimated
Monthly distance: 1,580 km, estimated
Fuel economy in this period: 8.5 L/100 km
Cost per km: 0.133 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 56.62 CAD.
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
Fuel economy in this period: 8.5 L/100 km
Cost per km: 0.133 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 56.62 CAD.
Fuel economy per tank (L/100 km)
Chart of Fuel economy per tank (L/100 km). 26 points. Latest value 6.5 L/100 km.
Price per L (CAD)
Chart of Price per L (CAD). 26 points. Latest value 1.411 CAD/L.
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
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 109,310 km = ""
[button] Distance unit: km | km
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
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 109,310 km = "109792" (focused)
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "482"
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

### Step 35: fill "Fuel amount" "11.9"
Result: typed "11.9" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 109,310 km = "109792"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "482"
[field] Fuel amount = "11.9" (focused)
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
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
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 109,310 km = "109792"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "482"
[field] Fuel amount = "11.9"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "4.25"
[field] Total paid | optional = "50.57" (focused)
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 37: fill "Station" "Shell"
Result: typed "Shell" into field "Station"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 109,310 km = "109792"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "482"
[field] Fuel amount = "11.9"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "4.25"
[field] Total paid | optional = "50.57"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Shell" (focused)
[button] Save fill-up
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
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "482"
[field] Fuel amount = "11.9"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "4.25"
[field] Total paid | optional = "50.57"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Shell" (focused)
[button] More details
[button] Read numbers from a photo (experimental)
[button] Save fill-up
```

### Step 41: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "" (focused)
Recent stations
[button] Costco
[button] Petro-Canada
[button] Esso
[button] Shell
[button] More details
[button] Read numbers from a photo (experimental)
[button] Save fill-up
Fill-up saved. This tank: 9.3 L/100 km.
[button] Dismiss
```

### Step 42: see
Screen now: (unchanged)
Screenshot: screen-12.png

### Step 43: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
42 fill-ups · 3,111.77 CAD
January 2027
125.90 CAD spent
[tappable] Sat, Jan 2, 2027 | 45.05 L  ·  50.57 USD  ·  1.123 USD/L | ≈ 69.28 CAD (1 USD = 1.37 CAD) | Odometer 109,792 km  ·  482 km driven | 9.3 L/100 km  ·  Shell
[button] Edit fill-up from Sat, Jan 2, 2027 | Edit
[button] Delete fill-up from Sat, Jan 2, 2027 | Delete
[tappable] Sat, Jan 2, 2027 | 40.13 L  ·  41.33 USD  ·  1.03 USD/L | ≈ 56.62 CAD (1 USD = 1.37 CAD) | Odometer 109,310 km  ·  615 km driven | 6.5 L/100 km  ·  Chevron  ·  Octane 87 | Road trip, Centralia WA
[button] Edit fill-up from Sat, Jan 2, 2027 | Edit
[button] Delete fill-up from Sat, Jan 2, 2027 | Delete
December 2026
141.60 CAD spent
[tappable] Sun, Dec 13, 2026 | 50.53 L  ·  77.15 CAD  ·  1.527 CAD/L | Odometer 108,695 km | 8.8 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Sun, Dec 13, 2026 | Edit
[button] Delete fill-up from Sun, Dec 13, 2026 | Delete
[tappable] Wed, Dec 2, 2026 | 41.21 L  ·  64.45 CAD  ·  1.564 CAD/L | Odometer 108,122 km | 9.1 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Wed, Dec 2, 2026 | Edit
[button] Delete fill-up from Wed, Dec 2, 2026 | Delete
November 2026
261.88 CAD spent
[tappable] Mon, Nov 23, 2026 | 36.34 L  ·  56.87 CAD  ·  1.565 CAD/L | Odometer 107,668 km | 8.6 L/100 km  ·  Esso  ·  Octane 87
Fill-up saved. This tank: 9.3 L/100 km.
[button] Dismiss
```

### Step 44: see
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
42 fill-ups · 3,111.77 CAD
January 2027
125.90 CAD spent
[tappable] Sat, Jan 2, 2027 | 45.05 L  ·  50.57 USD  ·  1.123 USD/L | ≈ 69.28 CAD (1 USD = 1.37 CAD) | Odometer 109,792 km  ·  482 km driven | 9.3 L/100 km  ·  Shell
[button] Edit fill-up from Sat, Jan 2, 2027 | Edit
[button] Delete fill-up from Sat, Jan 2, 2027 | Delete
[tappable] Sat, Jan 2, 2027 | 40.13 L  ·  41.33 USD  ·  1.03 USD/L | ≈ 56.62 CAD (1 USD = 1.37 CAD) | Odometer 109,310 km  ·  615 km driven | 6.5 L/100 km  ·  Chevron  ·  Octane 87 | Road trip, Centralia WA
[button] Edit fill-up from Sat, Jan 2, 2027 | Edit
[button] Delete fill-up from Sat, Jan 2, 2027 | Delete
December 2026
141.60 CAD spent
[tappable] Sun, Dec 13, 2026 | 50.53 L  ·  77.15 CAD  ·  1.527 CAD/L | Odometer 108,695 km | 8.8 L/100 km  ·  Costco  ·  Octane 87
[button] Edit fill-up from Sun, Dec 13, 2026 | Edit
[button] Delete fill-up from Sun, Dec 13, 2026 | Delete
[tappable] Wed, Dec 2, 2026 | 41.21 L  ·  64.45 CAD  ·  1.564 CAD/L | Odometer 108,122 km | 9.1 L/100 km  ·  Petro-Canada  ·  Octane 87
[button] Edit fill-up from Wed, Dec 2, 2026 | Edit
[button] Delete fill-up from Wed, Dec 2, 2026 | Delete
November 2026
261.88 CAD spent
[tappable] Mon, Nov 23, 2026 | 36.34 L  ·  56.87 CAD  ·  1.565 CAD/L | Odometer 107,668 km | 8.6 L/100 km  ·  Esso  ·  Octane 87
```
Screenshot: screen-13.png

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
[button] Home currency: CAD | CAD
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

### Step 47: see
Screen now: (unchanged)
Screenshot: screen-14.png

### Step 48: tap "CAD"
Result: tapped button "Home currency: CAD | CAD"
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
[button] Home currency: CAD | CAD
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
[button] Home currency: USD | USD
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

### Step 50: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: USD | USD
Fuel economy, all time: 8.8 L/100 km
Last full tank: 9.3 L/100 km, Sat, Jan 2, 2027
Spent this month: 91.90 USD
Average price: 1.177 USD/L
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on the period since Oct 7 · 11 fill-ups
Monthly spend: 171.40 USD, estimated
Monthly distance: 1,749 km, estimated
Fuel economy in this period: 8.6 L/100 km
Cost per km: 0.098 USD/km
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 91.90 USD.
```

### Step 51: see
Screen now: (unchanged)
Screenshot: screen-15.png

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
[button] Home currency: USD | USD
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

### Step 53: tap "USD"
Result: tapped button "Home currency: USD | USD"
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
[button] Home currency: USD | USD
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
[button] Home currency: CAD | CAD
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

### Step 55: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: CAD | CAD
Fuel economy, all time: 8.8 L/100 km
Last full tank: 9.3 L/100 km, Sat, Jan 2, 2027
Spent this month: 125.90 CAD
Average price: 1.612 CAD/L
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on the period since Oct 7 · 11 fill-ups
Monthly spend: 234.82 CAD, estimated
Monthly distance: 1,749 km, estimated
Fuel economy in this period: 8.6 L/100 km
Cost per km: 0.134 CAD/km
Cost per month (CAD)
Chart of Cost per month. 12 points. Latest value 125.90 CAD.
```

### Step 56: see
Screen now: (unchanged)
Screenshot: screen-16.png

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
[button] Date: Sat, Jan 2, 2027
[field] Odometer | last logged: 109,792 km = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: CAD | CAD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 59: see
Screen now: (unchanged)
Screenshot: screen-17.png

### Step 60: note
> At home I'll want litres and CAD again. Is it obvious which units the form is on now?
Screen now: (unchanged)

