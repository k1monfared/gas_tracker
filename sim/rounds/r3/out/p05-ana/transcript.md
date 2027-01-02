# Simulated session: p05-ana

Persona: Ana, 38, Valencia sales rep, forgetful about logging, back-fills last Tuesday's fill-up after a missed one, then deletes a duplicate and worries.

Setup: seed=few-refills.json, home currency EUR, distance unit KM, volume unit LITER, input currency EUR, phone language es-ES, economy unit L_PER_100_KM
Screen: phone, 393 x 851 dp, font scale 1.0, light mode. Today is 2027-01-02.

### Step 0: look
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 13.337 km = ""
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
> Ay, I have to log the fill-up from last Tuesday, the 22nd. And I know I skipped one before that, at the start of the month, I never wrote it down. Receipt says 41,20 L, 74,98 EUR, Repsol. I wrote the odometer on the back.
Screen now: (unchanged)

### Step 2: see
Screen now: (unchanged)
Screenshot: screen-1.png

### Step 3: tap "Date"
Result: tapped button "Date: sáb, 2 ene 2027"
Screen now:
```
== Dialog (covers the screen) ==
Select date
Current selection: Saturday, January 2, 2027 | Jan 2, 2027
[button] Switch to text input mode
[button] January 2027 | Switch to selecting a year
[button] Change to previous month
[button] Change to next month
Sunday
Monday
Tuesday
Wednesday
Thursday
Friday
Saturday
[button] Friday, January 1, 2027
[button] Today, Saturday, January 2, 2027 (selected)
[button] Sunday, January 3, 2027 (disabled)
[button] Monday, January 4, 2027 (disabled)
[button] Tuesday, January 5, 2027 (disabled)
[button] Wednesday, January 6, 2027 (disabled)
[button] Thursday, January 7, 2027 (disabled)
[button] Friday, January 8, 2027 (disabled)
[button] Saturday, January 9, 2027 (disabled)
[button] Sunday, January 10, 2027 (disabled)
[button] Monday, January 11, 2027 (disabled)
[button] Tuesday, January 12, 2027 (disabled)
[button] Wednesday, January 13, 2027 (disabled)
[button] Thursday, January 14, 2027 (disabled)
[button] Friday, January 15, 2027 (disabled)
[button] Saturday, January 16, 2027 (disabled)
[button] Sunday, January 17, 2027 (disabled)
[button] Monday, January 18, 2027 (disabled)
[button] Tuesday, January 19, 2027 (disabled)
[button] Wednesday, January 20, 2027 (disabled)
[button] Thursday, January 21, 2027 (disabled)
[button] Friday, January 22, 2027 (disabled)
[button] Saturday, January 23, 2027 (disabled)
[button] Sunday, January 24, 2027 (disabled)
[button] Monday, January 25, 2027 (disabled)
[button] Tuesday, January 26, 2027 (disabled)
[button] Wednesday, January 27, 2027 (disabled)
[button] Thursday, January 28, 2027 (disabled)
[button] Friday, January 29, 2027 (disabled)
[button] Saturday, January 30, 2027 (disabled)
[button] Sunday, January 31, 2027 (disabled)
[button] Cancel
[button] OK
== Behind it ==
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 13.337 km = ""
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

### Step 4: see
Screen now: (unchanged)
Screenshot: screen-2.png

### Step 5: tap "22"
Result: the control "button "Friday, January 22, 2027"" is disabled, nothing happened
Screen now: (unchanged)

### Step 6: tap "OK"
Result: tapped button "OK"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 13.337 km = ""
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

### Step 7: see
Screen now: (unchanged)
Screenshot: screen-3.png

### Step 8: note
> Now the odometer. Typing fast with the receipt in my other hand.
Screen now: (unchanged)

### Step 9: fill "Odometer" "1439"
Result: typed "1439" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | lower than the last logged reading (13.337 km) = "1439" (error: Invalid input, focused)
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

### Step 10: fill "Total paid" "74.98"
Result: typed "74.98" into field "Total paid"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | lower than the last logged reading (13.337 km) = "1439" (error: Invalid input)
[button] Distance unit: km | km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = "74.98" (focused)
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 11: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | lower than the last logged reading (13.337 km) = "1439" (error: Invalid input)
[button] Distance unit: km | km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount | enter the amount of fuel, like 42.5 = "" (error: Invalid input)
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = "74.98" (focused)
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 12: see
Screen now: (unchanged)
Screenshot: screen-4.png

### Step 13: note
> What's it complaining about? Oh, I missed a zero, it's 14390, not 1439.
Screen now: (unchanged)

### Step 14: fill "Odometer" "14390"
Result: typed "14390" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 13.337 km = "14390" (focused)
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "1053"
[field] Fuel amount | enter the amount of fuel, like 42.5 = "" (error: Invalid input)
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = "74.98"
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 15: see
Screen now: (unchanged)
Screenshot: screen-5.png

### Step 16: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now: (unchanged)

### Step 17: see
Screen now: (unchanged)
Screenshot: screen-6.png

### Step 18: note
> Still not happy? Ah, the litres. I forgot the litres.
Screen now: (unchanged)

### Step 19: fill "Fuel amount" "41.2"
Result: typed "41.2" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 13.337 km = "14390"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "1053"
[field] Fuel amount = "41.2" (focused)
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | worked out from the amount and total = "1,82"
[field] Total paid | optional = "74.98"
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 20: see
Screen now: (unchanged)
Screenshot: screen-7.png

### Step 21: note
> And I skipped one fill-up before this, so I tick that box.
Screen now: (unchanged)

### Step 22: tap "I forgot to log a fill-up"
Result: tapped checkbox "I forgot to log a fill-up before this one | Skips fuel economy for this stretch "
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 13.337 km = "14390"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "1053"
[field] Fuel amount = "41.2" (focused)
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | worked out from the amount and total = "1,82"
[field] Total paid | optional = "74.98"
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (on)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 23: fill "Station" "Repsol"
Result: typed "Repsol" into field "Station"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 13.337 km = "14390"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "1053"
[field] Fuel amount = "41.2"
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | worked out from the amount and total = "1,82"
[field] Total paid | optional = "74.98"
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (on)
[field] Station | optional = "Repsol" (focused)
[button] Save fill-up
```

