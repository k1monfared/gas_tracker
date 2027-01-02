# Feedback: Sam (p08-sam), round 3

**Who I am:** Sam, 30, software tester in Chicago, blind, using TalkBack. I judge only from what is announced (the "Screen now" blocks). I use miles, US gallons and USD, and I have a year of history.

**What I set out to do:** The same session as rounds 1 and 2. Log today's fill-up at Costco (odometer 40,912, 13.42 gal at $3.189), hear that it saved and this tank's mpg, listen to my last few entries, hear the current mpg and what the charts say, and check that every control has a meaningful label (S6.2, S1.2, S3.1, S2.1). The script is still the one written for the first build, so where a step went somewhere odd I say what I'd really have done.

## What happened

**1. Logging today's fill-up (S1.2). Succeeded.**
- The form opens with "Odometer | last logged: 40,599 mi" (step 0). Still the most useful hint in the app.
- After 40912 (step 3), "Distance since last fill-up | mi" filled in "313". Correct: 40,912 − 40,599 = 313.
- After 13.42 (step 6) and 3.189 (step 7), "Total paid | worked out from the amount and price" read "42.8". The math is right (13.42 × 3.189 = 42.80), but it is still "42.8", not "42.80".
- Unit buttons say what they change: "Distance unit: mi", "Fuel amount unit: gal (US)", "Currency: USD" (step 0).
- The Costco station button (step 11) filled Station with "Costco". "More details" (step 13) revealed Octane and Note; I entered 87 and "Commute week" (steps 15 and 16). The button still reads only "More details" after it opened.
- "Filled the tank … (on)" and "I forgot to log a fill-up before this one … (off)" both announce their state.
- "Save fill-up" (step 20) gave "Fill-up saved. This tank: 23.3 mpg (US)." Correct: 313 / 13.42 = 23.32. The form emptied and focus was left on the empty Note field near the bottom.

**2. Listening to recent entries (S3.1). Succeeded.**
- History header "31 fill-ups · 1,471.45 USD" (step 23). Right: 30 earlier fill-ups plus today's, and the costs add up to 1,471.45.
- Month totals I checked: December "140.86 USD spent" (42.80 + 49.98 + 48.08), November "141.34" (53.89 + 44.87 + 42.58), May "99.34", April "148.01", January "132.57" (steps 23, 26, 28). All correct.
- Each entry is one item with date, gallons, cost, price per gallon, odometer, mpg and station. I checked price per gallon and mpg for Dec 20 (3.282, 342 / 15.23 = 22.5), Dec 7 (3.422, 23.5), Nov 28 (3.519, 283 / 12.1 = 23.4), Nov 15 (3.278, 22.9), Jun 7 (3.39, 24.4), May 11 (3.448, 22.1), Apr 29 (3.365, 251 / 10.4 = 24.1), Feb 26 (3.437, 22.0), Feb 12 (3.632, 23.3), Jan 17 (3.278, 24.3). All correct. Jan 5 has no mpg, which is right for the first entry.
- Every entry is followed by "Edit fill-up from Thu, Dec 31, 2026" and "Delete fill-up from Thu, Dec 31, 2026" and so on (steps 23, 26, 28). I always know what a button will act on.
- Only today's entry says "313 mi driven"; older ones still don't announce the distance.
- Trailing zeros are still dropped: "12.1 gal" (Nov 28), "10.4 gal" (Apr 29), "13.3 gal" (Jan 28), "3.41 USD/gal" and "3.39 USD/gal" (Jun 21 and Jun 7) among three-decimal prices.
- The rig's scroll jumped from mid-November to late June (step 26), so I didn't hear July to October. Swiping item by item would reach them; that's the rig, not the app.

