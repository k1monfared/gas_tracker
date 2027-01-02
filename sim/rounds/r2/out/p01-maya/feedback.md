# Feedback: p01-maya (round 2)

**Who I am:** Maya, 34, a nurse in Toronto. I commute about 40 km a day and fill up most weeks at Costco on the way home. I use km, litres and CAD, and I've logged about a year of fill-ups in this app.

**What I set out to do:** same evening as last time. Log tonight's fill-up from the receipt (48.370 L, $70.18, odometer 109,257) before bed (S1.2), check that it saved and see what this tank came to (S1.9), find out what I spend on gas in a month and in a year so I can tell my partner (S2.2), and scroll back through my history (S3.1).

## What happened

Every step in my script went through on this build. Nothing failed because a label had changed, and no new warning or dialog came up when I saved.

**1. Logging tonight's fill-up (S1.2): succeeded, and it was quick.**
- Step 0 / screen-1: date already today, odometer box shows "last logged: 108,695 km". The "Save fill-up" button now stays at the bottom of the screen the whole time, which is exactly what I asked for.
- Step 4 / screen-2: I typed 109257 and "Distance since last fill-up" filled itself in as 562 km. Correct (109,257 - 108,695).
- Steps 6 and 7 / screen-2: 48.37 L and $70.18 gave "Price per L 1.451 CAD/L, worked out from the amount and total". Correct (70.18 / 48.37 = 1.4509), and it matches the Costco sign.
- Step 10: tapped Costco and the station was set. The "Recent stations" buttons still aren't on the first screen, though. In screen-1 and screen-2 the Station box is hidden behind the pinned Save bar, so I'd have to scroll down to reach Costco.
- Steps 11 and 12 / screen-3: "More details" opened Octane and I typed 87.
- Step 14: saved with one tap, no scrolling needed.

**2. Seeing that it saved and what the tank came to (S1.9): succeeded.**
- Step 14 / screen-4: "Fill-up saved. This tank: 8.6 L/100 km." Correct: 48.37 / 562 x 100 = 8.61.
- After saving, the form emptied, "More details" closed and nothing was left focused, which is better than last time. But the form was still scrolled down. The top of screen-4 is the "Distance since last fill-up" box, not "Log a fill-up" and the date. Next week I'd open Log halfway down the form.

**3. Monthly and yearly spend (S2.2): succeeded. The number I care about now makes sense.**
- Step 17 / screen-5: the top tiles are now named "Fuel economy, all time 8.9 L/100 km" and "Last full tank 8.6 L/100 km, Thu, Dec 31, 2026". Both correct. "Spent this month 147.33 CAD" is correct (77.15 + 70.18). "Average price 1.614 CAD/L" is correct over all my fill-ups (3,056.05 / 1,893.11 L).
- Monthly view: "Based on last 3 months · 10 fill-ups", "Monthly spend 215.33 CAD, Projected from your recent fill-ups", "Monthly distance 1,562 km". I checked these against my history. There are 10 fill-ups from Oct 5 to tonight. The app leaves out the Oct 5 money, because that tank paid for September's driving. So it's 615.47 CAD and 4,464 km over the 87 days from Oct 5 to Dec 31, which comes to 215.33 CAD and 1,562 km a month. That's honest and it matches how I've been driving. It's a number I can quote.
  - The one wrinkle: when I add up my October, November and December months (274.98 + 244.18 + 147.33 = 666.49) and divide by 3, I get 222.16, not 215.33. I only understood the 215.33 after working out the 87 days. The label says "last 3 months · 10 fill-ups", and that doesn't tell me why my own sum comes out different.
  - "Fuel economy in this period 8.8 L/100 km" is correct (393.31 L / 4,464 km = 8.81).
  - "Cost per km 0.137 CAD/km" doesn't quite match the tiles above it. 215.33 / 1,562 = 0.138 (and 615.47 / 4,464 = 0.1379). You get 0.137 only if you count all 10 fill-ups' money over the distance from the Sep 24 odometer. It's a tenth of a cent, but it's on the same card.
