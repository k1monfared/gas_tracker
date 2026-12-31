# Feedback: Kai (p10-kai), round 2

**Who I am:** Kai, 29, delivery driver in Melbourne. I use AUD, km, litres and L/100 km, and my phone is always in dark mode. I can't read my odometer, so I reset the trip meter at every fill-up and type in the trip distance. I've got about a year of history in the app.

**What I set out to do** (same as last time, same steps):
1. Log a full tank using only the trip distance: 318.4 km, 29.61 L, $57.43 at BP.
2. Log a midday top-up that wasn't a full tank: 142 km, 15 L, $29.10 at Ampol.
3. See my spend for this month, for a typical month and for the past year. I need that for tax time.
4. Check the dashboard and charts are readable in dark mode, at night in the car.

## What happened

### Full tank with trip distance only: succeeded
- Steps 3–5: 318.4 in "Distance since last fill-up", Odometer left empty, 29.61 L, 57.43 total. Price per L filled itself in as "1.94" with "worked out from the amount and total" under it. Right: 57.43 / 29.61 = 1.9395.
- Step 8: tapping the "BP" chip put BP in Station.
- Step 11: "Fill-up saved. This tank: 9.3 L/100 km." Right: 29.61 / 318.4 × 100 = 9.30.
- Step 14: History shows "29.61 L · 57.43 AUD · 1.94 AUD/L | 318.4 km driven | 9.3 L/100 km · BP". Header "31 fill-ups · 2,439.50 AUD", December "392.73 AUD spent" (72.93 + 93.35 + 77.67 + 91.35 + 57.43 = 392.73). All correct.

### Partial top-up: succeeded, and this time it didn't wreck my full tank
- Steps 19–23: 142 km, 15 L, 29.10. Price worked out to 1.94. Switched off "Filled the tank" and tapped "Ampol". There was no duplicate warning or extra dialog, even with two fill-ups on the same day. The script went through as written.
- Step 26: "Partial fill saved. Fuel economy is worked out at your next full tank."
- Step 28/29 (screen 8): the partial is marked "Partial fill · Ampol", with no silly L/100 km on it. Most important, the BP full tank **still says 9.3 L/100 km**. Last time it jumped to 9.7. The dashboard's "Last full tank: 9.3 L/100 km, Thu, 31 Dec 2026" (step 31) and the last point of the economy chart ("Latest value 9.3 L/100 km", step 36) agree. The top-up is being held for my next full tank, like the message says.
- One thing left over: in History the top-up is still listed *under* the BP fill, as if it came first, even though I logged it a couple of hours later. Newest is on top everywhere else, so on a quick look it reads as if the 15 L went in before the BP tank. The numbers are right now, so it's only confusing, not wrong.
- Totals after both: "32 fill-ups · 2,468.60 AUD", December "421.83 AUD spent". Both correct.

