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
[button] mi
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
[button] mi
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
[button] mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = ""
[button] gal
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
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
[button] mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = ""
[button] gal
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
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
[button] mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42" (focused)
[button] gal
[field] Price per gal | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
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
[button] mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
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
[button] mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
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
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 40,599 mi = "40912"
[button] mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] USD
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
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 40,599 mi = "40912"
[button] mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] USD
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
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 40,599 mi = "40912"
[button] mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = ""
```

### Step 14: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[button] Date: Thu, Dec 31, 2026
[field] Odometer | last logged: 40,599 mi = "40912"
[button] mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189" (focused)
[field] Total paid | worked out from the amount and price = "42.8"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = ""
```

### Step 15: fill "Octane" "87"
Result: typed "87" into field "Octane"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 40,599 mi = "40912"
[button] mi
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189"
[field] Total paid | worked out from the amount and price = "42.8"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = "87" (focused)
```

### Step 16: fill "Note" "Commute week"
Result: typed "Commute week" into field "Note"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | mi | filled in from the odometer, or type a trip reading = "313"
[field] Fuel amount = "13.42"
[button] gal
[field] Price per gal | USD/gal | optional, fill in any two of amount, price and total = "3.189"
[field] Total paid | worked out from the amount and price = "42.8"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = "87"
[field] Note | optional = "Commute week" (focused)
```

### Step 17: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Total paid | worked out from the amount and price = "42.8"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = "87"
[field] Note | optional = "Commute week" (focused)
[button] Save fill-up
[button] Read numbers from a photo (experimental)
```

### Step 18: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Total paid | worked out from the amount and price = "42.8"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
[button] More details
[field] Octane | optional = "87"
[field] Note | optional = "Commute week" (focused)
[button] Save fill-up
[button] Read numbers from a photo (experimental)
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
[field] Total paid | optional = ""
[button] USD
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
[button] Save fill-up
[button] Read numbers from a photo (experimental)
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
[field] Total paid | optional = ""
[button] USD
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
[button] Save fill-up
[button] Read numbers from a photo (experimental)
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
31 fill-ups · 420.20 USD
December 2026
68.70 USD spent
[tappable] Thu, Dec 31, 2026 | 13.42 gal  ·  42.80 USD  ·  3.189 USD/gal | Odometer 40,912 mi  ·  313 mi driven | 23.3 mpg (US)  ·  Costco  ·  Octane 87 | Commute week
[button] Edit
[button] Delete
[tappable] Sun, Dec 20, 2026 | 15.23 gal  ·  13.20 USD  ·  0.867 USD/gal | Odometer 40,599 mi | 22.5 mpg (US)  ·  Costco
[button] Edit
[button] Delete
[tappable] Mon, Dec 7, 2026 | 14.05 gal  ·  12.70 USD  ·  0.904 USD/gal | Odometer 40,257 mi | 23.5 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
November 2026
37.34 USD spent
[tappable] Sat, Nov 28, 2026 | 12.1 gal  ·  11.25 USD  ·  0.93 USD/gal | Odometer 39,927 mi | 23.4 mpg (US)  ·  Costco
[button] Edit
[button] Delete
[tappable] Sun, Nov 15, 2026 | 13.69 gal  ·  11.85 USD  ·  0.866 USD/gal | Odometer 39,644 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
```

