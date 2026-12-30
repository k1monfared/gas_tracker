# Simulated session: smoke-log

Persona: Developer smoke test of logging, partial fill, warning dialog, edit, delete and undo.

Setup: seed=few-refills.json, home currency EUR, distance unit KM, volume unit LITER, input currency EUR, phone language en-IE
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

### Step 1: fill "Odometer" "13900"
Result: typed "13900" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Wed, 30 Dec 2026
[field] Odometer | last logged: 13,337 km = "13900" (focused)
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "563"
[field] Fuel amount = ""
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 2: fill "Fuel amount" "38"
Result: typed "38" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Wed, 30 Dec 2026
[field] Odometer | last logged: 13,337 km = "13900"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "563"
[field] Fuel amount = "38" (focused)
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 3: fill "Price per" "1.799"
Result: typed "1.799" into field "Price per L"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: Wed, 30 Dec 2026
[field] Odometer | last logged: 13,337 km = "13900"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "563"
[field] Fuel amount = "38"
[button] L
[field] Price per L | EUR/L | optional, fill in any two of amount, price and total = "1.799" (focused)
[field] Total paid | worked out from the amount and price = "68.36"
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 4: see
Screen now: (unchanged)
Screenshot: screen-1.png

### Step 5: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] L
[field] Price per L | EUR/L | optional, fill in any two of amount, price and total = "" (focused)
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Shell
[button] More details
[button] Save fill-up
Fill-up saved. This tank: 6.7 L/100 km.
[button] Dismiss
```

### Step 6: see
Screen now: (unchanged)
Screenshot: screen-2.png

### Step 7: fill "Odometer" "14100"
Result: typed "14100" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 13,900 km = "14100" (focused)
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "200"
[field] Fuel amount = ""
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Shell
[button] More details
```

### Step 8: fill "Fuel amount" "15"
Result: typed "15" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 13,900 km = "14100"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "200"
[field] Fuel amount = "15" (focused)
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Shell
[button] More details
```

### Step 9: fill "Total paid" "27"
Result: typed "27" into field "Total paid"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 13,900 km = "14100"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "200"
[field] Fuel amount = "15"
[button] L
[field] Price per L | EUR/L | worked out from the amount and total = "1.8"
[field] Total paid | optional = "27" (focused)
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Shell
[button] More details
```

### Step 10: tap "Filled the tank"
Result: tapped switch "Filled the tank | Turn off if you did not fill up all the way. Fuel economy is t"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 13,900 km = "14100"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "200"
[field] Fuel amount = "15"
[button] L
[field] Price per L | EUR/L | worked out from the amount and total = "1.8"
[field] Total paid | optional = "27" (focused)
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (off)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Shell
[button] More details
```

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
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = "" (focused)
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Shell
[button] More details
[button] Save fill-up
Partial fill saved. Fuel economy is worked out at your next full tank.
[button] Dismiss
```

### Step 12: fill "Odometer" "14200"
Result: typed "14200" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 14,100 km = "14200" (focused)
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "100"
[field] Fuel amount = ""
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Shell
[button] More details
Partial fill saved. Fuel economy is worked out at your next full tank.
[button] Dismiss
```

### Step 13: fill "Fuel amount" "40"
Result: typed "40" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Odometer | last logged: 14,100 km = "14200"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "100"
[field] Fuel amount = "40" (focused)
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Shell
[button] More details
```

