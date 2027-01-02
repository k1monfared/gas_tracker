# Feedback: p04-lukas (round 3)

## Who I am
Lukas, 52, an engineer in Stuttgart who is keen on fuel economy. I log every fill-up to the litre, note tyre changes, compare summer with winter, and analyse the export in a spreadsheet. I have 13 months of history.

## What I set out to do
Same session as the last two times, on the new version:
- Log today's fill at Aral: odometer 55.148 km, 35,61 L at 1,779 EUR/L, typed with decimal commas. Add octane 95 and a note that the winter tyres went on (S3.5).
- Check consumption in L/100 km (S2.1), and see how consumption and price per litre changed over time, especially summer against winter (S2.3).
- Fix a typo in an old entry: the November Shell fill was 70,82 EUR, not 71,82 (S3.2).
- Export a CSV for LibreOffice (S4.4).

## What happened

**Logging with comma decimals: succeeded.** Odometer 55148 filled in "515" km (step 3, screen-2), and 55.148 − 54.633 = 515 is correct. I typed "35,61" and "1,779" (steps 6–7). "Total paid" became "63,35" with the hint "worked out from the amount and price" (screen-3, screen-5). 35,61 × 1,779 = 63,35, which is correct.

**Octane and note (S3.5): succeeded.** Aral chip (step 10), "More details" (step 11), octane 95 and the note "Winterreifen montiert (Conti TS 870), 2,4 bar" (steps 13–14, screen-5). Saved with "Fill-up saved. This tank: 6,9 L/100 km." (step 16, screen-6). 35,61 / 515 × 100 = 6,91, which is correct. The History card shows "Odometer 55.148 km · 515 km driven", "6,9 L/100 km · Aral · Octane 95" and the full note (step 31, screen-12).

**Current consumption (S2.1): succeeded.** Dashboard (step 19, screen-7): "Fuel economy, all time 6,9 L/100 km". I worked out 934,75 L over 13.536 km = 6,91. "Last full tank 6,9 L/100 km, Do., 31.12.2026" is correct. "Spent this month 188,63 EUR" is correct (63,35 + 66,51 + 58,77). "Average price 1,823 EUR/L" is correct for all time (1.758,00 EUR / 964,5 L = 1,8227), but the card still doesn't say "all time".

**Monthly projection: correct, with a new odd label.** The line above the cards now says "Based on since 17 Okt. · 6 fill-ups" (screen-7). "Based on since" isn't a sentence. I understand what's meant, but it reads like a broken template. The numbers hold up. The window runs from 17.10 (52.537 km) to today (55.148 km): 2.611 km in 75 days. The five fills after 17.10 cost 320,70 EUR. That gives "Monthly spend 130,15 EUR" and "Monthly distance 1.060 km", exactly what it shows. "Cost per km" is now "0,123 EUR/km". 320,70 / 2.611 = 0,1228, so it matches the spend and distance cards. Last round's mismatch is gone. One small thing remains. "Fuel economy in this period 6,7 L/100 km" still counts the 17.10 tank, which was driven before 17 October (215,14 L / 3.221 km = 6,68). Using only the tanks after 17.10, I get 177,30 L / 2.611 km = 6,79, so 6,8.

**Yearly view: correct.** "Based on last year · 23 fill-ups", "Past year spend 1.504,71 EUR", "Past year distance 11.976 km", "Fuel economy in this period 6,9", "Cost per km 0,126" (step 29, screen-11). I checked all of them: 23 fills from 11.01. to 31.12.2026, 55.148 − 43.172 = 11.976 km, 825,3 L / 11.976 km = 6,89, 1.504,71 / 11.976 = 0,1256.

**Change over time, summer against winter (S2.3): mostly possible, same as last round.** "Fuel economy per tank" has 26 points back to November 2025 (screen-8, screen-10). The shape matches my log: it starts around 6,74, has peaks of 7,40 on 31.03 and 7,38 on 07.08, and a low of 6,20 on 17.10. The last axis label now reads "31 Dez." in full instead of the cut-off "31 D". Still not fixed:
- The labels have no year ("29 Jan.", "21 Mai", "11 Sept.", "31 Dez."), and the first five points (November 2025 to January 2026) have no label at all. With two winters on one chart, I have to count points to know which winter I'm looking at.
- "Price per L" has 26 points for 27 fill-ups (step 22). The line starts around 1,85, so the first fill on 10.11.2025 at 1,878 EUR/L is still missing.
- "Cost per month" has 12 points, "Feb." to "Dez." with no year (screen-7). November and December 2025 aren't there, so I still can't compare December 2025 (135,12 EUR) with December 2026 (188,63 EUR).
- There is still no way to see the tyre change on the chart.
- My scrolls at steps 24 and 27 didn't move because I was already at the bottom. That's fine.