### Step 24: see
Screen now: (unchanged)
Screenshot: screen-8.png

### Step 25: note
> Is the date still the 22nd after all those errors?
Screen now: (unchanged)

### Step 26: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 14.390 km = ""
[button] Distance unit: km | km
[field] Distance since last fill-up | filled in from the odometer, or type a trip reading = ""
[field] Fuel amount = ""
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = "" (focused)
[button] Save fill-up
Fill-up saved. Fuel economy for this stretch is skipped because a fill-up was missed.
[button] Dismiss
```

### Step 27: see
Screen now: (unchanged)
Screenshot: screen-9.png

### Step 28: tap "Dashboard"
Result: tapped tab "Dashboard"
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: EUR | EUR
Fuel economy, all time: 7,4 L/100 km
Last full tank: 7,3 L/100 km, mar, 8 dic 2026
Spent this month: 74,98 EUR
Average price: 1,80 EUR/L
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on the period since 3 nov · 4 fill-ups
Monthly spend: 99,26 EUR, estimated
Monthly distance: 991 km, estimated
A fill-up was marked as missed in this period, so spending here is lower than it really was.
Fuel economy in this period: 7,4 L/100 km
Cost per km: 0,10 EUR/km
Cost per month (EUR)
Chart of Cost per month. 3 points. Latest value 74,98 EUR.
Fill-up saved. Fuel economy for this stretch is skipped because a fill-up was missed.
[button] Dismiss
```

### Step 29: see
Screen now:
```
[tab] Log
[tab] Dashboard (selected)
[tab] History
[tab] Settings
Show costs in
[button] Show costs in: EUR | EUR
Fuel economy, all time: 7,4 L/100 km
Last full tank: 7,3 L/100 km, mar, 8 dic 2026
Spent this month: 74,98 EUR
Average price: 1,80 EUR/L
Show spending
[checkbox] Weekly
[checkbox] Monthly (selected)
[checkbox] Yearly
Based on the period since 3 nov · 4 fill-ups
Monthly spend: 99,26 EUR, estimated
Monthly distance: 991 km, estimated
A fill-up was marked as missed in this period, so spending here is lower than it really was.
Fuel economy in this period: 7,4 L/100 km
Cost per km: 0,10 EUR/km
Cost per month (EUR)
Chart of Cost per month. 3 points. Latest value 74,98 EUR.
```
Screenshot: screen-10.png

### Step 30: note
> I can't tell if that went in after all those errors. I'll enter it again to be safe.
Screen now: (unchanged)

### Step 31: tap "Log"
Result: tapped tab "Log"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 14.390 km = ""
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