**3. Edit (S3.2, side check). Succeeded.**
- The script tapped the first "Edit" on the scrolled screen, which was "Edit fill-up from Thu, Feb 26, 2026" (step 31). I meant today's. That was the old script's guess; with these labels a real TalkBack user swipes to "Edit fill-up from Thu, Dec 31, 2026" and knows it's the right one, so I count this as found.
- The form announced "Editing the fill-up from Thu, Feb 26, 2026" with the right values: odometer 32565, 11.78 gal, 40.49 USD and "Price per gal | worked out from the amount and total" = 3.437 (40.49 / 11.78 = 3.437).
- **New this round:** "Distance since last fill-up | mi" now reads "259" in the edit form (steps 31 and 32). Correct: 32,565 − 32,306 = 259.
- "Cancel editing" is still the second-to-last stop, after Station and before "Save changes" (step 31).
- I left with the History tab (step 33) without pressing Cancel editing. **New this round:** when I came back to Log (step 51) I heard "Log a fill-up", "Date: Thu, Dec 31, 2026" and "Odometer | last logged: 40,912 mi" with every field empty. That's exactly what I wanted when I come back to log a fill-up. I hadn't changed anything in the edit form, so I can't tell whether typed-in changes would be thrown away without a warning.

**4. Current mpg and charts (S2.1). Mostly succeeded.**
- Dashboard (step 35):
  - "Fuel economy, all time: 23.2 mpg (US)". Checked: 9,572 mi over 412.17 gal = 23.2.
  - "Last full tank: 23.3 mpg (US), Thu, Dec 31, 2026". Correct.
  - "Spent this month: 140.86 USD". Correct.
  - "Average price: 3.47 USD/gal". The all-time average (1,471.45 / 424.01 gal = 3.470), but it still doesn't say "all time".
- Monthly: "Based on since 10 Oct · 8 fill-ups". The words are broken: "Based on since". The date is also read day first, "10 Oct", when everywhere else the app says "Dec 31, 2026" the American way. Round 2 said "Based on last 3 months", which read fine. The numbers under it are right: 8 fill-ups from Oct 10; 323.78 USD and 2,164 mi over 82 days give "Monthly spend: 120.18 USD, estimated" and "Monthly distance: 803 mi, estimated"; "Fuel economy in this period: 22.9 mpg (US)" (2,530 / 110.36); "Cost per mi: 0.15 USD/mi" (0.150 with its last zero dropped).
- Weekly (step 42): "Based on since 7 Dec · 3 fill-ups" (same broken wording). Dec 7, Dec 20 and Dec 31 are 3 fill-ups, correct. "Weekly spend: 27.06 USD" and "Weekly distance: 191 mi" (92.78 USD and 655 mi over 24 days), "Fuel economy in this period: 23.1 mpg (US)" (985 / 42.70). "Cost per mi: 0.142 USD/mi" was 0.143 last round. 0.142 is 92.78 / 655, which matches the weekly spend divided by the weekly distance (27.06 / 191 = 0.142), so the numbers on this view now agree with each other.
- After I picked Weekly, the chart below still says "Chart of Cost per month. 12 points." (step 42). That may be on purpose, but by ear it sounds like my choice didn't reach the chart.
- Charts (steps 35, 38): no axis-label noise, but the descriptions are still just "Chart of Fuel economy per tank (mpg (US)). 26 points. Latest value 23.3 mpg (US)." and "Chart of Price per gal (USD). 26 points. Latest value 3.189 USD/gal." No range, no low or high, no trend. I have 30 tanks with an mpg and 31 prices, so I still don't know which 26. The nested brackets "(mpg (US))" are still there.

**5. Settings, Back and the date picker (S6.2). Succeeded.**
- Settings buttons read "Home currency: USD", "Distance: mi", "Fuel amount: gal (US)", "Fuel economy: mpg (US)" (step 44). Each row title is still read once as text and again inside the button.
- The fuel economy menu (step 47) read "L/100 km, km/L, mpg (US), mpg (UK)". Back closed it (step 49) and nothing changed.
- This round the Date button was on today's empty form (step 54), so I finally heard the picker the way I'd really use it: "Current selection: Thursday, December 31, 2026", "Switch to text input mode", "Change to previous month", every day as a full date, and "Today, Thursday, December 31, 2026 (selected)". Hearing "Today" is great. "Cancel" (step 56) closed it and left "Date: Thu, Dec 31, 2026".

## Where I got stuck or confused