**Fixing an old typo (S3.2): succeeded.** My note at step 33 says 02.11, but on screen it's "Di., 03.11.2026 · Shell · 71,82 EUR". Anyone would recognise that as the entry. The fifth "Edit" (step 34) opened "Editing the fill-up from Di., 03.11.2026" (screen-13), and this time "Distance since last fill-up" shows "574 km". 53.111 − 52.537 = 574, which is correct. I typed "70,82" (step 36). The litres stayed at 39,17 and the price became "1,808", "worked out from the amount and total" (screen-14). 70,82 / 39,17 = 1,808, which is correct. "Save" matched "Save changes" (step 39), and I got "Changes saved." Afterwards: "27 fill-ups · 1.757,00 EUR" (was 1.758,00), "November 2026 · 131,07 EUR spent" (was 132,07), and the row reads "39,17 L · 70,82 EUR · 1,808 EUR/L | Odometer 53.111 km · 574 km driven" (screen-16). All correct. Step 41 tapped History again with no effect, which is harmless.

One side effect I noticed: only the card I just edited and today's card now say "km driven". 19.12, 02.12, 16.11 and all the older cards still show only the odometer (step 44). So whether a card shows distance depends on whether I happened to edit it.

**CSV export (S4.4): succeeded.** "Export spreadsheet (CSV)" opened the save dialog (step 47), and I got "Spreadsheet saved with 27 fill-ups." (step 48, screen-18). I checked the file. The 03.11 row is "53111,574,km,39.17,L,70.82,EUR,1.808,...,574,6.82", with the correction in it. Today's row has 515, 35.61, 63.35, 1.779, octane 95, my note correctly quoted despite its comma, then 515 and 6.91. Spot checks: 23.11.2025 has 499 and 6.74, 31.03 has 424 and 7.40, 17.10 has 610 and 6.20. All correct. Still:
- The old "distance" column is still there. It's now filled in two rows (03.11 because I edited it, and today) and empty in the other 25, next to a "trip_distance" column that is filled for every row except the first. That's worse than before: in the spreadsheet it looks as if only two tanks have a distance.
- Decimal points and commas only, while Settings still says "The spreadsheet export opens in Excel, Numbers or Google Sheets". German Excel won't read "70.82" as a number on a double-click. LibreOffice asks when importing, so I can manage.

**New this round: the "Dashboard" tab is cut off.** On every screen the tab bar reads "Dashboarc", with the last letter clipped (screen-2, 7, 13, 16, 18). Last round it read "Dashboard" in full (round 2 screen-7). It's the main navigation, so I see it all the time, and it makes the app look unfinished.

## Round 2 issues: fixed or not

1. **Notes cannot be used for comparison on charts: not fixed.** Steps 22–28 have no marker or before/after split.
2. **CSV only in point-decimal, comma-separated form although Settings promises Excel: not fixed.** Steps 46 and 48. Same text, same format.
3. **Chart date labels have no year and the last label is cut off: partly fixed.** "31 Dez." is now complete (screen-8). There's still no year, and the first five points are still unlabelled.
4. **Price per L chart leaves out the first fill-up: not fixed.** Step 22 still shows "26 points", and the line starts around 1,85 instead of 1,878 (screen-8).
5. **Cost per month chart shows only 12 months, without year: not fixed.** Step 19: "12 points", "Feb." to "Dez." (screen-7).
6. **Cards under "Show spending" use slightly different periods: mostly fixed.** "Cost per km" is now 0,123 and matches 130,15 EUR / 1.060 km (step 19). "Fuel economy in this period 6,7" still includes the 17.10 tank (6,8 without it). The new header "Based on since 17 Okt." is badly worded.
7. **CSV keeps an empty "distance" column next to "trip_distance": not fixed.** Step 48. It's now filled only for the edited row and today's, which is more confusing.
8. **Edit form leaves "Distance since last fill-up" empty: fixed.** Step 34 shows "574 km", which is correct.
9. **Average price card does not say its period: not fixed.** Step 19 still just says "Average price".
10. **History cards show "km driven" only for today's entry; mixed languages: not fixed.** Step 39 now also shows "574 km driven" on the 03.11 card I edited, but steps 31 and 44 show none on any other older card. "Dezember 2026 · 188,63 EUR spent" still mixes German and English.

## Where I got stuck or confused
- "Based on since 17 Okt. · 6 fill-ups": the wording is broken. It also says 6 fill-ups when the spend is based on 5.
- "Fuel economy in this period 6,7 L/100 km" when the period's own tanks give 6,8.
- "29 Jan.", "21 Mai", "11 Sept.", "31 Dez." on a chart that covers two winters: which year?
- "Price per L (EUR)": "26 points" for 27 fill-ups.
- "Cost per month (EUR)": "Feb." to "Dez." only, so there's no December 2025 to compare with.
- CSV: a "distance" column with values in only 2 of 27 rows.
- "Dashboarc" in the tab bar.

