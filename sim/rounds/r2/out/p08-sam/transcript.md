# Simulated session: p08-sam

Persona: 30, blind software tester in Chicago who uses TalkBack. Never looks at screenshots, only at what the screen reader announces (use look, never see). Miles, gallons, USD, has 12 months of history. Wants to log a fill-up and hear the last few entries and the mpg.

Setup: seed=us-miles-usd.json, home currency USD, distance unit MILE, volume unit GALLON, input currency USD, phone language en-US, economy unit MPG_US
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
[field] Odometer | last logged: 40,599 mi = ""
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

### Step 1: note
> Sam. TalkBack user, I'll only go by what's announced. Logging today's fill-up at Costco on Clybourn. Last one was 11 days ago, also Costco, odometer 40,599.
Screen now: (unchanged)

### Step 2: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 40,599 mi = ""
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

### Step 3: fill "Odometer" "40912"
Result: typed "40912" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 40,599 mi = "40912" (focused)
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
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

### Step 4: note
> I should hear the distance since last fill-up filled in: 313 miles.
Screen now: (unchanged)

### Step 5: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 40,599 mi = "40912" (focused)
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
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

### Step 6: fill "Fuel amount" "13.42"
Result: typed "13.42" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 40,599 mi = "40912"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42" (focused)
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 7: fill "Price per" "3.189"
Result: typed "3.189" into field "Price per gal"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 40,599 mi = "40912"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 8: note
> Total should be announced as about 42.80 USD, worked out for me.
Screen now: (unchanged)

### Step 9: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 40,599 mi = "40912"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 10: note
> Recent stations should offer Costco as a button.
Screen now: (unchanged)

### Step 11: tap "Costco"
Result: tapped button "Costco"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 40,599 mi = "40912"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[button] Save fill-up
```

### Step 12: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 40,599 mi = "40912"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[button] Save fill-up
```

### Step 13: tap "More details"
Result: tapped button "More details"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 40,599 mi = "40912"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = ""
[button] Save fill-up
```

### Step 14: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 40,599 mi = "40912"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = ""
[button] Save fill-up
```

### Step 15: fill "Octane" "87"
Result: typed "87" into field "Octane"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189"
[field] Total paid | worked out from the amount and price = "42.8"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = "87" (focused)
[button] Save fill-up
```

### Step 16: fill "Note" "Commute week"
Result: typed "Commute week" into field "Note"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Fuel amount = "13.42"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189"
[field] Total paid | worked out from the amount and price = "42.8"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = "87"
[field] Note | optional = "Commute week" (focused)
[button] Save fill-up
```

### Step 17: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189"
[field] Total paid | worked out from the amount and price = "42.8"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = "87"
[field] Note | optional = "Commute week" (focused)
[button] Read numbers from a photo (experimental)
[button] Save fill-up
```

### Step 18: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189"
[field] Total paid | worked out from the amount and price = "42.8"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = "87"
[field] Note | optional = "Commute week" (focused)
[button] Read numbers from a photo (experimental)
[button] Save fill-up
```

### Step 19: note
> Does the Filled the tank switch announce its state? It should be on.
Screen now: (unchanged)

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
[button] Chevron
[button] Arco
[button] Costco
[button] More details
[field] Octane | optional = ""
[field] Note | optional = "" (focused)
[button] Read numbers from a photo (experimental)
[button] Save fill-up
Fill-up saved. This tank: 23.3 mpg (US).
[button] Dismiss
```

### Step 21: look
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
[button] Chevron
[button] Arco
[button] Costco
[button] More details
[field] Octane | optional = ""
[field] Note | optional = "" (focused)
[button] Read numbers from a photo (experimental)
[button] Save fill-up
Fill-up saved. This tank: 23.3 mpg (US).
[button] Dismiss
```

### Step 22: note
> I expect to hear the saved message and this tank's mpg: 313 over 13.42 is about 23.3 mpg.
Screen now: (unchanged)

