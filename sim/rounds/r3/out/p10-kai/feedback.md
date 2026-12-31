# Feedback: Kai (p10-kai), round 3

**Who I am:** Kai, 29, delivery driver in Melbourne. AUD, km, litres, L/100 km, phone always in dark mode. My odometer is hard to read, so I reset the trip meter at every fill-up and type the trip distance. About a year of history in the app.

**What I set out to do** (same steps as the last two rounds):
1. Log a full tank using only the trip distance: 318.4 km, 29.61 L, $57.43 at BP.
2. Log a midday top-up that wasn't a full tank: 142 km, 15 L, $29.10 at Ampol.
3. See my spend for this month, a typical month and the past year, for tax time.
4. Check the dashboard and charts are readable in dark mode, at night in the car.

## What happened

### Full tank with trip distance only: succeeded
- Steps 3–5: 318.4 in "Distance since last fill-up", Odometer left empty, 29.61 L, 57.43 total. Price per L filled itself in as "1.94", "worked out from the amount and total". Right: 57.43 / 29.61 = 1.9395.
- Step 8: the "BP" chip put BP in Station.
- Step 11 (screen 4): "Fill-up saved. This tank: 9.3 L/100 km." Right: 29.61 / 318.4 × 100 = 9.30.
- Step 14: History shows "29.61 L · 57.43 AUD · 1.94 AUD/L | 318.4 km driven | 9.3 L/100 km · BP". Header "31 fill-ups · 2,439.50 AUD", December "392.73 AUD spent" (72.93 + 93.35 + 77.67 + 91.35 + 57.43 = 392.73). All correct.

### Partial top-up: succeeded, and it now shows in the right order
- Steps 19–23: 142 km, 15 L, 29.10. Price worked out to 1.94 (29.10 / 15 = 1.94). Switched off "Filled the tank", tapped "Ampol". No extra dialogs.
- Step 26: "Partial fill saved. Fuel economy is worked out at your next full tank."
- Steps 28–29 (screen 8): the top-up is now **on top**, "15 L · 29.10 AUD · 1.94 AUD/L | 142 km driven | Partial fill · Ampol", with the BP tank under it still on "9.3 L/100 km". That's the order I logged them in. Good.
- Totals: "32 fill-ups · 2,468.60 AUD" (2,439.50 + 29.10) and December "421.83 AUD spent" (392.73 + 29.10). Both correct.
- Dashboard step 31: "Last full tank: 9.3 L/100 km, Thu, 31 Dec 2026". Economy chart: "Latest value 9.3 L/100 km". All agree.

### Spending for this month, a typical month, and the year: mostly succeeded
- "Spent this month: 421.83 AUD". Correct.
- **Monthly** (steps 31, 39, screen 9): "Based on since 10 Oct · 10 fill-ups", "Monthly spend 239.03 AUD", "Monthly distance 1,493 km", "Cost per km 0.16 AUD/km". Cost per km now matches the two cards above it: 239.03 / 1,493 = 0.160. Fixed. Spend and distance are the same as last round and still check out (643.95 AUD and 3,999 km after the 10 Oct fill, over 82 days).
- But the line above the cards now reads "Based on since 10 Oct". That's broken English; it looks like a word got stuck in from the old "Based on last 3 months".
- Cost per km is now shown to 2 decimals ("0.16") on Monthly, but Weekly says "0.164" and Yearly "0.156". Same card, three views, different rounding. I'd rather see 0.160.
- **Weekly** (step 34, screen 10): "Based on since 12 Dec · 5 fill-ups", "Weekly spend 94.15 AUD", "573 km", "Cost per km 0.164". The maths is right for those 19 days (255.55 / 19 × 7 = 94.15; 255.55 / 1,555.5 = 0.164). But it's still only my busiest stretch. Monthly on the same screen works out to about 55 a week (239.03 ÷ 4.35), and my year averages about 47. Weekly still disagrees with Monthly by nearly 2×.
- "Fuel economy in this period" on Weekly says 8.4. From History, the tanks after 12 Dec are 40.32 + 48.05 + 29.61 = 117.98 L over 524.7 + 570.4 + 318.4 = 1,413.5 km, which is **8.3**. I only get 8.4 if I also count the 12 Dec tank, but that tank's km (538.2) were driven *before* 12 Dec, and the spend and distance cards leave it out. Monthly does the same: 7.9 with the 10 Oct tank counted, 8.0 without. Small, but it's the one number on the card I couldn't match to the others. (It was the same last round; I didn't catch it then.)
- **Yearly** (step 36, screen 11): "Based on last year · 32 fill-ups", "Past year spend 2,468.60 AUD", "Past year distance 15,798 km", "8.0 L/100 km", "Cost per km 0.156". All check out against my own sums (15,798.3 km; 2,468.60 / 15,798 = 0.156). "Last year" is a bit loose next to "Past year"; to me "last year" for tax means a financial year, not the last 12 months.
- Still no financial-year (1 July to 30 June) option. Export spreadsheet (CSV) in Settings (screens 18–19) is my only route.

