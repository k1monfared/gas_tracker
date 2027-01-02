# Feedback: p02-darnell (round 3)

**Who I am:** Darnell, 41, an electrician in Ohio. I drive an F-150, use miles, US gallons and dollars, and think in mpg. I just installed the app and I have no patience for setup.

**What I set out to do:** same as the last two times. Get through first launch without reading anything (S1.1), log today's fill-up at the Speedway (87,412 mi, 19.842 gal, $59.33) (S1.2), see that it saved (S1.9), see what the dashboard says with only one fill-up (S2.5), then back-fill Monday the 21st's receipt (87,061 mi, 21.317 gal, $65.23) so I get mpg right away (S2.1).

## What happened

Every step in my script worked as written again. No label tripped me up and nothing new popped up that I had to deal with.

**1. First launch (S1.1): succeeded.**
- Step 0 / screen-1: "Welcome to Gas Tracker" with mi, gal (US), USD and mpg (US) already picked. One tap on "Save and start" (step 4) and I was on the form (screen-2).
- New thing I noticed right away: the second tab now reads "Dashboarc". The "d" is cut off, on every screen (screen-1 through screen-16). Last round it said "Dashboard" in full. I can still tell what it is, but it looks broken.

**2. Logging today's fill-up (S1.2): succeeded.**
- Steps 7 to 9 / screen-3: odometer 87412, fuel 19.842, total 59.33. "Price per gal" filled itself in as "2.99 USD/gal", "worked out from the amount and total". 59.33 / 19.842 = 2.990. Correct.
- "Save fill-up" is still pinned at the bottom. Good.

**3. Seeing it saved (S1.9): succeeded for the first fill-up, still weak for the second.**
- Step 12 / screen-4: "First fill-up saved. Fuel economy shows up after your next full tank." And the message now sits above the "Save fill-up" button instead of on top of it. I can see both. That's what I asked for.
- The odometer hint switched to "last logged: 87,412 mi". Right number.
- Step 34 / screen-11: after back-filling the 21st it still only says "Fill-up saved." That's the save that gave me my first mpg, and it doesn't tell me.

**4. Dashboard with one fill-up (S2.5): succeeded.**
- Step 15 / screen-5: "Not enough data yet" on the mpg, last tank, distance, period mpg and cost per mi tiles, plus "Fuel economy shows up after two full tanks with odometer readings." Clear.
- "Based on today · 1 fill-up", "Spent this month 59.33 USD", "Average price 2.99 USD/gal". All correct.
- Step 18 / screen-6: the mpg chart still says "No distance data".
- Same screen: the price chart has one dot and its axis says "3.0". I paid 2.99. The cost chart next to it says "59" for $59.33, which is fine for a chart, but "3.0" reads like I paid three bucks.

**5. History with one fill-up: succeeded.**
- Step 20 / screen-7: "1 fill-up · 59.33 USD", entry shows "19.842 gal · 59.33 USD · 2.99 USD/gal", "Odometer 87,412 mi". Exactly what I typed.

**6. Back-dating the earlier fill-up and getting mpg (S2.1): succeeded, every number checks out.**
- Steps 24 to 27 (screen-8, screen-9): tapped the date, picked 21, OK. The button shows "Date: Mon, Dec 21, 2026".
- Steps 29 to 31 / screen-10: price filled in as 3.06 (65.23 / 21.317 = 3.060). Correct.
- Step 34: no complaint about 87,061 being lower than 87,412. Right, it's an older date. After the save the form went back to today, "Thu, Dec 31, 2026", which is what I'd want next time.
- Step 37 / screen-12, my checks:
  - "Fuel economy, all time 17.7 mpg (US)" and "Last full tank 17.7 mpg (US), Thu, Dec 31, 2026". 87,412 - 87,061 = 351 mi, 351 / 19.842 = 17.69. Correct.
  - "Spent this month 124.56 USD" = 59.33 + 65.23. Correct.
  - "Average price 3.026 USD/gal" = 124.56 / (19.842 + 21.317 = 41.159) = 3.026. Correct.
  - "Monthly spend 180.59 USD", "Projected from your recent fill-ups". $59.33 over the 10 days between fill-ups, times about 30.4 days = $180. Correct.
  - "Monthly distance 1,068 mi" = 351 mi over 10 days, times about 30.4. Correct.
  - "Cost per mi 0.169 USD/mi" = 59.33 / 351 = 0.169. And 180.59 / 1,068 = 0.169. The tiles agree.
  - "Fuel economy in this period 17.7 mpg (US)". Correct.
  - But the line above those tiles now reads "Based on since 21 Dec · 2 fill-ups". "Based on since" isn't English. Last round it said "Based on last 11 days", which at least read right.
