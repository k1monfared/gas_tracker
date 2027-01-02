# Feedback: p04-lukas (round 2)

## Who I am
Lukas, 52, an engineer in Stuttgart who is keen on fuel economy. I log every fill-up to the litre, note tyre changes, compare summer with winter, and analyse the export in a spreadsheet. I have 13 months of history.

## What I set out to do
Same session as last time, on the new version:
- Log today's fill at Aral: odometer 55.148 km, 35,61 L at 1,779 EUR/L, typed with decimal commas. Add octane 95 and a note that the winter tyres went on (S3.5).
- Check consumption in L/100 km (S2.1), and see how consumption and price per litre changed over time, especially summer against winter (S2.3).
- Fix a typo in an old entry: the November Shell fill was 70,82 EUR, not 71,82 (S3.2).
- Export a CSV for LibreOffice (S4.4).

## What happened

**Logging with comma decimals: succeeded.** The odometer 55148 filled in "515" km (step 3, screen-2), and 55.148 − 54.633 = 515 is correct. The field now shows its unit "km". I typed "35,61" and "1,779" (steps 6–7). "Total paid" became "63,35", now with a comma, and the hint says "worked out from the amount and price" (screen-3). 35,61 × 1,779 = 63,35, so that's correct.

**Octane and note (S3.5): succeeded.** Aral chip (step 10), "More details" (step 11), octane 95 and the note "Winterreifen montiert (Conti TS 870), 2,4 bar" (steps 13–14, screen-5). Saved with "Fill-up saved. This tank: 6,9 L/100 km." (step 16, screen-6). 35,61 / 515 × 100 = 6,91, so that's correct. The History card shows "Odometer 55.148 km · 515 km driven", "6,9 L/100 km · Aral · Octane 95" and the note in full (step 31, screen-12).

**Current consumption (S2.1): succeeded.** The dashboard (step 19, screen-7) now says "Fuel economy, all time: 6,9 L/100 km". My own figure is 6,91 (934,8 L over 13.536 km, without the first tank). "Last full tank 6,9 L/100 km, Do., 31.12.2026" is correct. "Spent this month 188,63 EUR" is correct (63,35 + 66,51 + 58,77). "Average price 1,823 EUR/L" is correct for all time (1.758,00 EUR / 964,55 L), but the card still doesn't say "all time" like the economy card next to it.

**Monthly projection: now correct.** "Based on last 3 months · 6 fill-ups", "Monthly spend 130,15 EUR" and "Monthly distance 1.060 km", both "Projected from your recent fill-ups" (step 19, screen-7). I checked it. The window runs from the 17.10 fill (52.537 km) to today (55.148 km), which is 2.611 km over 75 days. The five fills after 17.10 cost 320,70 EUR. That gives 1.060 km and 130,15 EUR per month, exactly what it shows. It's plausible next to my yearly average of about 1.000 km and 125 EUR. Good. Two small things, though. "Fuel economy in this period 6,7" and "Cost per km 0,122" use all six tanks including the 17.10 one (215,14 L / 3.221 km = 6,68; 391,92 EUR / 3.221 km = 0,122). But 130,15 / 1.060 = 0,123. So two cards on the same screen use slightly different periods. It's only a thousandth, but I noticed it.

**Yearly view: fixed.** "Based on last year · 23 fill-ups" (step 29, screen-11). That's the right count (11.01. to 31.12.2026). "Past year spend 1.504,71 EUR", "Past year distance 11.976 km" (43.172 to 55.148), "Fuel economy in this period 6,9" (825,3 L / 11.976 km = 6,89) and "Cost per km 0,126" are all correct. The confusing second "Yearly average" figure is gone.

**Change over time, summer against winter (S2.3): now possible.** "Fuel economy per tank" now has 26 points and goes back to November 2025 (steps 22–28, screen-8 to screen-10). I checked the shape against my log. It starts at 6,74 (23.11.2025), with the 7,40 peak on 31.03, the 7,38 peak on 07.08 and the 6,20 low on 17.10, all in the right places. I can see last winter (7,0–7,3 from December to January) against summer (6,8–7,1) and this autumn (6,2–6,9). That's what I came for. Axis numbers now use commas ("7,40", "1,93"). Remaining problems:
- The date labels have no year ("29 Jan.", "21 Mai", "11 Sept.") and the last one is cut off at the edge: "31 D". With 13 months on one chart, I can't tell from the labels which winter is which. The first five points, November 2025 to January 2026, have no label at all.
- "Price per L" also has 26 points, but I have 27 fill-ups. The very first fill, 10.11.2025 at 1,878 EUR/L, is missing. The chart starts at 1,853 (23.11.2025). For consumption, dropping the first tank makes sense, but not for price.
- "Cost per month" still shows only 12 months, Jan to Dec 2026, with no year, so November and December 2025 are left out. I can't compare December 2025 (135,12 EUR) with December 2026 (188,63 EUR) there.
- There's still no way to mark the tyre change on the chart.
- My scrolls at steps 24 and 27 didn't move anything because it was the end of the page. That's fine.

