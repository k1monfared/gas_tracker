# Feedback: p02-darnell (round 2)

**Who I am:** Darnell, 41, an electrician in Ohio. I drive an F-150, use miles, US gallons and dollars, and think in mpg. I just installed the app and I have no patience for setup.

**What I set out to do:** same as last time. Get through first launch without reading anything (S1.1), log today's fill-up at the Speedway (87,412 mi, 19.842 gal, $59.33) (S1.2), see that it saved (S1.9), see what the dashboard says with only one fill-up (S2.5), then back-fill Monday the 21st's receipt (87,061 mi, 21.317 gal, $65.23) so I get mpg right away (S2.1).

## What happened

Every step in my script worked as written this time. No label had changed in a way that tripped me up, and no new warning or dialog popped up, so I didn't have to guess at anything.

**1. First launch (S1.1): succeeded.**
- Step 0 / screen-1: "Welcome to Gas Tracker" already had mi, gal (US), USD and mpg (US). One tap on "Save and start" (step 4) and I was on the form (screen-2). Still the best part of the app.

**2. Logging today's fill-up (S1.2): succeeded.**
- Steps 7 to 9 / screen-3: odometer, gallons, total. "Price per gal" filled itself in as "2.99 USD/gal", "worked out from the amount and total". Correct: 59.33 / 19.842 = 2.990.
- "Save fill-up" is now a big button pinned to the bottom of the screen (screen-1, screen-2, screen-3). I didn't have to scroll for it. That's what I asked for.

**3. Seeing it saved (S1.9): succeeded for the first fill-up, still weak for the second.**
- Step 12 / screen-4: "First fill-up saved. Fuel economy shows up after your next full tank." Clear. The odometer hint switched to "last logged: 87,412 mi", which is a nice touch.
- The message bar sits right on top of the "Save fill-up" button (screen-4, and again in screen-11). It goes away, but while it's up I can't see the main button.
- Step 34 / screen-11: after back-filling the 21st it still only says "Fill-up saved." That save is the one that gave me my first mpg, and it didn't say so.

**4. Dashboard with one fill-up (S2.5): succeeded.**
- Step 15 / screen-5: the tiles now say "Not enough data yet" instead of a bare dash, for Fuel economy, Last full tank, Distance in view, Fuel economy in this period and Cost per mi. Plus "Fuel economy shows up after two full tanks with odometer readings." I know exactly where I stand.
- "Based on today · 1 fill-up" reads right now. "Spent this month 59.33 USD" and "Average price 2.99 USD/gal" are correct.
- Step 18 / screen-6: the mpg chart still just says "No distance data". The tiles above it got friendly wording; this one didn't.

**5. History with one fill-up: succeeded.**
- Step 20 / screen-7: "1 fill-up · 59.33 USD", and the entry shows "19.842 gal", exactly what I typed.

**6. Back-dating the earlier fill-up and getting mpg (S2.1): succeeded, and this time every number checks out.**
- Steps 24 to 27 (screen-8, screen-9): tapped the date, picked 21, OK. The date button shows "Mon, Dec 21, 2026".
- Steps 29 to 31 / screen-10: price filled in as 3.06 (65.23 / 21.317 = 3.060). Correct.
- Step 34: no complaint about 87,061 being lower than 87,412. Good, it's an older date.
- Step 36 / screen-12, my checks:
  - "Fuel economy, all time 17.7 mpg (US)" and "Last full tank 17.7 mpg (US), Thu, Dec 31, 2026". 87,412 - 87,061 = 351 mi, 351 / 19.842 = 17.69. Correct.
  - "Spent this month 124.56 USD" = 59.33 + 65.23. Correct.
  - "Average price 3.026 USD/gal" = 124.56 / 41.159. Correct.
  - "Monthly spend 180.59 USD", "Projected from your recent fill-ups". 59.33 over the 10 days between fill-ups is about $180 a month. That's the number I worked out by hand last time. Fixed.
  - "Monthly distance 1,068 mi" = 351 mi over 10 days, times about 30.4. Correct.
  - "Cost per mi 0.169 USD/mi" = 59.33 / 351. And 180.59 / 1,068 = 0.169 too, so the tiles finally agree with each other.
- Steps 39 to 42 / screen-13, screen-14: the price chart's axis reads "3.060 / 3.025 / 2.990", with the points on 21 Dec at the top and 31 Dec at the bottom. No more duplicate "3.0". But every chart now uses three decimals: "124.560" on the cost chart, "17.690" on the mpg chart. I don't pay $124.560 for anything, and my mpg is 17.7 everywhere else. The "124.560" label also runs into the chart's left line.
- The chart dates read "21 Dec" and "31 Dec", but everywhere else the app says "Dec 21" and "Dec 31". Small, but it looks like a different app wrote the charts.
- Step 43 / screen-15: History shows both, newest first: "19.842 gal · 59.33 USD · 2.99 USD/gal", "17.7 mpg (US)" on today's, and "21.317 gal · 65.23 USD · 3.06 USD/gal" on Monday's. Exactly what I typed.
- Step 36: right after I switched to the Dashboard, the "Fill-up saved." bar was still there. It was gone by the time I looked (step 37, screen-12), so it's minor.

**7. Settings (step 46 / screen-16):** units and currency are as I set them. Nothing to fix for me.

## Round 1 issues: fixed or not