### Step 23: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
31 fill-ups · 1,471.45 USD
December 2026
140.86 USD spent
[tappable] Thu, Dec 31, 2026 | 13.42 gal  ·  42.80 USD  ·  3.189 USD/gal | Odometer 40,912 mi  ·  313 mi driven | 23.3 mpg (US)  ·  Costco  ·  Octane 87 | Commute week
[button] Edit fill-up from Thu, Dec 31, 2026 | Edit
[button] Delete fill-up from Thu, Dec 31, 2026 | Delete
[tappable] Sun, Dec 20, 2026 | 15.23 gal  ·  49.98 USD  ·  3.282 USD/gal | Odometer 40,599 mi | 22.5 mpg (US)  ·  Costco
[button] Edit fill-up from Sun, Dec 20, 2026 | Edit
[button] Delete fill-up from Sun, Dec 20, 2026 | Delete
[tappable] Mon, Dec 7, 2026 | 14.05 gal  ·  48.08 USD  ·  3.422 USD/gal | Odometer 40,257 mi | 23.5 mpg (US)  ·  Chevron
[button] Edit fill-up from Mon, Dec 7, 2026 | Edit
[button] Delete fill-up from Mon, Dec 7, 2026 | Delete
November 2026
141.34 USD spent
[tappable] Sat, Nov 28, 2026 | 12.1 gal  ·  42.58 USD  ·  3.519 USD/gal | Odometer 39,927 mi | 23.4 mpg (US)  ·  Costco
[button] Edit fill-up from Sat, Nov 28, 2026 | Edit
[button] Delete fill-up from Sat, Nov 28, 2026 | Delete
[tappable] Sun, Nov 15, 2026 | 13.69 gal  ·  44.87 USD  ·  3.278 USD/gal | Odometer 39,644 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit fill-up from Sun, Nov 15, 2026 | Edit
[button] Delete fill-up from Sun, Nov 15, 2026 | Delete
```

### Step 24: look
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
31 fill-ups · 1,471.45 USD
December 2026
140.86 USD spent
[tappable] Thu, Dec 31, 2026 | 13.42 gal  ·  42.80 USD  ·  3.189 USD/gal | Odometer 40,912 mi  ·  313 mi driven | 23.3 mpg (US)  ·  Costco  ·  Octane 87 | Commute week
[button] Edit fill-up from Thu, Dec 31, 2026 | Edit
[button] Delete fill-up from Thu, Dec 31, 2026 | Delete
[tappable] Sun, Dec 20, 2026 | 15.23 gal  ·  49.98 USD  ·  3.282 USD/gal | Odometer 40,599 mi | 22.5 mpg (US)  ·  Costco
[button] Edit fill-up from Sun, Dec 20, 2026 | Edit
[button] Delete fill-up from Sun, Dec 20, 2026 | Delete
[tappable] Mon, Dec 7, 2026 | 14.05 gal  ·  48.08 USD  ·  3.422 USD/gal | Odometer 40,257 mi | 23.5 mpg (US)  ·  Chevron
[button] Edit fill-up from Mon, Dec 7, 2026 | Edit
[button] Delete fill-up from Mon, Dec 7, 2026 | Delete
November 2026
141.34 USD spent
[tappable] Sat, Nov 28, 2026 | 12.1 gal  ·  42.58 USD  ·  3.519 USD/gal | Odometer 39,927 mi | 23.4 mpg (US)  ·  Costco
[button] Edit fill-up from Sat, Nov 28, 2026 | Edit
[button] Delete fill-up from Sat, Nov 28, 2026 | Delete
[tappable] Sun, Nov 15, 2026 | 13.69 gal  ·  44.87 USD  ·  3.278 USD/gal | Odometer 39,644 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit fill-up from Sun, Nov 15, 2026 | Edit
[button] Delete fill-up from Sun, Nov 15, 2026 | Delete
```

### Step 25: note
> Listening for each entry: date, gallons, cost, price per gallon, mpg. And whether Edit and Delete say which entry they belong to.
Screen now: (unchanged)