### Step 24: look
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
31 fill-ups · 420.20 USD
December 2026
68.70 USD spent
[tappable] Thu, Dec 31, 2026 | 13.42 gal  ·  42.80 USD  ·  3.189 USD/gal | Odometer 40,912 mi  ·  313 mi driven | 23.3 mpg (US)  ·  Costco  ·  Octane 87 | Commute week
[button] Edit
[button] Delete
[tappable] Sun, Dec 20, 2026 | 15.23 gal  ·  13.20 USD  ·  0.867 USD/gal | Odometer 40,599 mi | 22.5 mpg (US)  ·  Costco
[button] Edit
[button] Delete
[tappable] Mon, Dec 7, 2026 | 14.05 gal  ·  12.70 USD  ·  0.904 USD/gal | Odometer 40,257 mi | 23.5 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
November 2026
37.34 USD spent
[tappable] Sat, Nov 28, 2026 | 12.1 gal  ·  11.25 USD  ·  0.93 USD/gal | Odometer 39,927 mi | 23.4 mpg (US)  ·  Costco
[button] Edit
[button] Delete
[tappable] Sun, Nov 15, 2026 | 13.69 gal  ·  11.85 USD  ·  0.866 USD/gal | Odometer 39,644 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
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
[tappable] Sun, Jun 21, 2026 | 15.08 gal  ·  13.59 USD  ·  0.901 USD/gal | Odometer 35,591 mi | 22.5 mpg (US)  ·  Arco
[button] Edit
[button] Delete
[tappable] Sun, Jun 7, 2026 | 15.27 gal  ·  13.67 USD  ·  0.895 USD/gal | Odometer 35,251 mi | 24.4 mpg (US)  ·  Arco
[button] Edit
[button] Delete
May 2026
26.24 USD spent
[tappable] Sun, May 24, 2026 | 12.63 gal  ·  11.74 USD  ·  0.93 USD/gal | Odometer 34,879 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
[tappable] Mon, May 11, 2026 | 15.92 gal  ·  14.50 USD  ·  0.911 USD/gal | Odometer 34,590 mi | 22.1 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
April 2026
39.11 USD spent
[tappable] Wed, Apr 29, 2026 | 10.4 gal  ·  9.25 USD  ·  0.889 USD/gal | Odometer 34,238 mi | 24.1 mpg (US)  ·  Arco
[button] Edit
[button] Delete
[tappable] Sat, Apr 18, 2026 | 15.08 gal  ·  14.65 USD  ·  0.971 USD/gal | Odometer 33,987 mi | 22.8 mpg (US)  ·  Costco
```

### Step 27: look
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Sun, Jun 7, 2026 | 15.27 gal  ·  13.67 USD  ·  0.895 USD/gal | Odometer 35,251 mi | 24.4 mpg (US)  ·  Arco
[button] Edit
[button] Delete
May 2026
26.24 USD spent
[tappable] Sun, May 24, 2026 | 12.63 gal  ·  11.74 USD  ·  0.93 USD/gal | Odometer 34,879 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
[tappable] Mon, May 11, 2026 | 15.92 gal  ·  14.50 USD  ·  0.911 USD/gal | Odometer 34,590 mi | 22.1 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
April 2026
39.11 USD spent
[tappable] Wed, Apr 29, 2026 | 10.4 gal  ·  9.25 USD  ·  0.889 USD/gal | Odometer 34,238 mi | 24.1 mpg (US)  ·  Arco
[button] Edit
[button] Delete
[tappable] Sat, Apr 18, 2026 | 15.08 gal  ·  14.65 USD  ·  0.971 USD/gal | Odometer 33,987 mi | 22.8 mpg (US)  ·  Costco
[button] Edit
[button] Delete
[tappable] Mon, Apr 6, 2026 | 15.98 gal  ·  15.21 USD  ·  0.952 USD/gal | Odometer 33,643 mi | 23.4 mpg (US)  ·  Chevron
```

### Step 28: scroll "down"
Result: scrolled down
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Thu, Feb 26, 2026 | 11.78 gal  ·  10.70 USD  ·  0.908 USD/gal | Odometer 32,565 mi | 22.0 mpg (US)  ·  Costco
[button] Edit
[button] Delete
[tappable] Thu, Feb 12, 2026 | 13.63 gal  ·  13.08 USD  ·  0.96 USD/gal | Odometer 32,306 mi | 23.3 mpg (US)  ·  Costco
[button] Edit
[button] Delete
January 2026
35.02 USD spent
[tappable] Wed, Jan 28, 2026 | 13.3 gal  ·  12.56 USD  ·  0.944 USD/gal | Odometer 31,988 mi | 23.9 mpg (US)  ·  Arco
[button] Edit
[button] Delete
[tappable] Sat, Jan 17, 2026 | 13.56 gal  ·  11.74 USD  ·  0.866 USD/gal | Odometer 31,670 mi | 24.3 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
[tappable] Mon, Jan 5, 2026 | 11.84 gal  ·  10.72 USD  ·  0.905 USD/gal | Odometer 31,340 mi | Arco
[button] Edit
[button] Delete
```

### Step 29: look
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
[tappable] Thu, Feb 26, 2026 | 11.78 gal  ·  10.70 USD  ·  0.908 USD/gal | Odometer 32,565 mi | 22.0 mpg (US)  ·  Costco
[button] Edit
[button] Delete
[tappable] Thu, Feb 12, 2026 | 13.63 gal  ·  13.08 USD  ·  0.96 USD/gal | Odometer 32,306 mi | 23.3 mpg (US)  ·  Costco
[button] Edit
[button] Delete
January 2026
35.02 USD spent
[tappable] Wed, Jan 28, 2026 | 13.3 gal  ·  12.56 USD  ·  0.944 USD/gal | Odometer 31,988 mi | 23.9 mpg (US)  ·  Arco
[button] Edit
[button] Delete
[tappable] Sat, Jan 17, 2026 | 13.56 gal  ·  11.74 USD  ·  0.866 USD/gal | Odometer 31,670 mi | 24.3 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
[tappable] Mon, Jan 5, 2026 | 11.84 gal  ·  10.72 USD  ·  0.905 USD/gal | Odometer 31,340 mi | Arco
[button] Edit
[button] Delete
```