- "Based on since 10 Oct · 8 fill-ups" and "Based on since 7 Dec · 3 fill-ups" (steps 35 and 42). It sounds like a sentence with a word missing, and "10 Oct" isn't how dates are said anywhere else in the app.
- "Chart of Fuel economy per tank (mpg (US)). 26 points." Which 26 out of 31 fill-ups?
- "Chart of Cost per month" right after I chose Weekly (step 42).
- "Average price: 3.47 USD/gal" next to "Fuel economy, all time". Is it all time too? (It is; I worked it out.)
- "Cost per mi: 0.15" in Monthly and "0.142" in Weekly.
- Leaving the edit form dropped edit mode without saying anything (steps 33 and 51). That's what I wanted here, but I wonder what would happen to changes I had typed.

Nothing announced a wrong number.

## What I liked

- The edit form now fills in "259" for the distance, the same as a new entry would.
- Coming back to Log gives me a fresh "Log a fill-up" form with the new "last logged: 40,912 mi", not someone else's edit.
- The date picker says "Today" on today's date.
- Weekly cost per mile now matches the weekly spend and distance read just above it.
- Still great: named Edit and Delete buttons, Back closing menus, unit buttons that say what they're for, the odometer hint, the "worked out from…" hints, and the save message with this tank's mpg.
- Every number I checked against my entries and my history was right.

## What I'd change (most important first)

1. Fix "Based on since 10 Oct". Say "Based on the time since Oct 10 · 8 fill-ups" or "Since Oct 10 · 8 fill-ups", with the date the American way like the rest of the app.
2. Make chart descriptions say something: date range, lowest, highest, direction ("26 tanks from Mar 12 to Dec 31, 21.8 to 24.4 mpg, latest 23.3"), and say why it's 26.
3. Put "Cancel editing" right after the "Editing the fill-up from…" heading, so it's the next thing I hear. And if leaving the tab throws away typed changes, tell me or ask first.
4. Say "Average price, all time".
5. Keep a fixed number of decimals: "42.80" in Total paid, "0.150 USD/mi", "12.10 gal", "3.410 USD/gal".
6. Announce "expanded" / "collapsed" on More details.
7. Announce "N mi driven" on every entry where the previous odometer is known.
8. Trim repeated labels ("Edit fill-up from Thu, Dec 31, 2026, Edit", "Distance unit: mi, mi", Settings "Distance" then "Distance: mi").
9. If the chart stays monthly when I pick Weekly, say so, or make the chart follow my choice.
10. "Fuel economy per tank, US mpg" instead of "(mpg (US))".

## Round 2 issues: fixed or not

1. **Log tab stays in edit mode after leaving it; Cancel editing is at the end of the form.**
   - Staying in edit mode: **fixed**. After I left edit mode with the History tab (step 33), Log came back as "Log a fill-up" with empty fields and "last logged: 40,912 mi" (steps 51 and 52).
   - Cancel editing placement: **not fixed**. Still after Station, just before "Save changes" (steps 31 and 32). I didn't press it, so I can't tell what it does.
2. **Edit form leaves "Distance since last fill-up" blank.** **Fixed.** It reads "259" with the unit "mi" (steps 31 and 32), and 32,565 − 32,306 = 259.
3. **Chart descriptions give only a point count and the latest value; "26 points" unexplained.** **Not fixed** (steps 35, 38, 42).
4. **"Average price" doesn't say it's all time.** **Not fixed** (step 35).
5. **Computed total "42.8" instead of "42.80".** **Not fixed** (steps 7 and 9).
6. **Trailing zeros dropped.** **Not fixed.** "Cost per mi: 0.15 USD/mi" (step 35), "12.1 gal", "10.4 gal", "13.3 gal", "3.41 USD/gal", "3.39 USD/gal" (steps 23, 26, 28). The Weekly figure changed from 0.143 to 0.142 (step 42), which is a correct, consistent number, not a formatting fix.
7. **"More details" doesn't announce expanded/collapsed.** **Not fixed** (step 13).
8. **Only the newest History entry announces miles driven.** **Not fixed** (steps 23, 26, 28).
9. **Labels repeated.** **Not fixed** ("Edit fill-up from … | Edit" at step 23, "Distance unit: mi | mi" at step 0, "Distance" then "Distance: mi" at step 44, "Show costs in" then "Show costs in: USD | USD" at step 35).
10. **Nested parentheses in "Fuel economy per tank (mpg (US))".** **Not fixed** (step 38).