### Step 14: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "" (focused)
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
[button] Shell
[button] More details
[button] Save fill-up
Fill-up saved. This tank: 10.8 L/100 km.
[button] Dismiss
```

### Step 15: see
Screen now: (unchanged)
Screenshot: screen-3.png

### Step 16: tap "Go back"
Result: NOT FOUND: nothing tappable labelled "Go back". Tappable things: "Log"; "Dashboard"; "History"; "Settings"; "Date: Wed, 30 Dec 2026"; "Odometer | last logged: 14,200 km"; "km"; "Distance since last fill-up | filled in "; "Fuel amount"; "L"; "Price per L | optional, fill in any two "; "Total paid | optional"; "EUR"; "Filled the tank | Turn off if you did no"; "I forgot to log a fill-up before this on"; "Station | optional"; "Shell"; "More details"; "Save fill-up"; "Read numbers from a photo (experimental)"; "Dismiss"
Screen now: (unchanged)
Screenshot: screen-4.png

### Step 17: tap "Date"
Result: tapped button "Date: Wed, 30 Dec 2026"
Screen now:
```
== Dialog (covers the screen) ==
Select date
Current selection: Wednesday, December 30, 2026 | Dec 30, 2026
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
[button] Today, Wednesday, December 30, 2026 (selected)
[button] Thursday, December 31, 2026 (disabled)
[button] Cancel
[button] OK
== Behind it ==
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[button] Date: Wed, 30 Dec 2026
[field] Odometer | last logged: 14,200 km = ""
[button] km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "" (focused)
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
```

### Step 18: see
Screen now: (unchanged)
Screenshot: screen-5.png

### Step 19: tap "Cancel"
Result: tapped button "Cancel"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[button] Date: Wed, 30 Dec 2026
[field] Odometer | last logged: 14,200 km = ""
[button] km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = "" (focused)
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
Recent stations
```

### Step 20: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
6 fill-ups · 269.04 EUR
December 2026
162.32 EUR spent
[tappable] Wed, 30 Dec 2026 | 40 L | Odometer 14,200 km  ·  100 km driven | 10.8 L/100 km
[button] Edit
[button] Delete
[tappable] Wed, 30 Dec 2026 | 15 L  ·  27.00 EUR  ·  1.8 EUR/L | Odometer 14,100 km  ·  200 km driven | Partial fill
[button] Edit
[button] Delete
[tappable] Wed, 30 Dec 2026 | 38 L  ·  68.36 EUR  ·  1.799 EUR/L | Odometer 13,900 km  ·  563 km driven
[button] Edit
[button] Delete
[tappable] Sat, 5 Dec 2026 | 37.02 L  ·  66.96 EUR  ·  1.809 EUR/L | Odometer 13,337 km | 7.3 L/100 km  ·  Shell
[button] Edit
[button] Delete
November 2026
53.72 EUR spent
[tappable] Tue, 17 Nov 2026 | 29.23 L  ·  53.72 EUR  ·  1.838 EUR/L | Odometer 12,833 km | 7.4 L/100 km  ·  Shell
[button] Edit
[button] Delete
```

### Step 21: see
Screen now: (unchanged)
Screenshot: screen-6.png

### Step 22: tap "Delete"
Result: tapped button "Delete" (5 matches, used match 0)
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
5 fill-ups · 269.04 EUR
December 2026
162.32 EUR spent
[tappable] Wed, 30 Dec 2026 | 15 L  ·  27.00 EUR  ·  1.8 EUR/L | Odometer 14,100 km  ·  200 km driven | Partial fill
[button] Edit
[button] Delete
[tappable] Wed, 30 Dec 2026 | 38 L  ·  68.36 EUR  ·  1.799 EUR/L | Odometer 13,900 km  ·  563 km driven | 6.9 L/100 km
[button] Edit
[button] Delete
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
Deleted the fill-up from Wed, 30 Dec 2026.
[button] Dismiss
[button] Undo
```

### Step 23: see
Screen now: (unchanged)
Screenshot: screen-7.png

### Step 24: tap "Undo"
Result: tapped button "Undo"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
6 fill-ups · 269.04 EUR
December 2026
162.32 EUR spent
[tappable] Wed, 30 Dec 2026 | 40 L | Odometer 14,200 km  ·  100 km driven | 10.8 L/100 km
[button] Edit
[button] Delete
[tappable] Wed, 30 Dec 2026 | 15 L  ·  27.00 EUR  ·  1.8 EUR/L | Odometer 14,100 km  ·  200 km driven | Partial fill
[button] Edit
[button] Delete
[tappable] Wed, 30 Dec 2026 | 38 L  ·  68.36 EUR  ·  1.799 EUR/L | Odometer 13,900 km  ·  563 km driven
[button] Edit
[button] Delete
[tappable] Sat, 5 Dec 2026 | 37.02 L  ·  66.96 EUR  ·  1.809 EUR/L | Odometer 13,337 km | 7.3 L/100 km  ·  Shell
[button] Edit
[button] Delete
November 2026
53.72 EUR spent
[tappable] Tue, 17 Nov 2026 | 29.23 L  ·  53.72 EUR  ·  1.838 EUR/L | Odometer 12,833 km | 7.4 L/100 km  ·  Shell
[button] Edit
[button] Delete
```

### Step 25: see
Screen now: (unchanged)
Screenshot: screen-8.png

### Step 26: tap "Edit"
Result: tapped button "Edit" (5 matches, used match 0)
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Editing the fill-up from Wed, 30 Dec 2026
[button] Date: Wed, 30 Dec 2026
[field] Odometer | last logged: 14,100 km = "14200"
[button] km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "100"
[field] Fuel amount = "40"
[button] L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
```