### Step 26: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Sun, Jun 21, 2026 | 15.08 gal  ·  51.43 USD  ·  3.41 USD/gal | Odometer 35,591 mi | 22.5 mpg (US)  ·  Arco
[button] Edit fill-up from Sun, Jun 21, 2026 | Edit
[button] Delete fill-up from Sun, Jun 21, 2026 | Delete
[tappable] Sun, Jun 7, 2026 | 15.27 gal  ·  51.76 USD  ·  3.39 USD/gal | Odometer 35,251 mi | 24.4 mpg (US)  ·  Arco
[button] Edit fill-up from Sun, Jun 7, 2026 | Edit
[button] Delete fill-up from Sun, Jun 7, 2026 | Delete
May 2026
99.34 USD spent
[tappable] Sun, May 24, 2026 | 12.63 gal  ·  44.44 USD  ·  3.519 USD/gal | Odometer 34,879 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit fill-up from Sun, May 24, 2026 | Edit
[button] Delete fill-up from Sun, May 24, 2026 | Delete
[tappable] Mon, May 11, 2026 | 15.92 gal  ·  54.90 USD  ·  3.448 USD/gal | Odometer 34,590 mi | 22.1 mpg (US)  ·  Chevron
[button] Edit fill-up from Mon, May 11, 2026 | Edit
[button] Delete fill-up from Mon, May 11, 2026 | Delete
April 2026
148.01 USD spent
[tappable] Wed, Apr 29, 2026 | 10.4 gal  ·  35.00 USD  ·  3.365 USD/gal | Odometer 34,238 mi | 24.1 mpg (US)  ·  Arco
[button] Edit fill-up from Wed, Apr 29, 2026 | Edit
[button] Delete fill-up from Wed, Apr 29, 2026 | Delete
[tappable] Sat, Apr 18, 2026 | 15.08 gal  ·  55.45 USD  ·  3.677 USD/gal | Odometer 33,987 mi | 22.8 mpg (US)  ·  Costco
```

### Step 27: look
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Sun, Jun 7, 2026 | 15.27 gal  ·  51.76 USD  ·  3.39 USD/gal | Odometer 35,251 mi | 24.4 mpg (US)  ·  Arco
[button] Edit fill-up from Sun, Jun 7, 2026 | Edit
[button] Delete fill-up from Sun, Jun 7, 2026 | Delete
May 2026
99.34 USD spent
[tappable] Sun, May 24, 2026 | 12.63 gal  ·  44.44 USD  ·  3.519 USD/gal | Odometer 34,879 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit fill-up from Sun, May 24, 2026 | Edit
[button] Delete fill-up from Sun, May 24, 2026 | Delete
[tappable] Mon, May 11, 2026 | 15.92 gal  ·  54.90 USD  ·  3.448 USD/gal | Odometer 34,590 mi | 22.1 mpg (US)  ·  Chevron
[button] Edit fill-up from Mon, May 11, 2026 | Edit
[button] Delete fill-up from Mon, May 11, 2026 | Delete
April 2026
148.01 USD spent
[tappable] Wed, Apr 29, 2026 | 10.4 gal  ·  35.00 USD  ·  3.365 USD/gal | Odometer 34,238 mi | 24.1 mpg (US)  ·  Arco
[button] Edit fill-up from Wed, Apr 29, 2026 | Edit
[button] Delete fill-up from Wed, Apr 29, 2026 | Delete
[tappable] Sat, Apr 18, 2026 | 15.08 gal  ·  55.45 USD  ·  3.677 USD/gal | Odometer 33,987 mi | 22.8 mpg (US)  ·  Costco
[button] Edit fill-up from Sat, Apr 18, 2026 | Edit
[button] Delete fill-up from Sat, Apr 18, 2026 | Delete
[tappable] Mon, Apr 6, 2026 | 15.98 gal  ·  57.56 USD  ·  3.602 USD/gal | Odometer 33,643 mi | 23.4 mpg (US)  ·  Chevron
```

