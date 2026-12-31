# Feedback: p02-darnell (round 1)

**Who I am:** Darnell, 41, an electrician in Ohio. I drive an F-150, use miles, US gallons and dollars, and think in mpg. I just installed the app and I have no patience for setup.

**What I set out to do:** get through first launch without reading anything (S1.1), log today's fill-up at the Speedway (87,412 mi, 19.842 gal, $59.33) (S1.2), see that it saved (S1.9), see what the dashboard says with only one fill-up (S2.5), then back-fill Monday the 21st's receipt (87,061 mi, 21.317 gal, $65.23) so I get mpg right away (S2.1).

## What happened

**1. First launch (S1.1): succeeded.**
- Step 0 / screen-1: the "Welcome to Gas Tracker" card already had mi, gal, USD and mpg (US) picked. That's exactly what I use. One tap on "Save and start" (step 4) and I was on the form (screen-2). That's how setup should be.

**2. Logging today's fill-up (S1.2): succeeded.**
- Steps 7 to 9 / screen-3: I typed the odometer, gallons and total, and "Price per gal" filled itself in as 2.99 USD/gal. That's correct (59.33 / 19.842 = 2.990) and matches the sign.
- "Save fill-up" (step 12) wasn't on screen in screen-3. The rig found it, and I'd have found it by scrolling, but I shouldn't have to scroll at the pump.

**3. Seeing it saved (S1.9): succeeded for the first fill-up, weaker for the second.**
- Step 12 / screen-4: "First fill-up saved. Fuel economy shows up after your next full tank." Clear, and tells me what to expect.
- Step 34 / screen-11: after I back-filled the 21st, it only said "Fill-up saved." That save is what finally gave me 17.7 mpg on today's tank, and it didn't tell me. I had to go to the Dashboard to find out.

**4. Dashboard with one fill-up (S2.5): partly succeeded.**
- Step 15 / screen-5: there's a line that explains it, "Fuel economy shows up after two full tanks with odometer readings." Good. But the tiles themselves still show a bare "-" for Fuel economy, Last full tank, Distance in view and Cost per mi. Only fuel economy gets an explanation. "Distance in view -" and "Cost per mi -" are just dashes.
- "Based on last 1 days · 1 fill-up" and "Spend in view 59.33 USD" are odd wording, but the line "Not enough history yet to estimate a monthly amount, so these are totals for the fill-ups in view" is honest.
- Step 18 / screen-6: the mpg chart says "No distance data". That's fine, but it could say "Log one more full tank".
- Step 20 / screen-7: History says "1 fill-ups · 59.33 USD". That's a typo-level thing, but it's the first screen a new user sees in History.

**5. Back-dating the earlier fill-up and getting mpg (S2.1, plus S1.6 along the way): succeeded, and the numbers are right except the monthly projection.**
- Steps 24 to 27 (screen-8, screen-9): the date picker was easy. I tapped 21 and then OK. After that the odometer hint switched from "last logged: 87,412 mi" to "total distance on the car". So it knew there was nothing logged before the 21st.
- Step 34: it didn't complain that 87,061 is lower than today's 87,412. Good, because it's an older date.
- Step 36 / screen-12: "Fuel economy 17.7 mpg (US)" and "Last full tank 17.7 mpg (US), Thu, Dec 31". That's correct: 87,412 - 87,061 = 351 mi, and 351 / 19.842 = 17.69.
- "Spent this month 124.56 USD" is correct (59.33 + 65.23). "Average price 3.026 USD/gal" is correct (124.56 / 41.159 gal).
- "Cost per mi 0.169 USD/mi" is correct (59.33 / 351).
- "Monthly spend 344.66 USD, estimated" ("Based on last 11 days · 2 fill-ups") is wrong. That's 124.56 x 30.4 / 11. But the $65.23 I paid on the 21st was for driving the app knows nothing about, before the 21st. Only the $59.33 covers those 351 miles over 10 days, which works out to about $180 a month. The app's own numbers disagree with each other: 344.66 / 971 mi = 0.355 per mile, while the tile right beside them says 0.169 per mile. If I'd believed $344 a month, I'd be wrong by almost double.
- "Monthly distance 971 mi, estimated" (351 x 30.4 / 11) is close enough.
- Steps 39 to 42 (screen-13, screen-14): the "Price per gal" chart's y-axis reads "3.1", "3.0", "3.0". There are two "3.0" labels, and the 3.06 point sits on the "3.1" line. A single-point chart floats in the middle with one label, which is fine for now.
- Step 43 / screen-15: History shows both entries in the right order, with today's showing "17.7 mpg (US)". That's what I wanted. It shows "19.84 gal" and "21.32 gal", though. The pump gives 3 decimals, and I typed 19.842. The mpg was computed right, so the data looks fine; it's just shown rounded.
- Step 36: the "Fill-up saved." bar was still on screen after I'd switched to the Dashboard. A small thing.