```json
[
  {"title": "Projection basis reads 'Based on since 10 Oct', with broken wording and a day-first date", "where": "Dashboard, spending projection (Monthly and Weekly)", "steps": [35, 36, 42, 43], "severity": 2, "kind": "wording", "suggestion": "Write 'Since Oct 10 · 8 fill-ups' (or 'Based on the time since Oct 10 · 8 fill-ups') and format the date with the locale's month-day order, as the rest of the app does ('Dec 31, 2026'). Round 2's 'Based on last 3 months' read correctly, so this looks like a regression."},
  {"title": "Chart descriptions give only a point count and the latest value; '26 points' unexplained", "where": "Dashboard charts", "steps": [35, 38, 42], "severity": 2, "kind": "accessibility", "suggestion": "Extend each chart's description with its date range, minimum, maximum and trend (for example '26 tanks from Mar 12 to Dec 31, 21.8 to 24.4 mpg, latest 23.3'), so the count of 26 out of 31 fill-ups makes sense."},
  {"title": "'Cancel editing' is near the end of the edit form", "where": "Log form in edit mode", "steps": [31, 32], "severity": 1, "kind": "accessibility", "suggestion": "Place 'Cancel editing' directly after the 'Editing the fill-up from...' heading so it is the next TalkBack stop. If leaving the tab discards typed changes, announce that or ask first."},
  {"title": "'Average price' does not say it is the all-time average", "where": "Dashboard", "steps": [35, 36], "severity": 1, "kind": "wording", "suggestion": "Label it 'Average price, all time' to match 'Fuel economy, all time'."},
  {"title": "Computed total announced as '42.8' instead of '42.80'", "where": "Log form, Total paid (computed)", "steps": [7, 9], "severity": 1, "kind": "wording", "suggestion": "Format computed money values with the currency's two decimals."},
  {"title": "Trailing zeros dropped, so precision varies: '0.15' vs '0.142 USD/mi', '12.1 gal', '3.41 USD/gal'", "where": "Dashboard cost per mile; History entries", "steps": [23, 26, 28, 35, 42], "severity": 1, "kind": "wording", "suggestion": "Use a fixed number of decimals per quantity: three for cost per distance and price per gallon (0.150, 3.410), two for gallons (12.10)."},
  {"title": "'More details' does not announce expanded/collapsed state", "where": "Log form", "steps": [13, 14], "severity": 1, "kind": "accessibility", "suggestion": "Add stateDescription 'expanded'/'collapsed', or change the label to 'Fewer details' when open."},
  {"title": "Only the newest History entry announces miles driven", "where": "History list", "steps": [23, 26, 28], "severity": 1, "kind": "data", "suggestion": "Show 'N mi driven' for every entry where the previous odometer is known (Dec 20 would read '342 mi driven')."},
  {"title": "Labels repeated: button descriptions followed by the visible text, and Settings row titles read before buttons that repeat them", "where": "History Edit/Delete buttons; Log unit buttons; Settings rows; Dashboard 'Show costs in'", "steps": [0, 23, 35, 44], "severity": 1, "kind": "accessibility", "suggestion": "Make sure only the content description is spoken ('Edit fill-up from Thu, Dec 31, 2026', not '..., Edit'), and hide the separate row title text ('Distance', 'Show costs in') from TalkBack now that the button carries it."},
  {"title": "After choosing Weekly, the chart still announces 'Cost per month'", "where": "Dashboard, Show spending and cost chart", "steps": [42, 43], "severity": 1, "kind": "usability", "suggestion": "Either make the cost chart follow the Weekly/Monthly/Yearly choice, or make clear that the chart is always monthly (for example, put the chart before the 'Show spending' choice or say 'Cost per month, all year')."},
  {"title": "Nested parentheses in 'Fuel economy per tank (mpg (US))'", "where": "Dashboard chart title and description", "steps": [38], "severity": 1, "kind": "wording", "suggestion": "Write 'Fuel economy per tank, US mpg' or similar."}
]
```