### Step 30: note
> Checking what Edit announces for the newest one. Am I clearly in edit mode, and how do I get out without changing anything?
Screen now: (unchanged)

### Step 31: tap "Edit"
Result: tapped button "Edit" (5 matches, used match 0)
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Thu, Feb 26, 2026
[button] Date: Thu, Feb 26, 2026
[field] Odometer | last logged: 32,306 mi = "32565"
[button] mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "11.78"
[button] gal
[field] Price per gal | USD/gal | worked out from the amount and total = "0.908"
[field] Total paid | optional = "10.7"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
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
[button] mi
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "11.78"
[button] gal
[field] Price per gal | USD/gal | worked out from the amount and total = "0.908"
[field] Total paid | optional = "10.7"
[button] USD
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "Costco"
```

### Step 33: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
31 fill-ups · 420.20 USD
December 2026
68.70 USD spent
[tappable] Thu, Dec 31, 2026 | 13.42 gal  ·  42.80 USD  ·  3.189 USD/gal | Odometer 40,912 mi  ·  313 mi driven | 23.3 mpg (US)  ·  Costco  ·  Octane 87 | Commute week
[button] Edit
[button] Delete
[tappable] Sun, Dec 20, 2026 | 15.23 gal  ·  13.20 USD  ·  0.867 USD/gal | Odometer 40,599 mi | 22.5 mpg (US)  ·  Costco
[button] Edit
[button] Delete
[tappable] Mon, Dec 7, 2026 | 14.05 gal  ·  12.70 USD  ·  0.904 USD/gal | Odometer 40,257 mi | 23.5 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
November 2026
37.34 USD spent
[tappable] Sat, Nov 28, 2026 | 12.1 gal  ·  11.25 USD  ·  0.93 USD/gal | Odometer 39,927 mi | 23.4 mpg (US)  ·  Costco
[button] Edit
[button] Delete
[tappable] Sun, Nov 15, 2026 | 13.69 gal  ·  11.85 USD  ·  0.866 USD/gal | Odometer 39,644 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
```