1. **Monthly spend projection nearly double (344.66 USD): fixed.** Step 36 / screen-12 shows "Monthly spend 180.59 USD" and "Monthly distance 1,068 mi". 180.59 / 1,068 = 0.169, which matches "Cost per mi 0.169 USD/mi".
2. **Save message after a back-dated fill-up doesn't mention the new mpg: not fixed.** Step 34 / screen-11 still says only "Fill-up saved."
3. **First-run dashboard tiles show bare "-": fixed.** Step 15 / screen-5: every tile says "Not enough data yet". The mpg chart's "No distance data" (step 18 / screen-6) is unchanged, though.
4. **Price chart axis "3.1 / 3.0 / 3.0": fixed.** Steps 39 to 42 / screen-13: "3.060 / 3.025 / 2.990", no duplicates. It went one decimal too far the other way (see new issues).
5. **Gallons rounded to 2 decimals in History: fixed.** Steps 20 and 43 / screen-7, screen-15: "19.842 gal", "21.317 gal".
6. **"1 fill-ups" and "Based on last 1 days": fixed.** Step 20 / screen-7: "1 fill-up · 59.33 USD". Step 15 / screen-5: "Based on today · 1 fill-up".
7. **Save button below the fold: fixed.** Screen-1 to screen-3 and screen-9, screen-10: "Save fill-up" is pinned at the bottom. New side effect: the save message covers it (screen-4, screen-11).
8. **"Fill-up saved." bar stays after switching to the Dashboard: not fixed.** Step 36 still shows "Fill-up saved." and "Dismiss" on the Dashboard. It had cleared by step 37, so it's shorter-lived than before.

## Where I got stuck or confused

I didn't get stuck anywhere this time. Small things:

- "Fill-up saved." after the back-dated entry (step 34). It doesn't say that today's tank now has 17.7 mpg.
- The save message bar covering "Save fill-up" (screen-4, screen-11).
- Chart labels "124.560", "17.690", "3.060" (screen-13).
- "21 Dec" / "31 Dec" on the charts against "Dec 21, 2026" everywhere else.
- "No distance data" on the empty mpg chart (screen-6).

## What I liked

- Setup is still one tap, with US units already picked.
- The save button is always there at the bottom. That's a real difference at the pump.
- Price per gallon works itself out.
- Back-dating still just works, with no false odometer error, and mpg shows up right away.
- All the dashboard numbers now check out against my own math, including the monthly projection. That was my big complaint and it's fixed.
- "Not enough data yet" instead of dashes. History shows gallons the way the pump does.

## What I'd change

1. When a save gives me an mpg, even a back-dated one, say it: "Saved. Your Dec 31 tank: 17.7 mpg."
2. Don't let the save message sit on top of the "Save fill-up" button. Put it above the button.
3. Chart labels: money to 2 decimals (124.56), mpg to 1 (17.7), price to 2 or 3 but not "3.060". Keep the labels off the axis line.
4. Use "Dec 21" on the charts, same as the rest of the app.
5. Swap "No distance data" on the empty mpg chart for something like "Log one more full tank to see this".
6. Clear the "Fill-up saved." bar as soon as I leave the Log tab.

```json
[
  {"title": "Save message after a back-dated fill-up still doesn't mention the newly available mpg", "where": "Log, save confirmation", "steps": [34, 35], "severity": 2, "kind": "missing", "suggestion": "When a save makes any tank's fuel economy available, say so: 'Saved. Your Dec 31 tank: 17.7 mpg.'"},
  {"title": "Save message bar covers the pinned 'Save fill-up' button", "where": "Log, save confirmation", "steps": [12, 13, 34, 35], "severity": 1, "kind": "visual", "suggestion": "Show the message above the pinned save button, or make room for it, so the main button stays visible."},
  {"title": "Chart axis labels show 3 decimals: '124.560' USD, '17.690' mpg, '3.060' USD/gal", "where": "Dashboard charts", "steps": [36, 37, 39, 40, 42], "severity": 1, "kind": "visual", "suggestion": "Format axis labels like the tiles: money to 2 decimals, mpg to 1, price to 2 (or 3 only when needed). Keep the label from running into the axis line ('124.560' overlaps it)."},
  {"title": "Chart dates use '21 Dec' / '31 Dec' while the rest of the app uses 'Dec 21'", "where": "Dashboard, Fuel economy per tank and Price per gal charts", "steps": [39, 40, 42], "severity": 1, "kind": "wording", "suggestion": "Use the phone's date format (en-US: 'Dec 21') on chart axes, matching the tiles and History."},
  {"title": "Empty mpg chart still says 'No distance data'", "where": "Dashboard, Fuel economy per tank chart", "steps": [18, 19], "severity": 1, "kind": "wording", "suggestion": "Match the tiles: 'Log one more full tank to see this'."},
  {"title": "'Fill-up saved.' bar still shows on the Dashboard right after switching tabs", "where": "Dashboard", "steps": [36], "severity": 1, "kind": "visual", "suggestion": "Dismiss the save message when the person leaves the Log tab."},
  {"title": "Spoken tile text differs from what's on screen: 'not available yet' vs 'Not enough data yet'", "where": "Dashboard, one fill-up", "steps": [15, 16, 18], "severity": 1, "kind": "accessibility", "suggestion": "Use the same words for the screen reader as on screen, so people helping each other aren't reading different text."}
]
```