**Fixing an old typo (S3.2): succeeded.** The fifth "Edit" (step 34) opened "Editing the fill-up from Di., 03.11.2026" (screen-13). The numbers now use commas: "39,17", "1,834", "71,82". I typed "70,82" (step 36). The litres stayed and the price became "1,808" with "worked out from the amount and total" (screen-14), which is right. 70,82 / 39,17 = 1,808. "Save" matched "Save changes" (step 39), and it returned to History with "Changes saved." (screen-15). Totals: "27 fill-ups · 1.757,00 EUR" (was 1.758,00), November "131,07 EUR spent" (was 132,07), and the row reads "39,17 L · 70,82 EUR · 1,808 EUR/L" (screen-16). All correct. "Distance since last fill-up" is still empty in the edit form, although odometer 53111 and "last logged: 52.537 km" are both on screen, so it could say 574.

**CSV export (S4.4): succeeded, much better for analysis.** "Export spreadsheet (CSV)" opened the save dialog (step 47), and it said "Spreadsheet saved with 27 fill-ups." (step 48, screen-18). There are two new columns, "trip_distance" and "l_per_100km", filled for every row except the first. I spot-checked: 23.11.2025 has 499 km and 6.74 (42.111 − 41.612; 33,62/499), 17.10 has 610 and 6.20, the corrected 03.11 row has 574, 6.82 and cost 70.82, and today has 515 and 6.91. All correct. My note with its comma is quoted correctly, and octane 95 is there. Still:
- The old "distance" column is still there and empty for 26 of 27 rows, right next to the filled "trip_distance". Two distance columns, one almost empty, is confusing. I'd have to check which one to use.
- Decimals are points only. Settings says "The spreadsheet export opens in Excel, Numbers or Google Sheets", but in German Excel a double-click turns "70.82" into text or a date. LibreOffice asks on import, so I can manage, but a semicolon/decimal-comma option is still missing.
- Small thing: costs are written without trailing zeros ("70.2", "73"), while l_per_100km has two places ("7.40"). Harmless for import.

## Round 1 issues: fixed or not

1. **Monthly projection more than doubles spend and distance: fixed.** Step 19 shows 130,15 EUR and 1.060 km over 3 months, and I checked both. (Only a tiny period mismatch with cost per km remains, see below.)
2. **Consumption and price charts limited to the last 12 tanks: fixed.** Steps 22–28 show 26 points back to November 2025. There's no period selector, but with all the history shown I don't need one yet.
3. **Yearly view says "2 fill-ups": fixed.** Step 29 says "23 fill-ups", and the duplicate "Yearly average" cards are gone.
4. **Chart date labels in US order, truncated and overlapping: partly fixed.** Steps 22–28 now use day and month name ("29 Jan.", "11 Sept.") with no overlap. But there's still no year, the last label is cut to "31 D", and the monthly chart has no year.
5. **Decimal point instead of comma in worked-out fields, edit form and chart axes: fixed.** "63,35" at step 7, "39,17 / 1,834 / 71,82" at step 34, "7,40 / 1,93" on the axes at step 22.
6. **CSV distance column empty, no consumption column: mostly fixed.** At step 48, the new "trip_distance" and "l_per_100km" columns are filled and correct. The old "distance" column is still empty for 26 rows, and there's no German Excel variant.
7. **Notes cannot be used for comparison: not fixed.** At steps 22–28 there's no marker or before/after split on the charts.
8. **Edit form leaves "Distance since last fill-up" empty: not fixed.** Steps 34 and 35.
9. **Average price card does not say its period: not fixed.** Step 19 says "Average price" only. The economy card next to it now says "all time", which makes the gap more obvious.
10. **History odometer entries do not show distance driven; mixed languages: not fixed.** At step 31, only today's card shows "515 km driven". "Dezember 2026 · 188,63 EUR spent" still mixes German and English.

## Where I got stuck or confused
- "29 Jan.", "21 Mai", "11 Sept.", "31 D" on a chart that covers two winters: which January?
- "Price per L (EUR)": "26 points" when I have 27 fill-ups.
- "Cost per month (EUR)" from "Feb." to "Dez." only, so December 2025 is missing.
- "Cost per km 0,122 EUR/km" next to "Monthly spend 130,15 EUR" and "Monthly distance 1.060 km", which gives 0,123.
- "Distance since last fill-up" empty in the edit form.
- CSV: an empty "distance" column next to a full "trip_distance" column.