### Step 28: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Thu, Feb 26, 2026 | 11.78 gal  ·  40.49 USD  ·  3.437 USD/gal | Odometer 32,565 mi | 22.0 mpg (US)  ·  Costco
[button] Edit fill-up from Thu, Feb 26, 2026 | Edit
[button] Delete fill-up from Thu, Feb 26, 2026 | Delete
[tappable] Thu, Feb 12, 2026 | 13.63 gal  ·  49.51 USD  ·  3.632 USD/gal | Odometer 32,306 mi | 23.3 mpg (US)  ·  Costco
[button] Edit fill-up from Thu, Feb 12, 2026 | Edit
[button] Delete fill-up from Thu, Feb 12, 2026 | Delete
January 2026
132.57 USD spent
[tappable] Wed, Jan 28, 2026 | 13.3 gal  ·  47.53 USD  ·  3.574 USD/gal | Odometer 31,988 mi | 23.9 mpg (US)  ·  Arco
[button] Edit fill-up from Wed, Jan 28, 2026 | Edit
[button] Delete fill-up from Wed, Jan 28, 2026 | Delete
[tappable] Sat, Jan 17, 2026 | 13.56 gal  ·  44.45 USD  ·  3.278 USD/gal | Odometer 31,670 mi | 24.3 mpg (US)  ·  Chevron
[button] Edit fill-up from Sat, Jan 17, 2026 | Edit
[button] Delete fill-up from Sat, Jan 17, 2026 | Delete
[tappable] Mon, Jan 5, 2026 | 11.84 gal  ·  40.59 USD  ·  3.428 USD/gal | Odometer 31,340 mi | Arco
[button] Edit fill-up from Mon, Jan 5, 2026 | Edit
[button] Delete fill-up from Mon, Jan 5, 2026 | Delete
```

### Step 29: look
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Thu, Feb 26, 2026 | 11.78 gal  ·  40.49 USD  ·  3.437 USD/gal | Odometer 32,565 mi | 22.0 mpg (US)  ·  Costco
[button] Edit fill-up from Thu, Feb 26, 2026 | Edit
[button] Delete fill-up from Thu, Feb 26, 2026 | Delete
[tappable] Thu, Feb 12, 2026 | 13.63 gal  ·  49.51 USD  ·  3.632 USD/gal | Odometer 32,306 mi | 23.3 mpg (US)  ·  Costco
[button] Edit fill-up from Thu, Feb 12, 2026 | Edit
[button] Delete fill-up from Thu, Feb 12, 2026 | Delete
January 2026
132.57 USD spent
[tappable] Wed, Jan 28, 2026 | 13.3 gal  ·  47.53 USD  ·  3.574 USD/gal | Odometer 31,988 mi | 23.9 mpg (US)  ·  Arco
[button] Edit fill-up from Wed, Jan 28, 2026 | Edit
[button] Delete fill-up from Wed, Jan 28, 2026 | Delete
[tappable] Sat, Jan 17, 2026 | 13.56 gal  ·  44.45 USD  ·  3.278 USD/gal | Odometer 31,670 mi | 24.3 mpg (US)  ·  Chevron
[button] Edit fill-up from Sat, Jan 17, 2026 | Edit
[button] Delete fill-up from Sat, Jan 17, 2026 | Delete
[tappable] Mon, Jan 5, 2026 | 11.84 gal  ·  40.59 USD  ·  3.428 USD/gal | Odometer 31,340 mi | Arco
[button] Edit fill-up from Mon, Jan 5, 2026 | Edit
[button] Delete fill-up from Mon, Jan 5, 2026 | Delete
```

### Step 30: note
> Checking what Edit announces for the newest one. Am I clearly in edit mode, and how do I get out without changing anything?
Screen now: (unchanged)

### Step 31: tap "Edit"
Result: tapped button "Edit fill-up from Thu, Feb 26, 2026 | Edit" (5 matches, used match 0)
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Thu, Feb 26, 2026
[button] Date: Thu, Feb 26, 2026
[field] Odometer | last logged: 32,306 mi = "32565"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "11.78"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "3.437"
[field] Total paid | optional = "40.49"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] Cancel editing
[button] Save changes
```

### Step 32: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Thu, Feb 26, 2026
[button] Date: Thu, Feb 26, 2026
[field] Odometer | last logged: 32,306 mi = "32565"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "11.78"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "3.437"
[field] Total paid | optional = "40.49"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] Cancel editing
[button] Save changes
```