### Dark mode and charts: mostly succeeded
- Screens 1–20: light text on near-black, fields, toggle, chips, Save, History cards, red "Delete" all crisp. Nothing grey-on-black I couldn't read.
- New: the top tab now reads **"Dashboarc"** on every screen (screens 1, 4, 8–18). Last round it said "Dashboard" in full. The tabs now spread across the whole width, and the word gets cut off.
- "Cost per month (AUD)" (screens 9–13): clean line, axis 422 / 280 / 138, Dec spike at 422 matches 421.83.
- "Fuel economy per tank" (screen 13): last label now reads **"31 Dec"** in full. Fixed. Axis 9.30 / 8.31 / 7.32. Last points match my December tanks (8.5, 7.7, 8.4, 9.3).
- "Price per L (AUD)" (screen 13): "2.06 / 1.95 / 1.84", dates "13 May", "9 Aug", "5 Nov", "31 Dec". All readable, last one in full.
- Month names still mixed: "June" on the cost chart and "28 July" on the economy chart, next to "Apr", "Aug", "Oct".
- Selected Weekly/Monthly/Yearly chip (screens 9–11) is the same slightly lighter grey-purple fill as before. I can tell, but only just.
- Steps 44–48: scrolling further down did nothing; the Price chart is the bottom of the page. Fine.

## Round 2 issues: fixed or not

1. **Monthly "Cost per km" didn't match its spend and distance (0.156 vs 0.160)**: **fixed**. Now 0.16, which matches 239.03 / 1,493 (steps 31, 39). Only shown to 2 decimals though (see below).
2. **Weekly spend a 20-day projection that disagrees with Monthly**: **not fixed**. Still "since 12 Dec · 5 fill-ups", 94.15 AUD, vs about 55 a week from Monthly (steps 31, 34).
3. **Later partial listed below the earlier full tank**: **fixed**. Top-up is now above the BP tank (steps 28, 29, screen 8).
4. **Last chart date clipped ("31 D")**: **fixed**. Reads "31 Dec" on both per-tank charts (steps 42, 49, screens 13, 16).
5. **No financial-year or date-range option**: **not fixed** (steps 31–39).
6. **Inconsistent month name lengths**: **not fixed**. "June", "28 July" next to "Apr", "Aug", "Oct" (screen 13).
7. **Selected period chip barely stands out in dark mode**: **not fixed**. Looks identical to round 2 (screens 9–11).
8. **Odometer field comes first for a trip-meter user**: **not fixed**. Odometer is still the first field after the date (steps 0, 18, 59, screens 1, 20).

## Where I got stuck or confused

- Steps 31, 34, 39: "Based on since 10 Oct" and "Based on since 12 Dec". Reads like a typo.
- Every screen: "Dashboarc" in the tab bar.
- Step 34 vs 31: "Weekly spend 94.15 AUD" while Monthly works out to about 55 a week. Which one is my week?
- Step 34: "Fuel economy in this period: 8.4 L/100 km" when the tanks after 12 Dec come to 8.3.
- Steps 31 vs 34 vs 36: "0.16 AUD/km", "0.164 AUD/km", "0.156 AUD/km". Why is one rounded shorter?
- Still skipping past "Odometer" every time (steps 3, 19).

## What I liked

- Monthly cost per km finally matches its own spend and distance.
- The top-up now sits above the BP tank, and the BP tank still says 9.3. History reads the way my day went.
- "31 Dec" in full on the charts.
- Every money total (month, December, year, fill-up count) adds up exactly.
- Trip-only logging, the price working itself out, and the Recent stations chips are still quick at the pump.
- Dark mode is properly dark and easy to read.

## What I'd change (most important first)