- Steps 39 to 42 / screen-13, screen-14:
  - Cost chart axis "125" (for 124.56) and mpg chart axis "17.7". Much better than last round's "124.560" and "17.690".
  - Price chart still reads "3.060 / 3.025 / 2.990", and "3.060" and "2.990" still run right into the chart's left line. Points are in the right places: 21 Dec high, 31 Dec low.
  - Dates on the charts still say "21 Dec" / "31 Dec". The rest of the app says "Dec 21" / "Dec 31". At least the labels now sit right under their dots.
- Step 43 / screen-15: History shows both, newest first: "19.842 gal · 59.33 USD · 2.99 USD/gal", "Odometer 87,412 mi", "17.7 mpg (US)" on today's, and "21.317 gal · 65.23 USD · 3.06 USD/gal", "Odometer 87,061 mi" on Monday's. "2 fill-ups · 124.56 USD". Exactly what I typed.
- Step 36: right after I switched to the Dashboard, "Fill-up saved." and "Dismiss" were still there. Gone by step 37 (screen-12).

**7. Settings (step 46 / screen-16):** mi, gal (US), mpg (US), USD, as I set them. Nothing to fix for me.

## Where I got stuck or confused

I didn't get stuck anywhere. Small things:

- "Dashboarc" on the tab bar, every screen.
- "Based on since 21 Dec · 2 fill-ups" (screen-12).
- "Fill-up saved." after the back-dated entry (step 34), with no word that today's tank now has 17.7 mpg.
- "3.0" on the one-dot price chart when I paid 2.99 (screen-6).
- "3.060 / 3.025 / 2.990" on the price chart, touching the axis line (screen-13).
- "21 Dec" / "31 Dec" on the charts.
- "No distance data" on the empty mpg chart (screen-6).

## What I liked

- Setup is one tap with US units already picked.
- The save message no longer hides the save button. Fixed exactly how I asked.
- The cost and mpg charts now use sensible numbers: "125", "17.7".
- Price per gallon works itself out, and it's right.
- Back-dating just works, no false odometer error, and mpg shows up right away.
- Every number on the dashboard and in History checks out against my own math. Three rounds now and nothing is wrong with the numbers themselves.

## Round 2 issues: fixed or not

1. **Save message after a back-dated fill-up doesn't mention the new mpg: not fixed.** Step 34 / screen-11 still says only "Fill-up saved."
2. **Save message bar covers the pinned "Save fill-up" button: fixed.** Step 12 / screen-4 and step 34 / screen-11: the message sits above the button and both are visible.
3. **Chart axis labels with 3 decimals ("124.560", "17.690", "3.060"): partly fixed.** Steps 40 and 42 / screen-13: cost chart now "125", mpg chart "17.7". Price chart still "3.060 / 3.025 / 2.990", and the labels still run into the axis line.
4. **Chart dates "21 Dec" / "31 Dec" instead of "Dec 21": not fixed.** Screen-6 and screen-13 still say "31 Dec" and "21 Dec". The same format has now spread to the dashboard text ("since 21 Dec", screen-12).
5. **Empty mpg chart says "No distance data": not fixed.** Step 18 / screen-6.
6. **"Fill-up saved." bar still on the Dashboard right after switching tabs: not fixed.** Step 36 shows "Fill-up saved." and "Dismiss" on the Dashboard; gone by step 37.
7. **Spoken tile text differs from screen ("not available yet" vs "Not enough data yet"): not fixed.** Step 15 reads "Fuel economy, all time: not available yet" while screen-5 shows "Not enough data yet". Same kind of mismatch at step 36: "Monthly spend: 180.59 USD, estimated" is read out, but the tile says "Projected from your recent fill-ups" (screen-12).