## What I liked
- The projections are now honest. I checked them by hand, and "Based on last 3 months · 6 fill-ups" is a sensible basis.
- The yearly view is correct and simple.
- The consumption chart finally covers my whole history, so I can see winter against summer.
- Commas everywhere: worked-out total, edit form, chart axes. "Fuel economy, all time" is a clear label.
- The edit still keeps the litres and adjusts the price, and all totals update immediately.
- The CSV now has distance and L/100 km for every tank, correctly computed. That saves me rebuilding it in LibreOffice.

## What I'd change (most important first)
1. Let me mark events like the tyre change on the consumption chart, or split "before / after" at a note. That's the reason I log the note at all.
2. Offer the CSV with semicolons and decimal commas for German Excel, or don't promise "opens in Excel" without that.
3. Put the year on chart labels (at least at year boundaries), don't cut off the last one, and give the monthly chart all my months, or at least 13, so I can compare December with December.
4. Include the first fill-up in the price chart. Price per litre doesn't need a previous tank.
5. CSV: drop the empty "distance" column or fill it, rather than having two.
6. Fill "Distance since last fill-up" in the edit form from the odometer.
7. Small: label "Average price" with its period, use one period for all cards under "Show spending", show "km driven" on every History card, and translate "EUR spent".

```json
[
  {"title": "Notes cannot be used for comparison on charts", "where": "Dashboard, Fuel economy per tank chart", "steps": [14, 22, 28], "severity": 2, "kind": "missing", "suggestion": "Show notes such as 'Winterreifen montiert' as markers on the consumption chart, or allow a before/after average around a chosen note."},
  {"title": "CSV only in point-decimal, comma-separated form although Settings promises Excel", "where": "Settings, Export spreadsheet (CSV)", "steps": [46, 48], "severity": 2, "kind": "missing", "suggestion": "Offer a semicolon-separated variant with decimal commas for de-DE (or follow the phone's locale), since German Excel reads '70.82' as text or a date when double-clicked."},
  {"title": "Chart date labels have no year and the last label is cut off", "where": "Dashboard, Fuel economy per tank and Price per L charts", "steps": [22, 23, 28], "severity": 1, "kind": "visual", "suggestion": "With 13 months on one chart, add the year at least at year changes (e.g. '29.01.26') and keep the last label inside the card ('31 D' is cut off). The first five points (Nov 2025 to Jan 2026) have no label."},
  {"title": "Price per L chart leaves out the first fill-up", "where": "Dashboard, Price per L chart", "steps": [22, 23], "severity": 1, "kind": "data", "suggestion": "The chart has 26 points for 27 fill-ups. The 10.11.2025 price of 1,878 EUR/L is missing and the line starts at 1,853. Only the consumption chart needs a previous tank."},
  {"title": "Cost per month chart shows only 12 months, without year", "where": "Dashboard, Cost per month chart", "steps": [19, 22], "severity": 1, "kind": "missing", "suggestion": "Include all months (Nov and Dec 2025 are left out) or at least 13 so the same month can be compared year on year, and show the year on the axis."},
  {"title": "Cards under 'Show spending' use slightly different periods", "where": "Dashboard, Show spending (Monthly)", "steps": [19], "severity": 1, "kind": "data", "suggestion": "Monthly spend/distance use 75 days from the 17.10 fill (320,70 EUR, 2.611 km, giving 0,123 EUR/km), but 'Cost per km 0,122' and 'Fuel economy 6,7' include the 17.10 tank too (391,92 EUR, 3.221 km). Use one basis for all four cards."},
  {"title": "CSV keeps an empty 'distance' column next to the new 'trip_distance'", "where": "Exported CSV", "steps": [48], "severity": 1, "kind": "data", "suggestion": "Fill 'distance' or drop it. 26 of 27 rows are empty there while 'trip_distance' has the same values filled, which makes it unclear which column to use."},
  {"title": "Edit form leaves 'Distance since last fill-up' empty", "where": "Edit fill-up form", "steps": [34, 35], "severity": 1, "kind": "usability", "suggestion": "Fill in 574 km from odometer 53111 and 'last logged: 52.537 km', as the new-entry form does."},
  {"title": "Average price card does not say its period", "where": "Dashboard", "steps": [19], "severity": 1, "kind": "wording", "suggestion": "Label it 'Average price, all time' like 'Fuel economy, all time' next to it."},
  {"title": "History cards show 'km driven' only for today's entry; mixed languages", "where": "History list", "steps": [31, 42], "severity": 1, "kind": "wording", "suggestion": "Show km driven on every odometer entry (the CSV already has the values). 'Dezember 2026 · 188,63 EUR spent' mixes German and English."}
]
```