### Step 27: see
Screen now: (unchanged)
Screenshot: screen-9.png

### Step 28: tap "Settings"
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
[button] EUR
Distance
[button] km
Fuel amount
[button] L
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

### Step 29: tap "Export spreadsheet"
Result: tapped button "Export spreadsheet (CSV)"
System: the system save dialog is open, suggested file name "gas-tracker.csv" (use pick with a file name, or cancelpicker)
Screen now: (unchanged)

### Step 30: pick file=gas.csv
Result: saved the file as "gas.csv" (457 characters). Start of file: date,odometer,distance,distance_unit,volume,volume_unit,cost,currency,price_per_unit,full_tank,missed_previous,octane,station,note\n2026-10-31,12437,,km,30.67,L,53,EUR,1.728,yes,no,,Shell,\n2026-11-17,12833,,km,29.23,L,53.72,EUR,1.838,yes,no,,Shell,\n2026-12-05,13337,,km,37.02,L,66.96,EUR,1.809,yes,no,
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Settings
Units and currency
Home currency
[button] EUR
Distance
[button] km
Fuel amount
[button] L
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
Spreadsheet saved with 6 fill-ups.
[button] Dismiss
```

### Step 31: tap "Restore from backup"
Result: tapped button "Restore from backup"
System: the system file picker is open, asking for a file to open (use pick or cancelpicker)
Screen now: (unchanged)

### Step 32: pick file=backup-2yr.json
Result: chose the file "backup-2yr.json"
Screen now:
```
== Dialog (covers the screen) ==
Replace your history?
The backup has 34 fill-ups. Restoring it replaces the 6 fill-ups on this phone. Export a backup first if you want to keep them.
[button] Cancel
[button] Replace
== Behind it ==
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Settings
Units and currency
Home currency
[button] EUR
Distance
[button] km
Fuel amount
[button] L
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

### Step 33: see
Screen now: (unchanged)
Screenshot: screen-10.png

### Step 34: tap "Replace"
Result: tapped button "Replace"
Screen now:
```
Restored 34 fill-ups from the backup.
[button] Dismiss
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Settings
Units and currency
Home currency
[button] EUR
Distance
[button] km
Fuel amount
[button] L
Fuel economy
[button] L/100 km
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
```

### Step 35: see
Screen now: (unchanged)
Screenshot: screen-11.png

### Step 36: tap "Restore from backup"
Result: tapped button "Restore from backup"
System: the system file picker is open, asking for a file to open (use pick or cancelpicker)
Screen now:
```
Restored 34 fill-ups from the backup.
[button] Dismiss
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Units and currency
Home currency
[button] EUR
Distance
[button] km
Fuel amount
[button] L
Fuel economy
[button] L/100 km
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
```

### Step 37: pick file=broken-backup.json
Result: chose the file "broken-backup.json"
Screen now:
```
That file is not a Gas Tracker backup, or it is damaged. Nothing was changed.
[button] Dismiss
[tab] Log
[tab] Dashboard
[tab] History
[tab] Settings (selected)
Units and currency
Home currency
[button] EUR
Distance
[button] km
Fuel amount
[button] L
Fuel economy
[button] L/100 km
Exchange rates
Rates for fill-ups in other currencies are downloaded once and kept on this phone.
Backup and restore
A backup file lets you move your history to another phone or keep a copy. The spreadsheet export opens in Excel, Numbers or Google Sheets. Photos are not included.
[button] Export backup
[button] Export spreadsheet (CSV)
[button] Restore from backup
```

### Step 38: see
Screen now: (unchanged)
Screenshot: screen-12.png

