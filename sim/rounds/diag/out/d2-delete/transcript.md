# Simulated session: d2-delete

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

### Step 1: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
3 fill-ups · 173.68 EUR
December 2026
66.96 EUR spent
[tappable] Sat, 5 Dec 2026 | 37.02 L  ·  66.96 EUR  ·  1.809 EUR/L | Odometer 13,337 km | 7.3 L/100 km  ·  Shell
[button] Edit
[button] Delete
November 2026
53.72 EUR spent
[tappable] Tue, 17 Nov 2026 | 29.23 L  ·  53.72 EUR  ·  1.838 EUR/L | Odometer 12,833 km | 7.4 L/100 km  ·  Shell
[button] Edit
[button] Delete
October 2026
53.00 EUR spent
[tappable] Sat, 31 Oct 2026 | 30.67 L  ·  53.00 EUR  ·  1.728 EUR/L | Odometer 12,437 km | Shell
[button] Edit
[button] Delete
```

### Step 2: see
Screen now: (unchanged)
Screenshot: screen-1.png

### Step 3: tap "Delete"
Result: tapped button "Delete" (3 matches, used match 0)
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
2 fill-ups · 106.72 EUR
November 2026
53.72 EUR spent
[tappable] Tue, 17 Nov 2026 | 29.23 L  ·  53.72 EUR  ·  1.838 EUR/L | Odometer 12,833 km | 7.4 L/100 km  ·  Shell
[button] Edit
[button] Delete
October 2026
53.00 EUR spent
[tappable] Sat, 31 Oct 2026 | 30.67 L  ·  53.00 EUR  ·  1.728 EUR/L | Odometer 12,437 km | Shell
[button] Edit
[button] Delete
Deleted the fill-up from Sat, 5 Dec 2026.
[button] Dismiss
[button] Undo
```

### Step 4: see
Screen now: (unchanged)
Screenshot: screen-2.png

### Step 5: tap "Undo"
Result: tapped button "Undo"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
3 fill-ups · 173.68 EUR
December 2026
66.96 EUR spent
[tappable] Sat, 5 Dec 2026 | 37.02 L  ·  66.96 EUR  ·  1.809 EUR/L | Odometer 13,337 km | 7.3 L/100 km  ·  Shell
[button] Edit
[button] Delete
November 2026
53.72 EUR spent
[tappable] Tue, 17 Nov 2026 | 29.23 L  ·  53.72 EUR  ·  1.838 EUR/L | Odometer 12,833 km | 7.4 L/100 km  ·  Shell
[button] Edit
[button] Delete
October 2026
53.00 EUR spent
[tappable] Sat, 31 Oct 2026 | 30.67 L  ·  53.00 EUR  ·  1.728 EUR/L | Odometer 12,437 km | Shell
[button] Edit
[button] Delete
```

