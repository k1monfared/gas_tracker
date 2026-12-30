# What people need from Gas Tracker

Gas Tracker is a private, offline fuel log for one car. This page lists the jobs people hire it for, the scenarios the app has to get right, and what "done" means for each. The simulated-user rounds in `sim/` were planned from this list, and every round's findings are checked against it.

## Who uses it

| Person | Car and habits | What they care about |
| --- | --- | --- |
| Daily commuter | Fills up weekly at the same two stations, logs at the pump | Logging in seconds, monthly spend |
| Budget watcher | Tops up with a fixed amount ("$30 of gas") when money is tight | Partial fills that do not wreck the numbers, cost per month |
| Economy enthusiast | Tracks every fill to the litre, compares seasons and tyres | Accurate consumption, trend over time, notes |
| US driver | Miles, US gallons, dollars | mpg everywhere, no km or litres leaking into the screens |
| UK driver | Pays in litres, thinks in miles and imperial mpg | Mixed units handled correctly |
| Traveller | Crosses borders, pays in other currencies | Costs converted to the home currency, clear when a rate is missing |
| Forgetful logger | Sometimes forgets to log a fill-up, or logs it days later | A way to say "I missed one" and back-dated entries |
| Careful switcher | Moving phones, or keeping a spreadsheet | Backup, restore without surprises, spreadsheet export |
| Accessibility user | Large text, screen reader, dark mode | Everything reachable and readable |

## Jobs and scenarios

### 1. Log a fill-up at the pump

- S1.1 First launch: pick units and currency once, then log the first fill-up without reading instructions.
- S1.2 Typical fill-up: odometer, litres (or gallons), total price. Date defaults to today.
- S1.3 The pump shows price per litre and the total, not the litres: enter any two of amount, price per unit and total, and the app fills in the third.
- S1.4 Partial fill: "I did not fill the tank". The fuel still counts toward spend, and consumption is computed at the next full tank.
- S1.5 Missed fill-up: "I forgot to log the previous one". Consumption for that stretch is skipped instead of showing an impossible value.
- S1.6 Logging later: pick a past date; the odometer check uses the right previous reading.
- S1.7 Trip distance instead of odometer (cars without a reliable odometer reading, or trip meter users).
- S1.8 Mistakes are caught before saving: odometer lower than the previous one, empty amount, impossible numbers.
- S1.9 After saving, the person sees that it worked and what this tank came to.

Done when a returning user can log a full fill-up in under 30 seconds with no errors, and a partial or missed fill-up never produces a misleading consumption figure.

### 2. Understand fuel economy and spending

- S2.1 See current consumption in the unit they chose (L/100 km, km/L, US mpg or UK mpg).
- S2.2 See spend for this month and a typical month, and for the past year.
- S2.3 See how consumption and price per unit changed over time.
- S2.4 Distances, prices per unit and cost per distance use the person's own units.
- S2.5 With little or no history, the dashboard says what it needs instead of showing dashes.

Done when every number on the dashboard is in the person's units and can be explained in one sentence.

### 3. Review and correct history

- S3.1 Scan past fill-ups with the key facts: date, amount, cost, price per unit, consumption for full tanks.
- S3.2 Fix a typo in an old entry.
- S3.3 Delete a duplicate, and undo a delete made by mistake.
- S3.4 See partial and missed fill-ups marked as such.
- S3.5 Add a short note (tyres, road trip, winter fuel).

### 4. Keep data safe and portable

- S4.1 Export a backup and restore it on another phone.
- S4.2 Import never silently replaces existing history; the person confirms and sees what will change.
- S4.3 A damaged or wrong file is reported as a failure, never as success.
- S4.4 Export a spreadsheet-friendly CSV.

### 5. Travel and currencies

- S5.1 Log a fill-up paid in another currency; spend is shown in the home currency.
- S5.2 Without internet, the app says which costs could not be converted and keeps the rest.
- S5.3 Change the home currency later and see consistent totals.

### 6. Accessibility and comfort

- S6.1 Large text: nothing cut off, every control reachable.
- S6.2 Screen reader: every control and number has a meaningful label.
- S6.3 Dark mode: charts and text readable.

## Out of scope for now

- Several cars. The data model is built around one car; adding vehicles is a separate project.
- Reading numbers from photos is kept but marked experimental: on-device OCR accuracy is too low to rely on (see `readme.log`).
- Cloud sync and accounts. The app stays offline and private.