### Spending for this month, a typical month, and the year: mostly succeeded
- "Spent this month: 421.83 AUD". Correct.
- **Monthly** (steps 31, 39, screen 9): "Based on last 3 months · 10 fill-ups", "Monthly spend 239.03 AUD", "Monthly distance 1,493 km", both marked "Projected from your recent fill-ups". I checked it. The 10 fill-ups are 10 Oct to today, which is right. Everything I paid after the 10 Oct fill (643.95 AUD) over the 82 days since then works out to 239.0 a month. My long-run average is about 206 a month (2,468.60 over 12), and the last 3 months include a busy December, so 239 is a fair "typical recent month". That's a number I'd actually use for a budget. Big improvement on last round's 530.98.
- But "Cost per km 0.156 AUD/km" on the Monthly view doesn't match the two numbers right above it: 239.03 / 1,493 = **0.160**. 0.156 is exactly my past-year figure. Weekly's cost per km (0.164 = 94.15 / 573) does match its own numbers, so Monthly looks like the odd one out. It's small, but I'd be quoting the wrong one.
- **Weekly** (step 34, screen 10): "Based on last 20 days · 5 fill-ups", "Weekly spend 94.15 AUD", "573 km". The count of 5 is right this time (12, 26, 30 Dec and today's two). The maths matches too: 77.67 + 91.35 + 57.43 + 29.10 = 255.55 over the 19 days since 12 Dec, × 7 = 94.15. But it's still only my busiest 20 days. A typical week for me is about 47 AUD, and the Monthly view on the same screen implies about 55 (239.03 ÷ 4.35). So Weekly and Monthly now tell two different stories: one says ~55 a week, the other 94.
- **Yearly** (step 36, screen 11): "Based on last year · 32 fill-ups", "Past year spend 2,468.60 AUD", "Past year distance 15,798 km", "Fuel economy in this period 8.0", "Cost per km 0.156". Every one of those checks out against my own sums (15,798.3 km; 2,468.60 / 15,798 = 0.156). The confusing "Yearly average spend … projected" card is gone. That's exactly what I give my accountant.
- Still no way to choose the Australian financial year (1 July to 30 June). I'd have to export the spreadsheet from Settings and filter it, or add it up from History.

### Dark mode and charts: mostly succeeded
- Screens 1–20: light text on near-black throughout; fields, toggle, chips, Save, History cards and red "Delete" are all easy to read. Nothing grey-on-black I couldn't make out, tabs included.
- "Cost per month (AUD)" (screens 9–13): clean line, axis 422 / 280 / 138, month labels thinned to every second month (Feb, Apr, June, Aug, Oct, Dec) with no crowding. The Dec spike at 422 matches 421.83.
- "Fuel economy per tank" (screen 13): dates are now day-month, Australian style: "28 Apr", "28 July", "23 Oct". No overlap, and no more 12/1 vs 12/12 confusion. Axis 9.30 / 8.31 / 7.32. The last few points match my December tanks (8.5, 7.7, 8.4, 9.3).
- "Price per L (AUD)" (screen 13): axis is now "2.06 / 1.95 / 1.84". Three different labels, readable. Fixed.
- Leftover: the last date label on both per-tank charts is cut off at the right edge: "31 D". Also the months are spelt inconsistently: "June", "July" next to "Apr", "Aug", "Oct".
- The selected Weekly/Monthly/Yearly chip (screens 9–11) looks the same as last round: a slightly lighter grey fill. I can tell which one is on, but only just, at night.

## Round 1 issues: fixed or not

1. **Partial logged after a full tank changed that tank's economy (9.3 → 9.7)**: **fixed** for the numbers. BP tank stays 9.3 in History (step 28), on the dashboard (step 31) and on the chart (step 36). **Not fixed** for the order: the later partial still sits below the full tank in History (steps 28, 29).
2. **"Monthly spend" was a 20-day projection, 2.5× a normal month**: **fixed** for Monthly. It's now based on 3 months, 239.03 AUD, which checks out (steps 31, 39). **Not fixed** for Weekly, which is still a 20-day projection at about double a normal week (step 34).
3. **Wrong fill-up count in the "Based on" line**: **fixed**. Monthly says 10, Weekly 5, Yearly 32, and all are right (steps 31, 34, 36).
4. **Chart dates in US month/day, clipped and overlapping**: **mostly fixed**. Now day-month ("28 Apr", "23 Oct"), thinned out, no overlap. The last label is still cut to "31 D" (steps 42–49).
5. **Price-per-litre axis repeated "2.0, 2.0, 1.9"**: **fixed**. Now "2.06 / 1.95 / 1.84" (step 42).
6. **No way to see spend for the financial year or a chosen period**: **not fixed** (steps 31–40). There's no period picker beyond Weekly/Monthly/Yearly.
7. **Projected yearly figure next to the real past-year total**: **fixed**. Only "Past year spend 2,468.60" is shown now (step 36).
8. **Selected period chip barely stands out in dark mode**: **not fixed**. It looks the same as round 1 (screens 9–11).
9. **Odometer field comes first for a trip-meter user**: **not fixed**. Odometer is still the first field after the date (steps 18, 59, screens 1 and 20).

## Where I got stuck or confused

- Step 28: the "Partial fill · Ampol" card is under the BP card from the same day, though I logged it later.
- Step 31: "Monthly spend 239.03 AUD", "Monthly distance 1,493 km", but "Cost per km 0.156 AUD/km". Those don't divide out (0.160).
- Steps 34 vs 31: "Weekly spend 94.15 AUD" from "last 20 days", while the Monthly view works out to about 55 a week. Which is my week?
- Steps 42–49: "31 D" cut off at the end of both per-tank charts.
- Still skipping past "Odometer" every time (steps 3, 19).

## What I liked

- My full tank's 9.3 L/100 km stayed put after the top-up. That was my biggest worry last time.
- "Monthly spend" is now a believable number based on 3 months, and the fill-up counts are right everywhere.
- Yearly is clean: one real past-year spend and distance, no competing projection. Perfect for tax time.
- Chart dates read the Australian way and the price axis finally has usable labels.
- Trip-only logging, the work-out-the-third-number trick and the Recent stations chips are still fast at the pump.
- Dark mode is properly dark and crisp everywhere.

## What I'd change (most important first)

1. Make Monthly's "Cost per km" match its own spend and distance (0.160, not 0.156).
2. Base Weekly on the same longer stretch as Monthly, or at least don't let it disagree with Monthly by almost 2×.
3. Let me pick the financial year (1 Jul–30 Jun) or a date range for spend and distance.
4. List same-day fill-ups in the order I logged them, newest on top, so the top-up shows above the BP tank.
5. Stop cutting off the last chart date ("31 D"), and spell months consistently (Jun/Jul or June/July everywhere).
6. Make the selected Weekly/Monthly/Yearly chip stand out more in dark mode: stronger fill or a tick.
7. Put "Distance since last fill-up" first, or tuck Odometer away, when I always log by trip meter.

```json
[
  {"title": "Monthly 'Cost per km' doesn't match the Monthly spend and distance shown above it", "where": "Dashboard, Monthly spending", "steps": [31, 39], "severity": 2, "kind": "data", "suggestion": "Monthly shows 239.03 AUD and 1,493 km, which is 0.160 AUD/km, but the card says 0.156 (the past-year figure). Weekly's 0.164 does match 94.15 / 573. Work out Monthly's cost per km from the same 3-month window as its spend and distance."},
  {"title": "Weekly spend is still a 20-day projection and disagrees with Monthly", "where": "Dashboard, Weekly spending", "steps": [31, 34], "severity": 2, "kind": "data", "suggestion": "Weekly shows 94.15 AUD from the last 20 days, while Monthly (3 months, 239.03) implies about 55 a week and the past-year average is about 47. Use the same longer window for Weekly as for Monthly, so the views agree."},
  {"title": "Partial fill logged later on the same day is listed below the earlier full tank", "where": "History", "steps": [28, 29], "severity": 2, "kind": "usability", "suggestion": "The 15 L Ampol top-up, logged after the BP full tank on 31 Dec, appears under it, so it reads as having come first. Order same-date entries by when they were logged (newest on top), or store a time."},
  {"title": "Last date label on per-tank charts is clipped ('31 D')", "where": "Dashboard, Fuel economy per tank and Price per L charts", "steps": [42, 45, 47, 49], "severity": 2, "kind": "visual", "suggestion": "Right-align or inset the last x-axis label so it reads '31 Dec' in full."},
  {"title": "No way to see spend for the Australian financial year or a chosen period", "where": "Dashboard, spending section", "steps": [31, 34, 36], "severity": 2, "kind": "missing", "suggestion": "Add a date-range or financial-year option (1 Jul to 30 Jun for en-AU) showing spend, distance and fill-up count, for tax claims."},
  {"title": "Inconsistent month name lengths on chart axes", "where": "Dashboard, all three charts", "steps": [31, 42], "severity": 1, "kind": "wording", "suggestion": "Labels mix 'June', 'July' with 'Apr', 'Aug', 'Oct'. Use the same short form for every month."},
  {"title": "Selected period chip barely stands out in dark mode", "where": "Dashboard, Weekly/Monthly/Yearly chips", "steps": [31, 34, 36, 39], "severity": 1, "kind": "accessibility", "suggestion": "Unchanged from round 1. Give the selected chip a stronger fill or a check mark, not just a slightly lighter grey."},
  {"title": "Odometer field comes first for a trip-meter user", "where": "Log screen", "steps": [3, 18, 19, 59], "severity": 1, "kind": "usability", "suggestion": "When recent fill-ups were logged by trip distance only, put 'Distance since last fill-up' first or collapse Odometer."}
]
```