### Step 34: look
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
31 fill-ups · 420.20 USD
December 2026
68.70 USD spent
[tappable] Thu, Dec 31, 2026 | 13.42 gal  ·  42.80 USD  ·  3.189 USD/gal | Odometer 40,912 mi  ·  313 mi driven | 23.3 mpg (US)  ·  Costco  ·  Octane 87 | Commute week
[button] Edit
[button] Delete
[tappable] Sun, Dec 20, 2026 | 15.23 gal  ·  13.20 USD  ·  0.867 USD/gal | Odometer 40,599 mi | 22.5 mpg (US)  ·  Costco
[button] Edit
[button] Delete
[tappable] Mon, Dec 7, 2026 | 14.05 gal  ·  12.70 USD  ·  0.904 USD/gal | Odometer 40,257 mi | 23.5 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
November 2026
37.34 USD spent
[tappable] Sat, Nov 28, 2026 | 12.1 gal  ·  11.25 USD  ·  0.93 USD/gal | Odometer 39,927 mi | 23.4 mpg (US)  ·  Costco
[button] Edit
[button] Delete
[tappable] Sun, Nov 15, 2026 | 13.69 gal  ·  11.85 USD  ·  0.866 USD/gal | Odometer 39,644 mi | 22.9 mpg (US)  ·  Chevron
[button] Edit
[button] Delete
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
[button] USD
Fuel economy: 23.2 mpg (US) | Fuel economy | 23.2 mpg (US)
Last full tank: 23.3 mpg (US), Thu, Dec 31, 2026 | Last full tank | 23.3 mpg (US) | Thu, Dec 31, 2026
Spent this month: 68.70 USD | Spent this month | 68.70 USD
Average price: 0.991 USD/gal | Average price | 0.991 USD/gal
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 25 days · 3 fill-ups
Monthly spend: 83.64 USD, estimated | Monthly spend | 83.64 USD | Projected from your recent fill-ups
Monthly distance: 1,199 mi, estimated | Monthly distance | 1,199 mi | Projected from your recent fill-ups
Fuel economy: 23.1 mpg (US) | Fuel economy | 23.1 mpg (US)
Cost per mi: 0.07 USD/mi | Cost per mi | 0.07 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 68.70 USD.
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
Fuel economy per tank (mpg (US))
```

### Step 36: look
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] USD
Fuel economy: 23.2 mpg (US) | Fuel economy | 23.2 mpg (US)
Last full tank: 23.3 mpg (US), Thu, Dec 31, 2026 | Last full tank | 23.3 mpg (US) | Thu, Dec 31, 2026
Spent this month: 68.70 USD | Spent this month | 68.70 USD
Average price: 0.991 USD/gal | Average price | 0.991 USD/gal
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on last 25 days · 3 fill-ups
Monthly spend: 83.64 USD, estimated | Monthly spend | 83.64 USD | Projected from your recent fill-ups
Monthly distance: 1,199 mi, estimated | Monthly distance | 1,199 mi | Projected from your recent fill-ups
Fuel economy: 23.1 mpg (US) | Fuel economy | 23.1 mpg (US)
Cost per mi: 0.07 USD/mi | Cost per mi | 0.07 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 68.70 USD.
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
Fuel economy per tank (mpg (US))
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
Monthly spend: 83.64 USD, estimated | Monthly spend | 83.64 USD | Projected from your recent fill-ups
Monthly distance: 1,199 mi, estimated | Monthly distance | 1,199 mi | Projected from your recent fill-ups
Fuel economy: 23.1 mpg (US) | Fuel economy | 23.1 mpg (US)
Cost per mi: 0.07 USD/mi | Cost per mi | 0.07 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 68.70 USD.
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
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 12 points. Latest value 23.3 mpg (US).
8/28
9/6
9/17
9/28
10/10
10/23
11/4
11/15
11/28
12/7
12/20
12/31
Price per gal (USD)
Chart of Price per gal (USD). 12 points. Latest value 3.189 USD/gal.
8/28
9/6
9/17
9/28
10/10
10/23
11/4
11/15
11/28
12/7
12/20
12/31
```