**6. Settings (step 46 / screen-16):** units and currency are all as I set them, and the backup and CSV buttons are easy to find. Nothing to fix there for me.

## Where I got stuck or confused

- "Monthly spend 344.66 USD, Projected from your recent fill-ups": I don't spend $344 a month on gas. That doesn't square with "Cost per mi 0.169 USD/mi" right next to it.
- Bare "-" in the tiles on the first dashboard ("Distance in view", "Cost per mi").
- "Fill-up saved." after the back-dated entry, with no mention that today's tank now has mpg.
- The price chart's axis labels "3.1 / 3.0 / 3.0".
- "1 fill-ups", "Based on last 1 days".

## What I liked

- Setup was one tap and the defaults were already right for the US.
- Price per gallon works itself out from gallons and total.
- Back-dating just worked: no false "odometer lower than last time" error, and mpg showed up right away.
- The mpg number is correct and shown in mpg everywhere. No km or litres leaked anywhere I looked.
- The first save message told me exactly what it needs before it can show mpg.

## What I'd change

1. Fix the monthly spend projection. Don't count the first fill-up's money in the window, since it paid for miles you never saw. Or don't project at all from two fill-ups 10 days apart. Right now it's almost double the real figure.
2. After any save that produces an mpg (including a back-dated one), say it: "Saved. Your Dec 31 tank: 17.7 mpg."
3. On a new install, replace the "-" in the tiles with words, like "Log one more full tank to see this".
4. Put "Save fill-up" where I can reach it without scrolling.
5. Show the gallons the way I typed them (3 decimals), fix "1 fill-ups" and "1 days", and fix the duplicate "3.0" axis labels.

```json
[
  {"title": "Monthly spend projection nearly double: first fill-up's cost counted against an 11-day window", "where": "Dashboard, Monthly view", "steps": [36, 37], "severity": 3, "kind": "data", "suggestion": "Leave the oldest fill-up's cost out of the projection window (59.33 over 10 days is about 180 USD a month, not 344.66), or hide the projection until there are enough fill-ups. Monthly spend divided by monthly distance (0.355) should match Cost per mi (0.169)."},
  {"title": "Save message after a back-dated fill-up doesn't mention the newly available mpg", "where": "Log, save confirmation", "steps": [34, 35], "severity": 2, "kind": "missing", "suggestion": "When a save makes a tank's fuel economy available, even another tank's, say so: 'Saved. Your Dec 31 tank: 17.7 mpg.'"},
  {"title": "First-run dashboard tiles show bare '-' for distance and cost per mile", "where": "Dashboard, one fill-up", "steps": [15, 16, 18], "severity": 2, "kind": "wording", "suggestion": "Replace the dashes in Distance in view, Cost per mi, Fuel economy and Last full tank with short text saying what is needed, for example 'after your next full tank'."},
  {"title": "Price per gal chart y-axis labels '3.1 / 3.0 / 3.0' (duplicate, rounded)", "where": "Dashboard, Price per gal chart", "steps": [39, 40, 42], "severity": 2, "kind": "visual", "suggestion": "Use 2 decimals for price axis labels (3.06, 3.03, 2.99), or pick tick values that don't round to the same label."},
  {"title": "Gallons shown rounded to 2 decimals in History (19.84 vs 19.842 typed)", "where": "History", "steps": [20, 43], "severity": 1, "kind": "visual", "suggestion": "Show the fuel amount with the precision the person typed, or 3 decimals for gallons, which matches US pump receipts."},
  {"title": "Plural errors: '1 fill-ups' and 'Based on last 1 days'", "where": "History header and Dashboard", "steps": [15, 20], "severity": 1, "kind": "wording", "suggestion": "Use singular forms: '1 fill-up', 'last 1 day' (or 'today')."},
  {"title": "Save button below the fold on the Log form", "where": "Log", "steps": [10, 12, 32, 34], "severity": 1, "kind": "usability", "suggestion": "Pin 'Save fill-up' to the bottom of the screen so it's reachable without scrolling."},
  {"title": "'Fill-up saved.' bar stays on screen after switching to the Dashboard", "where": "Dashboard", "steps": [36], "severity": 1, "kind": "visual", "suggestion": "Dismiss the save message when the person leaves the Log tab."}
]
```