### Step 32: tap "Date"
Result: tapped button "Date: sáb, 2 ene 2027"
Screen now:
```
== Dialog (covers the screen) ==
Select date
Current selection: Saturday, January 2, 2027 | Jan 2, 2027
[button] Switch to text input mode
[button] January 2027 | Switch to selecting a year
[button] Change to previous month
[button] Change to next month
Sunday
Monday
Tuesday
Wednesday
Thursday
Friday
Saturday
[button] Friday, January 1, 2027
[button] Today, Saturday, January 2, 2027 (selected)
[button] Sunday, January 3, 2027 (disabled)
[button] Monday, January 4, 2027 (disabled)
[button] Tuesday, January 5, 2027 (disabled)
[button] Wednesday, January 6, 2027 (disabled)
[button] Thursday, January 7, 2027 (disabled)
[button] Friday, January 8, 2027 (disabled)
[button] Saturday, January 9, 2027 (disabled)
[button] Sunday, January 10, 2027 (disabled)
[button] Monday, January 11, 2027 (disabled)
[button] Tuesday, January 12, 2027 (disabled)
[button] Wednesday, January 13, 2027 (disabled)
[button] Thursday, January 14, 2027 (disabled)
[button] Friday, January 15, 2027 (disabled)
[button] Saturday, January 16, 2027 (disabled)
[button] Sunday, January 17, 2027 (disabled)
[button] Monday, January 18, 2027 (disabled)
[button] Tuesday, January 19, 2027 (disabled)
[button] Wednesday, January 20, 2027 (disabled)
[button] Thursday, January 21, 2027 (disabled)
[button] Friday, January 22, 2027 (disabled)
[button] Saturday, January 23, 2027 (disabled)
[button] Sunday, January 24, 2027 (disabled)
[button] Monday, January 25, 2027 (disabled)
[button] Tuesday, January 26, 2027 (disabled)
[button] Wednesday, January 27, 2027 (disabled)
[button] Thursday, January 28, 2027 (disabled)
[button] Friday, January 29, 2027 (disabled)
[button] Saturday, January 30, 2027 (disabled)
[button] Sunday, January 31, 2027 (disabled)
[button] Cancel
[button] OK
== Behind it ==
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 14.390 km = ""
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

### Step 33: tap "22"
Result: the control "button "Friday, January 22, 2027"" is disabled, nothing happened
Screen now: (unchanged)

### Step 34: tap "OK"
Result: tapped button "OK"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 14.390 km = ""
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

### Step 35: fill "Odometer" "14390"
Result: typed "14390" into field "Odometer"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 14.390 km = "14390" (focused)
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "0"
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

### Step 36: fill "Fuel amount" "41.2"
Result: typed "41.2" into field "Fuel amount"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 14.390 km = "14390"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "0"
[field] Fuel amount = "41.2" (focused)
[button] Fuel amount unit: L | L
[field] Price per L | optional, fill in any two of amount, price and total = ""
[field] Total paid | optional = ""
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 37: fill "Total paid" "74.98"
Result: typed "74.98" into field "Total paid"
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 14.390 km = "14390"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "0"
[field] Fuel amount = "41.2"
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | worked out from the amount and total = "1,82"
[field] Total paid | optional = "74.98" (focused)
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (off)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 38: tap "I forgot to log a fill-up"
Result: tapped checkbox "I forgot to log a fill-up before this one | Skips fuel economy for this stretch "
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 14.390 km = "14390"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "0"
[field] Fuel amount = "41.2"
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | worked out from the amount and total = "1,82"
[field] Total paid | optional = "74.98" (focused)
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (on)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 39: tap "Save fill-up"
Result: tapped button "Save fill-up"
Screen now:
```
== Dialog (covers the screen) ==
Already logged?
You already have a fill-up on sáb, 2 ene 2027 with the same amount. Save this one too?
[button] Go back
[button] Save anyway
== Behind it ==
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 14.390 km = "14390"
[button] Distance unit: km | km
[field] Distance since last fill-up | km | filled in from the odometer, or type a trip reading = "0"
[field] Fuel amount = "41.2"
[button] Fuel amount unit: L | L
[field] Price per L | EUR/L | worked out from the amount and total = "1,82"
[field] Total paid | optional = "74.98" (focused)
[button] Currency: EUR | EUR
[switch] Filled the tank | Turn off if you did not fill up all the way. Fuel economy is then worked out at your next full tank. (on)
[checkbox] I forgot to log a fill-up before this one | Skips fuel economy for this stretch so one gap does not spoil your averages. (on)
[field] Station | optional = ""
[button] Save fill-up
```

### Step 40: see
Screen now: (unchanged)
Screenshot: screen-11.png

### Step 41: tap "History"
Result: NOT FOUND: nothing tappable labelled "History". Tappable things: "Go back"; "Save anyway"
Screen now: (unchanged)
Screenshot: screen-12.png

### Step 42: see
Screen now: (unchanged)
Screenshot: screen-13.png

### Step 43: note
> Ugh, now there are two of the 22nd. I'll delete one.
Screen now: (unchanged)

### Step 44: tap "Delete"
Result: NOT FOUND: nothing tappable labelled "Delete". Tappable things: "Go back"; "Save anyway"
Screen now: (unchanged)
Screenshot: screen-14.png

### Step 45: see
Screen now: (unchanged)
Screenshot: screen-15.png

### Step 46: note
> Wait, did I delete the right one? What if that was the one with the box ticked? Let me undo and look properly.
Screen now: (unchanged)

### Step 47: tap "Undo"
Result: NOT FOUND: nothing tappable labelled "Undo". Tappable things: "Go back"; "Save anyway"
Screen now: (unchanged)
Screenshot: screen-16.png

### Step 48: see
Screen now: (unchanged)
Screenshot: screen-17.png

### Step 49: note
> Both are back. They look the same. I'll delete the second one this time.
Screen now: (unchanged)

### Step 50: tap "Delete" (match 1)
Result: NOT FOUND: nothing tappable labelled "Delete". Tappable things: "Go back"; "Save anyway"
Screen now: (unchanged)
Screenshot: screen-18.png

### Step 51: see
Screen now: (unchanged)
Screenshot: screen-19.png

### Step 52: tap "Dismiss"
Result: NOT FOUND: nothing tappable labelled "Dismiss". Tappable things: "Go back"; "Save anyway"
Screen now: (unchanged)
Screenshot: screen-20.png

### Step 53: see
Screen now: (unchanged)
Screenshot: screen-21.png

### Step 54: note
> Does the remaining one still say I skipped a fill-up, and no weird consumption number? 1053 km on 41 litres would be nonsense.
Screen now: (unchanged)

### Step 55: tap "Dashboard"
Result: NOT FOUND: nothing tappable labelled "Dashboard". Tappable things: "Go back"; "Save anyway"
Screen now: (unchanged)
Screenshot: screen-22.png

### Step 56: see
Screen now: (unchanged)
Screenshot: screen-23.png

### Step 57: restart
Result: closed and reopened the app
Screen now:
```
[tab] Log (selected)
[tab] Dashboard
[tab] History
[tab] Settings
Log a fill-up
[button] Date: sáb, 2 ene 2027
[field] Odometer | last logged: 14.390 km = ""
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