1. Base Weekly on the same longer stretch as Monthly, so it doesn't say 94 when Monthly says about 55.
2. Fix the "Based on since…" line: "Based on fill-ups since 10 Oct" or "Since 10 Oct · 10 fill-ups".
3. Stop the "Dashboard" tab getting cut to "Dashboarc".
4. Let me pick the financial year (1 Jul–30 Jun) or a date range for spend and distance.
5. Work out "Fuel economy in this period" from the same tanks as spend and distance, so 8.4 is 8.3.
6. Show cost per km with the same number of decimals in all three views (0.160, 0.164, 0.156).
7. Make the selected Weekly/Monthly/Yearly chip stand out more in dark mode: stronger fill or a tick.
8. Put "Distance since last fill-up" first, or tuck Odometer away, when I always log by trip meter.
9. Spell months the same way on every chart, and say "Past 12 months" rather than "last year" on Yearly.

```json
[
  {"title": "Weekly spend is still a ~20-day projection and disagrees with Monthly", "where": "Dashboard, Weekly spending", "steps": [31, 34], "severity": 2, "kind": "data", "suggestion": "Weekly shows 94.15 AUD 'since 12 Dec' (19 days), while Monthly (since 10 Oct, 239.03) implies about 55 a week and the past-year average is about 47. Use the same longer window for Weekly as for Monthly."},
  {"title": "'Based on since 10 Oct' wording is garbled", "where": "Dashboard, Show spending line above the cards", "steps": [31, 34, 39], "severity": 2, "kind": "wording", "suggestion": "Reads 'Based on since 10 Oct · 10 fill-ups' and 'Based on since 12 Dec · 5 fill-ups'. Use 'Based on fill-ups since 10 Oct · 10 fill-ups' or 'Since 10 Oct · 10 fill-ups'."},
  {"title": "Dashboard tab label cut off as 'Dashboarc'", "where": "Top tab bar, all screens", "steps": [2, 12, 29, 32, 35, 37, 42, 55], "severity": 2, "kind": "visual", "suggestion": "New in this round: the tabs now span the full width and 'Dashboard' is clipped to 'Dashboarc'. Let the tab size to its text, shrink the label, or allow the row to scroll."},
  {"title": "No way to see spend for the Australian financial year or a chosen period", "where": "Dashboard, spending section", "steps": [31, 34, 36, 39], "severity": 2, "kind": "missing", "suggestion": "Add a date-range or financial-year option (1 Jul to 30 Jun for en-AU) showing spend, distance and fill-up count, for tax claims."},
  {"title": "'Fuel economy in this period' counts the tank before the window starts", "where": "Dashboard, Weekly and Monthly spending", "steps": [31, 34, 39], "severity": 1, "kind": "data", "suggestion": "Weekly shows 8.4, but the tanks after 12 Dec give 117.98 L / 1,413.5 km = 8.3; 8.4 only comes out if the 12 Dec tank (km driven before 12 Dec) is included. Monthly shows 7.9 vs 8.0 the same way. Use the same fill-ups as the spend and distance cards."},
  {"title": "Cost per km rounded differently between views", "where": "Dashboard, Cost per km card", "steps": [31, 34, 36], "severity": 1, "kind": "visual", "suggestion": "Monthly shows '0.16 AUD/km' while Weekly shows '0.164' and Yearly '0.156'. Show 3 decimals everywhere (0.160)."},
  {"title": "Inconsistent month name lengths on chart axes", "where": "Dashboard, Cost per month and Fuel economy per tank charts", "steps": [31, 42], "severity": 1, "kind": "wording", "suggestion": "Labels mix 'June', '28 July' with 'Apr', 'Aug', 'Oct'. Use the same short form for every month."},
  {"title": "Selected period chip barely stands out in dark mode", "where": "Dashboard, Weekly/Monthly/Yearly chips", "steps": [31, 34, 36, 39], "severity": 1, "kind": "accessibility", "suggestion": "Unchanged since round 1. Give the selected chip a stronger fill or a check mark, not just a slightly lighter grey."},
  {"title": "Odometer field comes first for a trip-meter user", "where": "Log screen", "steps": [0, 3, 18, 19, 59], "severity": 1, "kind": "usability", "suggestion": "When recent fill-ups were logged by trip distance only, put 'Distance since last fill-up' first or collapse Odometer."},
  {"title": "'Based on last year' is ambiguous for the past 12 months", "where": "Dashboard, Yearly spending", "steps": [36], "severity": 1, "kind": "wording", "suggestion": "The cards say 'Past year' but the line says 'last year', which for tax reads as the previous calendar or financial year. Say 'Past 12 months · 32 fill-ups'."}
]
```