### Step 33: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
31 fill-ups · 1,471.45 USD
December 2026
140.86 USD spent
[tappable] Thu, Dec 31, 2026 | 13.42 gal  ·  42.80 USD  ·  3.189 USD/gal | Odometer 40,912 mi  ·  313 mi driven | 23.3 mpg (US)  ·  Costco  ·  Octane 87 | Commute week
[button] Edit fill-up from Thu, Dec 31, 2026 | Edit
[button] Delete fill-up from Thu, Dec 31, 2026 | Delete
[tappable] Sun, Dec 20, 2026 | 15.23 gal  ·  49.98 USD  ·  3.282 USD/gal | Odometer 40,599 mi | 22.5 mpg (US)  ·  Costco
[button] Edit fill-up from Sun, Dec 20, 2026 | Edit
[button] Delete fill-up from Sun, Dec 20, 2026 | Delete
[tappable] Mon, Dec 7, 2026 | 14.05 gal  ·  48.08 USD  ·  3.422 USD/gal | Odometer 40,257 mi | 23.5 mpg (US)  ·  Chevron
[button] Edit fill-up from Mon, Dec 7, 2026 | Edit
[button] Delete fill-up from Mon, Dec 7, 2026 | Delete
November 2026
141.34 USD spent
[tappable] Sat, Nov 28, 2026 | 12.1 gal  ·  42.58 USD  ·  3.519 USD/gal | Odometer 39,927 mi | 23.4 mpg (US)  ·  Costco
[button] Edit fill-up from Sat, Nov 28, 2026 | Edit
[button] Delete fill-up from Sat, Nov 28, 2026 | Delete
[tappable] Sun, Nov 15, 2026 | 13.69 gal  ·  44.87 USD  ·  3.278 USD/gal | Odometer 39,644 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit fill-up from Sun, Nov 15, 2026 | Edit
[button] Delete fill-up from Sun, Nov 15, 2026 | Delete
```

### Step 34: look
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
31 fill-ups · 1,471.45 USD
December 2026
140.86 USD spent
[tappable] Thu, Dec 31, 2026 | 13.42 gal  ·  42.80 USD  ·  3.189 USD/gal | Odometer 40,912 mi  ·  313 mi driven | 23.3 mpg (US)  ·  Costco  ·  Octane 87 | Commute week
[button] Edit fill-up from Thu, Dec 31, 2026 | Edit
[button] Delete fill-up from Thu, Dec 31, 2026 | Delete
[tappable] Sun, Dec 20, 2026 | 15.23 gal  ·  49.98 USD  ·  3.282 USD/gal | Odometer 40,599 mi | 22.5 mpg (US)  ·  Costco
[button] Edit fill-up from Sun, Dec 20, 2026 | Edit
[button] Delete fill-up from Sun, Dec 20, 2026 | Delete
[tappable] Mon, Dec 7, 2026 | 14.05 gal  ·  48.08 USD  ·  3.422 USD/gal | Odometer 40,257 mi | 23.5 mpg (US)  ·  Chevron
[button] Edit fill-up from Mon, Dec 7, 2026 | Edit
[button] Delete fill-up from Mon, Dec 7, 2026 | Delete
November 2026
141.34 USD spent
[tappable] Sat, Nov 28, 2026 | 12.1 gal  ·  42.58 USD  ·  3.519 USD/gal | Odometer 39,927 mi | 23.4 mpg (US)  ·  Costco
[button] Edit fill-up from Sat, Nov 28, 2026 | Edit
[button] Delete fill-up from Sat, Nov 28, 2026 | Delete
[tappable] Sun, Nov 15, 2026 | 13.69 gal  ·  44.87 USD  ·  3.278 USD/gal | Odometer 39,644 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit fill-up from Sun, Nov 15, 2026 | Edit
[button] Delete fill-up from Sun, Nov 15, 2026 | Delete
```

### Step 35: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: USD | USD
Fuel economy, all time: 23.2 mpg (US)
Last full tank: 23.3 mpg (US), Thu, Dec 31, 2026
Spent this month: 140.86 USD
Average price: 3.47 USD/gal
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 3 months · 8 fill-ups
Monthly spend: 120.18 USD, estimated
Monthly distance: 803 mi, estimated
Fuel economy in this period: 22.9 mpg (US)
Cost per mi: 0.15 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 140.86 USD.
```

### Step 36: look
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: USD | USD
Fuel economy, all time: 23.2 mpg (US)
Last full tank: 23.3 mpg (US), Thu, Dec 31, 2026
Spent this month: 140.86 USD
Average price: 3.47 USD/gal
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 3 months · 8 fill-ups
Monthly spend: 120.18 USD, estimated
Monthly distance: 803 mi, estimated
Fuel economy in this period: 22.9 mpg (US)
Cost per mi: 0.15 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 140.86 USD.
```