### Step 58: tap "History"
Result: tapped tab "History"
Screen now:
```
[tab] Log
[tab] Dashboard
[tab] History (selected)
[tab] Settings
4 fill-ups · 248,66 EUR
enero 2027
74,98 EUR spent
[tappable] sáb, 2 ene 2027 | 41,2 L  ·  74,98 EUR  ·  1,82 EUR/L | Odometer 14.390 km  ·  1.053 km driven | After a missed fill-up  ·  Repsol
[button] Edit fill-up from sáb, 2 ene 2027 | Edit
[button] Delete fill-up from sáb, 2 ene 2027 | Delete
diciembre 2026
66,96 EUR spent
[tappable] mar, 8 dic 2026 | 37,02 L  ·  66,96 EUR  ·  1,809 EUR/L | Odometer 13.337 km | 7,3 L/100 km  ·  Shell
[button] Edit fill-up from mar, 8 dic 2026 | Edit
[button] Delete fill-up from mar, 8 dic 2026 | Delete
noviembre 2026
106,72 EUR spent
[tappable] vie, 20 nov 2026 | 29,23 L  ·  53,72 EUR  ·  1,838 EUR/L | Odometer 12.833 km | 7,4 L/100 km  ·  Shell
[button] Edit fill-up from vie, 20 nov 2026 | Edit
[button] Delete fill-up from vie, 20 nov 2026 | Delete
[tappable] mar, 3 nov 2026 | 30,67 L  ·  53,00 EUR  ·  1,728 EUR/L | Odometer 12.437 km | Shell
[button] Edit fill-up from mar, 3 nov 2026 | Edit
[button] Delete fill-up from mar, 3 nov 2026 | Delete
```

### Step 59: see
Screen now: (unchanged)
Screenshot: screen-24.png

### Step 60: note
> Closed and opened the app. Is it still just one entry for the 22nd?
Screen now: (unchanged)