- Step 22 / screen-7, Yearly view: "Based on last year · 41 fill-ups" is right now. "Past year spend 3,056.05 CAD" and "Past year distance 20,648 km" are correct (all 41 fill-ups, 88,609 to 109,257 km). The confusing "estimate" that used to sit next to them is gone. "Fuel economy in this period 8.9" and "Cost per km 0.144" are both correct (2,967.83 / 20,648 = 0.1437). 3,056.05 is the number I'll tell my partner.
- Charts, steps 17 to 29 (screen-5, 6, 7, 9):
  - "Cost per month (CAD)": the points match my months (Jan 337, Feb 216, ... Dec 147). But the month labels underneath don't line up with the points. "Feb" sits under the very first point, the 337 peak, which is January. "Apr" sits between March and April, and so on. Only "Dec" is really under its point. Going by the axis, I'd have said February was my most expensive month, and it wasn't.
  - "Fuel economy per tank" and "Price per L": the dates are readable now ("30 Jun", "22 Aug", "21 Oct"), so no more "12/3" for Dec 31. But the last label is cut off at the right edge and reads "31 D". The charts also start in late May (the first point is my May 20 tank) with no label saying so, even in the Yearly view, which says "last year".

**4. Scanning history (S3.1): succeeded.**
- Step 31 / screen-10: there's a new line at the top, "41 fill-ups · 3,056.05 CAD". I like that. The month headings are still there and still correct: "December 2026 147.33 CAD spent", "November 2026 244.18 CAD spent" (64.33 + 58.53 + 56.87 + 64.45), "June 2026 310.18 CAD spent", "January 2026 337.43 CAD spent".
- I spot-checked the per-tank L/100 km and they're right: Dec 11 8.8 (50.53 / 573 km), Jul 12 8.3, Jun 30 9.4, Feb 9 8.9.
- The same small inconsistencies as last time are still there:
  - "562 km driven" appears only on tonight's card.
  - The Jan 5 card has no L/100 km and doesn't say why (screen-12).
  - Trailing zeros are dropped: "1.57 CAD/L" on Nov 15, and "49.4 L · 83.49 CAD · 1.69 CAD/L" on Jan 30, next to "1.564 CAD/L" and "48.37 L".
- Steps 43 and 44 / screen-14: "Edit" opened "Editing the fill-up from Thu, Dec 31, 2026" with everything as I typed it. There's now a clear "Cancel editing" button next to "Save changes" at the bottom. I'd have tapped that. My script tapped the History tab instead (step 46), and nothing changed. I didn't go back to Log afterwards, so I can't say whether it was still in edit mode.

## Round 1 issues: fixed or not