### Step 37: note
> I want the current mpg, and the charts to tell me something useful in words, not just 'chart'.
Screen now: (unchanged)

### Step 38: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: 22.9 mpg (US)
Cost per mi: 0.15 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 140.86 USD.
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 26 points. Latest value 23.3 mpg (US).
Price per gal (USD)
Chart of Price per gal (USD). 26 points. Latest value 3.189 USD/gal.
```

### Step 39: look
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: 22.9 mpg (US)
Cost per mi: 0.15 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 140.86 USD.
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 26 points. Latest value 23.3 mpg (US).
Price per gal (USD)
Chart of Price per gal (USD). 26 points. Latest value 3.189 USD/gal.
```

### Step 40: scroll "down"
Result: scrolled down
Screen now: (unchanged)

### Step 41: look
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Fuel economy in this period: 22.9 mpg (US)
Cost per mi: 0.15 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 140.86 USD.
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 26 points. Latest value 23.3 mpg (US).
Price per gal (USD)
Chart of Price per gal (USD). 26 points. Latest value 3.189 USD/gal.
```

### Step 42: tap "Weekly"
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
Weekly spend: 27.06 USD, estimated
Weekly distance: 191 mi, estimated
Fuel economy in this period: 23.1 mpg (US)
Cost per mi: 0.143 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 140.86 USD.
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 26 points. Latest value 23.3 mpg (US).
Price per gal (USD)
Chart of Price per gal (USD). 26 points. Latest value 3.189 USD/gal.
```

### Step 43: look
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
Weekly spend: 27.06 USD, estimated
Weekly distance: 191 mi, estimated
Fuel economy in this period: 23.1 mpg (US)
Cost per mi: 0.143 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 140.86 USD.
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 26 points. Latest value 23.3 mpg (US).
Price per gal (USD)
Chart of Price per gal (USD). 26 points. Latest value 3.189 USD/gal.
```

### Step 44: tap "Settings"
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

### Step 45: look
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

### Step 46: note
> Unit buttons that only say 'mi' or 'gal' are fine if the row heading is read with them. Checking.
Screen now: (unchanged)

### Step 47: tap "mpg (US)"
Result: tapped button "Fuel economy: mpg (US) | mpg (US)"
Screen now:
```
== Pop-up menu ==
[tappable] L/100 km
[tappable] km/L
[tappable] mpg (US)
[tappable] mpg (UK)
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

### Step 48: look
Screen now:
```
== Pop-up menu ==
[tappable] L/100 km
[tappable] km/L
[tappable] mpg (US)
[tappable] mpg (UK)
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

### Step 49: back
Result: pressed Back, the pop-up closed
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

### Step 50: look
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

### Step 51: tap "Log"
Result: tapped tab "Log"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Thu, Feb 26, 2026
[button] Date: Thu, Feb 26, 2026
[field] Odometer | last logged: 32,306 mi = "32565"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "11.78"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "3.437"
[field] Total paid | optional = "40.49"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] Cancel editing
[button] Save changes
```