## What I'd change

1. When a save gives me an mpg, even a back-dated one, say so: "Saved. Your Dec 31 tank: 17.7 mpg."
2. Fix the tab so it says "Dashboard" in full again.
3. Fix "Based on since 21 Dec". "Since Dec 21 · 2 fill-ups" would do.
4. Price chart: two decimals, like the pump ("3.06", "2.99"), labels clear of the line, and don't show "3.0" when I paid 2.99.
5. Use "Dec 21" on the charts and everywhere else, same as History.
6. Swap "No distance data" for something like "Log one more full tank to see this".
7. Clear the "Fill-up saved." bar as soon as I leave the Log tab.
8. Make what the phone reads out match what's on screen.

```json
[
  {"title": "Save message after a back-dated fill-up still doesn't mention the newly available mpg", "where": "Log, save confirmation", "steps": [34, 35], "severity": 2, "kind": "missing", "suggestion": "When a save makes any tank's fuel economy available, say so: 'Saved. Your Dec 31 tank: 17.7 mpg.'"},
  {"title": "Dashboard tab label is cut off: 'Dashboarc'", "where": "Tab bar, every screen", "steps": [2, 5, 10, 13, 16, 19, 21, 35, 37, 40, 44, 47], "severity": 2, "kind": "visual", "suggestion": "Give the tab enough width or a smaller font so 'Dashboard' shows in full, as it did last round."},
  {"title": "Period line reads 'Based on since 21 Dec · 2 fill-ups'", "where": "Dashboard, Show spending section", "steps": [36, 37], "severity": 1, "kind": "wording", "suggestion": "Drop 'Based on' when the period starts with 'since', and use the phone's date format: 'Since Dec 21 · 2 fill-ups'."},
  {"title": "Price chart axis still shows 3 decimals ('3.060 / 3.025 / 2.990') and the labels touch the axis line", "where": "Dashboard, Price per gal chart", "steps": [39, 40, 42], "severity": 1, "kind": "visual", "suggestion": "Show prices to 2 decimals like the pump and the tiles ('3.06', '2.99'), and leave a gap between the labels and the axis line."},
  {"title": "One-point price chart labels the axis '3.0' for a 2.99 USD/gal fill-up", "where": "Dashboard, Price per gal chart with one fill-up", "steps": [18, 19], "severity": 1, "kind": "data", "suggestion": "With a single value, label it with the real price ('2.99'), not a rounded one."},
  {"title": "Chart dates use '21 Dec' / '31 Dec' while the rest of the app uses 'Dec 21'", "where": "Dashboard, Fuel economy per tank and Price per gal charts", "steps": [18, 19, 39, 40, 42], "severity": 1, "kind": "wording", "suggestion": "Use the phone's date format (en-US: 'Dec 21') on chart axes, matching the tiles and History."},
  {"title": "Empty mpg chart still says 'No distance data'", "where": "Dashboard, Fuel economy per tank chart", "steps": [18, 19], "severity": 1, "kind": "wording", "suggestion": "Match the tiles: 'Log one more full tank to see this'."},
  {"title": "'Fill-up saved.' bar still shows on the Dashboard right after switching tabs", "where": "Dashboard", "steps": [36], "severity": 1, "kind": "visual", "suggestion": "Dismiss the save message when the person leaves the Log tab."},
  {"title": "Spoken tile text differs from what's on screen: 'not available yet' vs 'Not enough data yet', 'estimated' vs 'Projected from your recent fill-ups'", "where": "Dashboard tiles", "steps": [15, 16, 18, 36, 37], "severity": 1, "kind": "accessibility", "suggestion": "Use the same words for the screen reader as on screen."}
]
```