1. **Monthly spend and distance projected from 2 fill-ups over 21 days, inflated: fixed.** Step 17: "Based on last 3 months · 10 fill-ups", 215.33 CAD and 1,562 km, worked out over the window the fuel actually covers. Only a small wording question is left (see below).
2. **Yearly view said "Based on last year · 2 fill-ups": fixed.** Step 22: "Based on last year · 41 fill-ups".
3. **Yearly "estimate" next to the real past-year total: fixed.** Step 22: only "Past year spend 3,056.05 CAD" and "Past year distance 20,648 km" now.
4. **Two "Fuel economy" tiles with no period: fixed.** Step 17: "Fuel economy, all time", "Last full tank" with its date, and "Fuel economy in this period".
5. **Chart date labels truncated ("12/3" for Dec 31): mostly fixed.** Steps 20 and 29: the dates are readable now, but the last one is clipped to "31 D". Separately, the month labels on the cost chart are shifted off their points (new this round, or at least I only noticed it this round).
6. **Save button below the fold; form stays scrolled with Octane focused after saving: partly fixed.** Step 0 / screen-1: Save is pinned to the bottom. Step 14 / screen-4: Octane isn't focused any more and More details closes, but the form still stays scrolled down after a save.
7. **Recent station buttons not visible without scrolling: not fixed.** Screen-1 and screen-2: the Station box and its buttons are still below the visible area, now behind the pinned Save bar.
8. **History card inconsistencies: not fixed.** Steps 31 and 36: "562 km driven" only on the newest card, no reason given on the Jan 5 card, and "1.57", "1.69", "49.4" still drop their zeros.
- (Not in my round 1 list, but I'd wondered about it: **no clear way out of edit mode**. Fixed. Step 43 / screen-14 shows "Cancel editing".)

## Where I got stuck or confused

- The cost-per-month chart: the label "Feb" sits under the 337 point, which is January. I'd have read it wrong if I hadn't checked my history.
- "31 D" at the right edge of both per-tank charts.
- "Based on last 3 months · 10 fill-ups" with "Monthly spend 215.33 CAD": my own three-month sum divided by 3 is 222.16. I had to work out on my own that it's 87 days and leaves out the Oct 5 tank.
- "Cost per km 0.137 CAD/km" next to 215.33 CAD and 1,562 km, which work out to 0.138.

## What I liked

- The Save button is always there at the bottom. Logging at the pump took seconds and no scrolling.
- The auto-filled distance and price per litre, and "Fill-up saved. This tank: 8.6 L/100 km."
- The monthly number is finally believable, and it says what it's based on.
- The Yearly view now just gives me my real year: 3,056.05 CAD and 20,648 km, with the right fill-up count.
- Every fuel economy tile says what period it covers.
- "41 fill-ups · 3,056.05 CAD" at the top of History, and "Cancel editing" when I'm editing.

## What I'd change

1. Line the month labels up with their points on the cost-per-month chart, or label every point. Right now January's spike looks like February.
2. Don't clip the last date on the per-tank charts ("31 D"), and show where the chart starts (late May) so it doesn't look like the whole year.
3. Say what the monthly projection covers in words I can check, for example "Oct 5 to Dec 31, 9 tanks", or put a plain "average month over the past year: about 255 CAD" next to it.
4. Make "Cost per km" on the Monthly card use the same money and distance as the tiles above it.
5. Scroll the Log form back to the top after saving.
6. Bring the recent station buttons up where I can see them without scrolling.
7. History polish: km driven on every card, "first fill-up" on the oldest one, and consistent decimals.

```json
[
  {"title": "Cost per month chart month labels are shifted off their points, so January's 337 CAD spike sits above 'Feb'", "where": "Dashboard, Cost per month chart (Monthly and Yearly views)", "steps": [17, 20, 22, 29], "severity": 2, "kind": "visual", "suggestion": "Centre each month label under its own point (Jan through Dec), or label every month with a short name, so the first point reads as January."},
  {"title": "Per-tank charts: last date label clipped to '31 D', and the chart's start (May 20) isn't shown even in the Yearly view", "where": "Dashboard, Fuel economy per tank and Price per L charts", "steps": [20, 25, 29], "severity": 1, "kind": "visual", "suggestion": "Keep the last label inside the chart (right-align it or shorten it to 'Dec 31'), and label the first point or say 'last 26 tanks' so it's clear the chart doesn't cover the whole year."},
  {"title": "Monthly projection label doesn't explain why 215.33 differs from the plain 3-month average (222.16)", "where": "Dashboard, Monthly view", "steps": [17, 27], "severity": 1, "kind": "wording", "suggestion": "Name the actual window, for example 'Oct 5 to Dec 31 (87 days), 9 tanks', or add a short note that the first fill-up in the window is left out. Optionally also show the average month over the past 12 months (3,056.05 / 12 = about 255 CAD)."},
  {"title": "Monthly 'Cost per km 0.137' doesn't match the Monthly spend and distance tiles (215.33 / 1,562 = 0.138)", "where": "Dashboard, Monthly view", "steps": [17, 27], "severity": 1, "kind": "data", "suggestion": "Work out cost per km from the same money and distance as the projection (615.47 CAD / 4,464 km = 0.138), not from all 10 fill-ups over the distance from the Sep 24 odometer."},
  {"title": "Log form stays scrolled down after saving", "where": "Log", "steps": [14, 15], "severity": 1, "kind": "usability", "suggestion": "Scroll back to 'Log a fill-up' and the date after a save, so the next fill-up starts at the top."},
  {"title": "Recent station buttons still not visible without scrolling, now hidden behind the pinned Save bar", "where": "Log", "steps": [2, 8, 10], "severity": 1, "kind": "usability", "suggestion": "Move the Station field and its recent-station buttons higher in the form, or show the most-used station as a one-tap button near the top."},
  {"title": "History cards inconsistent: km driven only on the newest card, oldest card lacks economy without explanation, trailing zeros dropped", "where": "History", "steps": [31, 36], "severity": 1, "kind": "visual", "suggestion": "Show distance driven on every card, say 'first fill-up, no economy yet' on Jan 5, and keep 3 decimals for price per L (1.570, 1.690) and 2 for litres (49.40)."}
]
```