### Step 52: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Thu, Feb 26, 2026
[button] Date: Thu, Feb 26, 2026
[field] Odometer | last logged: 32,306 mi = "32565"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "11.78"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "3.437"
[field] Total paid | optional = "40.49"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] Cancel editing
[button] Save changes
```

### Step 53: note
> Is the form empty again, not still editing the old entry? And the date button, does it read the full date?
Screen now: (unchanged)

### Step 54: tap "Date"
Result: tapped button "Date: Thu, Feb 26, 2026"
Screen now:
```
== Dialog (covers the screen) ==
Select date
Current selection: Thursday, February 26, 2026 | Feb 26, 2026
[button] Switch to text input mode
[button] February 2026 | Switch to selecting a year
[button] Change to previous month
[button] Change to next month
Sunday
Monday
Tuesday
Wednesday
Thursday
Friday
Saturday
[button] Sunday, February 1, 2026
[button] Monday, February 2, 2026
[button] Tuesday, February 3, 2026
[button] Wednesday, February 4, 2026
[button] Thursday, February 5, 2026
[button] Friday, February 6, 2026
[button] Saturday, February 7, 2026
[button] Sunday, February 8, 2026
[button] Monday, February 9, 2026
[button] Tuesday, February 10, 2026
[button] Wednesday, February 11, 2026
[button] Thursday, February 12, 2026
[button] Friday, February 13, 2026
[button] Saturday, February 14, 2026
[button] Sunday, February 15, 2026
[button] Monday, February 16, 2026
[button] Tuesday, February 17, 2026
[button] Wednesday, February 18, 2026
[button] Thursday, February 19, 2026
[button] Friday, February 20, 2026
[button] Saturday, February 21, 2026
[button] Sunday, February 22, 2026
[button] Monday, February 23, 2026
[button] Tuesday, February 24, 2026
[button] Wednesday, February 25, 2026
[button] Thursday, February 26, 2026 (selected)
[button] Friday, February 27, 2026
[button] Saturday, February 28, 2026
[button] Cancel
[button] OK
== Behind it ==
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Thu, Feb 26, 2026
[button] Date: Thu, Feb 26, 2026
[field] Odometer | last logged: 32,306 mi = "32565"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "11.78"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "3.437"
[field] Total paid | optional = "40.49"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] Cancel editing
[button] Save changes
```

### Step 55: look
Screen now:
```
== Dialog (covers the screen) ==
Select date
Current selection: Thursday, February 26, 2026 | Feb 26, 2026
[button] Switch to text input mode
[button] February 2026 | Switch to selecting a year
[button] Change to previous month
[button] Change to next month
Sunday
Monday
Tuesday
Wednesday
Thursday
Friday
Saturday
[button] Sunday, February 1, 2026
[button] Monday, February 2, 2026
[button] Tuesday, February 3, 2026
[button] Wednesday, February 4, 2026
[button] Thursday, February 5, 2026
[button] Friday, February 6, 2026
[button] Saturday, February 7, 2026
[button] Sunday, February 8, 2026
[button] Monday, February 9, 2026
[button] Tuesday, February 10, 2026
[button] Wednesday, February 11, 2026
[button] Thursday, February 12, 2026
[button] Friday, February 13, 2026
[button] Saturday, February 14, 2026
[button] Sunday, February 15, 2026
[button] Monday, February 16, 2026
[button] Tuesday, February 17, 2026
[button] Wednesday, February 18, 2026
[button] Thursday, February 19, 2026
[button] Friday, February 20, 2026
[button] Saturday, February 21, 2026
[button] Sunday, February 22, 2026
[button] Monday, February 23, 2026
[button] Tuesday, February 24, 2026
[button] Wednesday, February 25, 2026
[button] Thursday, February 26, 2026 (selected)
[button] Friday, February 27, 2026
[button] Saturday, February 28, 2026
[button] Cancel
[button] OK
== Behind it ==
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Thu, Feb 26, 2026
[button] Date: Thu, Feb 26, 2026
[field] Odometer | last logged: 32,306 mi = "32565"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "11.78"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "3.437"
[field] Total paid | optional = "40.49"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] Cancel editing
[button] Save changes
```

### Step 56: tap "Cancel"
Result: tapped button "Cancel"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Thu, Feb 26, 2026
[button] Date: Thu, Feb 26, 2026
[field] Odometer | last logged: 32,306 mi = "32565"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "11.78"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "3.437"
[field] Total paid | optional = "40.49"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] Cancel editing
[button] Save changes
```

### Step 57: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Thu, Feb 26, 2026
[button] Date: Thu, Feb 26, 2026
[field] Odometer | last logged: 32,306 mi = "32565"
[button] Distance unit: mi | mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "11.78"
[button] Fuel amount unit: gal (US) | gal (US)
[field] Price per gal | USD/gal | worked out from the amount and total = "3.437"
[field] Total paid | optional = "40.49"
[button] Currency: USD | USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] Cancel editing
[button] Save changes
```