## What I liked
- Every number I checked is correct: the new entry, the edit, the month and overall totals, the projections, the yearly view and every CSV value I spot-checked.
- The edit form now shows the distance (574 km), so I can see right away which tank I'm correcting.
- Cost per km now agrees with the spend and distance cards next to it.
- The last chart label is no longer cut off.
- Commas everywhere on screen, the "worked out from…" hints, and litres kept when I change the total. Correcting a typo is quick and safe.
- The CSV has distance and L/100 km per tank, so I don't have to rebuild them myself.

## What I'd change (most important first)
1. Let me mark events like the tyre change on the consumption chart, or split before/after at a note. That's why I write the note at all.
2. Offer the CSV with semicolons and decimal commas for German Excel, or stop promising "opens in Excel".
3. Fix the clipped "Dashboarc" tab. It's on every screen.
4. Put the year on chart labels (at least where the year changes), label the first months, and give the monthly chart all my months, or at least 13.
5. Include the first fill-up in the price chart.
6. CSV: fill the "distance" column for every row or drop it. Two distance columns that disagree are worse than one.
7. Reword "Based on since 17 Okt." (for example "Since 17 Okt. 2026 · 5 fill-ups") and work out "Fuel economy in this period" from the same tanks as the spend.
8. Small: label "Average price" with its period, show "km driven" on every History card, and translate "EUR spent".

```json
[
  {"title": "Notes cannot be used for comparison on charts", "where": "Dashboard, Fuel economy per tank chart", "steps": [14, 22, 28], "severity": 2, "kind": "missing", "suggestion": "Show notes such as 'Winterreifen montiert' as markers on the consumption chart, or offer a before/after average around a chosen note."},
  {"title": "CSV only in point-decimal, comma-separated form although Settings promises Excel", "where": "Settings, Export spreadsheet (CSV)", "steps": [46, 48], "severity": 2, "kind": "missing", "suggestion": "Offer a semicolon-separated variant with decimal commas for de-DE (or follow the phone's locale). German Excel does not read '70.82' as a number when the file is double-clicked."},
  {"title": "Dashboard tab label is clipped to 'Dashboarc'", "where": "Bottom/top tab bar, all screens", "steps": [3, 19, 34, 42, 48], "severity": 2, "kind": "visual", "suggestion": "The last letter is cut off on every screen (it fit in round 2). Let the tab size to its label or shrink the text so 'Dashboard' shows in full at font scale 1.0 on a 393 dp wide phone."},
  {"title": "Projection header reads 'Based on since 17 Okt.'", "where": "Dashboard, Show spending (Monthly)", "steps": [19], "severity": 1, "kind": "wording", "suggestion": "Use a grammatical label such as 'Since 17 Okt. 2026 · 5 fill-ups'. The spend comes from the 5 fills after 17.10, but the label says 6."},
  {"title": "'Fuel economy in this period' still includes the tank before the period", "where": "Dashboard, Show spending (Monthly)", "steps": [19], "severity": 1, "kind": "data", "suggestion": "It shows 6,7 (215,14 L / 3.221 km, including the 17.10 tank driven before 17 October). The tanks after 17.10 give 177,30 L / 2.611 km = 6,8, the same basis as spend, distance and cost per km."},
  {"title": "Chart date labels have no year and the first months are unlabelled", "where": "Dashboard, Fuel economy per tank and Price per L charts", "steps": [22, 23, 28], "severity": 1, "kind": "visual", "suggestion": "With 13 months on one chart, add the year at least where it changes (e.g. '29.01.26') and label November 2025 to January 2026 too. The cut-off last label is fixed."},
  {"title": "Price per L chart leaves out the first fill-up", "where": "Dashboard, Price per L chart", "steps": [22, 23], "severity": 1, "kind": "data", "suggestion": "26 points for 27 fill-ups. The 10.11.2025 price of 1,878 EUR/L is missing. Only the consumption chart needs a previous tank."},
  {"title": "Cost per month chart shows only 12 months, without year", "where": "Dashboard, Cost per month chart", "steps": [19, 22], "severity": 1, "kind": "missing", "suggestion": "Include all months (November and December 2025 are missing), or at least 13, so the same month can be compared year on year, and show the year on the axis."},
  {"title": "CSV 'distance' column filled only for edited and new rows", "where": "Exported CSV", "steps": [39, 48], "severity": 1, "kind": "data", "suggestion": "After editing 03.11, 'distance' has values in 2 of 27 rows, while 'trip_distance' has 26. Fill 'distance' for every row or drop it."},
  {"title": "Average price card does not say its period", "where": "Dashboard", "steps": [19], "severity": 1, "kind": "wording", "suggestion": "Label it 'Average price, all time' like 'Fuel economy, all time' next to it."},
  {"title": "History shows 'km driven' only on new or edited cards; mixed languages", "where": "History list", "steps": [31, 39, 44], "severity": 1, "kind": "wording", "suggestion": "Show km driven on every odometer entry, not only on ones that were saved or edited in this version (the CSV already has trip_distance for all). Translate 'EUR spent' next to 'Dezember 2026'."}
]
```