### Step 39: look
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Monthly spend: 83.64 USD, estimated | Monthly spend | 83.64 USD | Projected from your recent fill-ups
Monthly distance: 1,199 mi, estimated | Monthly distance | 1,199 mi | Projected from your recent fill-ups
Fuel economy: 23.1 mpg (US) | Fuel economy | 23.1 mpg (US)
Cost per mi: 0.07 USD/mi | Cost per mi | 0.07 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 68.70 USD.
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
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 12 points. Latest value 23.3 mpg (US).
8/28
9/6
9/17
9/28
10/10
10/23
11/4
11/15
11/28
12/7
12/20
12/31
Price per gal (USD)
Chart of Price per gal (USD). 12 points. Latest value 3.189 USD/gal.
8/28
9/6
9/17
9/28
10/10
10/23
11/4
11/15
11/28
12/7
12/20
12/31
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
Monthly spend: 83.64 USD, estimated | Monthly spend | 83.64 USD | Projected from your recent fill-ups
Monthly distance: 1,199 mi, estimated | Monthly distance | 1,199 mi | Projected from your recent fill-ups
Fuel economy: 23.1 mpg (US) | Fuel economy | 23.1 mpg (US)
Cost per mi: 0.07 USD/mi | Cost per mi | 0.07 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 68.70 USD.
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
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 12 points. Latest value 23.3 mpg (US).
8/28
9/6
9/17
9/28
10/10
10/23
11/4
11/15
11/28
12/7
12/20
12/31
Price per gal (USD)
Chart of Price per gal (USD). 12 points. Latest value 3.189 USD/gal.
8/28
9/6
9/17
9/28
10/10
10/23
11/4
11/15
11/28
12/7
12/20
12/31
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
Weekly spend: 19.24 USD, estimated | Weekly spend | 19.24 USD | Projected from your recent fill-ups
Weekly distance: 276 mi, estimated | Weekly distance | 276 mi | Projected from your recent fill-ups
Fuel economy: 23.1 mpg (US) | Fuel economy | 23.1 mpg (US)
Cost per mi: 0.07 USD/mi | Cost per mi | 0.07 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 68.70 USD.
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
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 12 points. Latest value 23.3 mpg (US).
8/28
9/6
9/17
9/28
10/10
10/23
11/4
11/15
11/28
12/7
12/20
12/31
Price per gal (USD)
Chart of Price per gal (USD). 12 points. Latest value 3.189 USD/gal.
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
Weekly spend: 19.24 USD, estimated | Weekly spend | 19.24 USD | Projected from your recent fill-ups
Weekly distance: 276 mi, estimated | Weekly distance | 276 mi | Projected from your recent fill-ups
Fuel economy: 23.1 mpg (US) | Fuel economy | 23.1 mpg (US)
Cost per mi: 0.07 USD/mi | Cost per mi | 0.07 USD/mi
Cost per month (USD)
Chart of Cost per month. 12 points. Latest value 68.70 USD.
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
Fuel economy per tank (mpg (US))
Chart of Fuel economy per tank (mpg (US)). 12 points. Latest value 23.3 mpg (US).
8/28
9/6
9/17
9/28
10/10
10/23
11/4
11/15
11/28
12/7
12/20
12/31
Price per gal (USD)
Chart of Price per gal (USD). 12 points. Latest value 3.189 USD/gal.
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
[button] USD
Distance
[button] mi
Fuel amount
[button] gal
Fuel economy
[button] mpg (US)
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
[button] USD
Distance
[button] mi
Fuel amount
[button] gal
Fuel economy
[button] mpg (US)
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
Result: tapped button "mpg (US)"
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
[button] USD
Distance
[button] mi
Fuel amount
[button] gal
Fuel economy
[button] mpg (US)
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
[button] USD
Distance
[button] mi
Fuel amount
[button] gal
Fuel economy
[button] mpg (US)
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
Result: pressed Back
Screen now: (unchanged)

### Step 50: look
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
[button] USD
Distance
[button] mi
Fuel amount
[button] gal
Fuel economy
[button] mpg (US)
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
Result: NOT FOUND: nothing tappable labelled "Log". Tappable things: "L/100 km"; "km/L"; "mpg (US)"; "mpg (UK)"
Screen now: (unchanged)
Screenshot: screen-1.png

### Step 52: look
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
[button] USD
Distance
[button] mi
Fuel amount
[button] gal
Fuel economy
[button] mpg (US)
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

### Step 53: note
> Is the form empty again, not still editing the old entry? And the date button, does it read the full date?
Screen now: (unchanged)

### Step 54: tap "Date"
Result: NOT FOUND: nothing tappable labelled "Date". Tappable things: "L/100 km"; "km/L"; "mpg (US)"; "mpg (UK)"
Screen now: (unchanged)
Screenshot: screen-2.png

### Step 55: look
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
[button] USD
Distance
[button] mi
Fuel amount
[button] gal
Fuel economy
[button] mpg (US)
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

### Step 56: tap "Cancel"
Result: NOT FOUND: nothing tappable labelled "Cancel". Tappable things: "L/100 km"; "km/L"; "mpg (US)"; "mpg (UK)"
Screen now: (unchanged)
Screenshot: screen-3.png

### Step 57: look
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
[button] USD
Distance
[button] mi
Fuel amount
[button] gal
Fuel economy
[button] mpg (US)
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
Your history stays on this phone. Exchange rates come from frankfurter.dev, only for fill-ups paid in another currency. Photos stay on the phone and are left out of cloud backups.
```

