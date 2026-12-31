# Feedback: p04-lukas (round 1)

## Who I am
Lukas, 52, an engineer in Stuttgart who is keen on fuel economy. I log every fill-up to the litre, note tyre changes, compare summer with winter, and analyse the export in a spreadsheet. I have 13 months of history.

## What I set out to do
- Log today's fill at Aral: odometer 55.148 km, 35,61 L at 1,779 EUR/L, typed with German decimal commas. Add octane 95 and a note that the winter tyres went on (S3.5).
- Check consumption in L/100 km (S2.1), and see how consumption and price per litre changed over time, especially summer against winter (S2.3).
- Fix a typo in an old entry: the November Shell fill was 70,82 EUR, not 71,82 (S3.2).
- Export a CSV for LibreOffice (S4.4).

## What happened

**Logging with comma decimals: succeeded.** Typing the odometer 55148 filled in "515" km since the last fill (step 3, screen-2). That's correct: 55.148 − 54.633. The hint "last logged: 54.633 km" is a nice touch. I typed "35,61" and "1,779" with commas (steps 6–7) and it accepted them. It worked out "Total paid = 63.35" (screen-3), and 35,61 × 1,779 = 63,35, so that's correct. But it wrote the total with a decimal point while my own entries have commas, and the hint just above uses a point as the thousands separator ("54.633 km"). On one screen, "." means two different things.

**Octane and note (S3.5): succeeded.** I tapped the Aral chip (step 10) and "More details" (step 11), then filled "Octane" with 95 and "Note" with "Winterreifen montiert (Conti TS 870), 2,4 bar" (steps 13–14, screen-5). After saving, the message said "Fill-up saved. This tank: 6,9 L/100 km." (step 16, screen-6). That's correct: 35,61 / 515 × 100 = 6,91. The History card shows the note and "Octane 95" in full (step 31, screen-12).

**Current consumption (S2.1): succeeded.** The dashboard (step 19, screen-7) shows "Fuel economy 6,9 L/100 km". My own all-time figure is 6,91 (895,4 L over 13.536 km). "Last full tank 6,9 L/100 km, Do., 31.12.2026", "Spent this month 188,63 EUR" (63,35 + 66,51 + 58,77, correct) and "Average price 1,823 EUR/L" are also right, although the average price is over all time and the card doesn't say so. "Cost per km 0,124 EUR/km" is correct for December: 129,86 EUR / 1.045 km.

**Monthly projection: wrong.** "Based on last 13 days · 2 fill-ups", then "Monthly spend 304,05 EUR" and "Monthly distance 2.447 km" (step 19, screen-7). I have never spent 304 EUR or driven 2.447 km in a month. Over the past year the app itself shows "Past year spend 1.504,71 EUR" and "Past year distance 11.976 km" (step 29), which is about 125 EUR and 1.000 km a month. The cause is easy to see. The two fill-ups on 19.12 and 31.12 cover the distance from 02.12 to 31.12 (1.045 km over 29 days), but the app divides by 13 days. That's a factor of 2,2 too high. Shown as "Projected", it's simply misleading.

**Yearly view: mostly right, but labelled wrongly.** "Based on last year · 2 fill-ups" (step 29, screen-11), yet there are 23 fill-ups in the past year. "Past year spend 1.504,71 EUR" and "Past year distance 11.976 km" are correct: I checked them against my log, from 25.12.2025 at 43.172 km to 55.148 km, before my correction. "Cost per km 0,126" is correct too. Next to them are "Yearly average spend 1.547,10 EUR" and "Yearly average distance 12.313 km", both "Projected". With a full year of data, I don't understand why there's a second, slightly different yearly figure.

**Change over time, summer against winter (S2.3): failed for my purpose.** The charts are there and the values are right. I checked the 7,4 peak at 07.08, the 6,2 low at 17.10, the 1,925 EUR/L price peak at 25.08, and each month's cost (Jan 142,93, Mär 186,36, Apr 60,63, Dez 188,63). But "Fuel economy per tank" and "Price per L" only show the last 12 tanks, from 04.07 to 31.12 (steps 22–28, screen-8 to screen-10). My winter tanks from January to March aren't on the chart, and I found no way to show a longer period. So the comparison I came for, summer against winter, can't be done in the app. Other problems:
- The date labels use US order and are cut off: "7/4" means 4 July, "12/2" is 2 Dec, "12/1" is actually 19 Dec, "12/3" is actually 31 Dec, and "10/1" is 17 Oct. They also run together ("8/259/119/30").
- The axis numbers use points ("188.6", "6.8", "1.9") while the cards use commas.
- The monthly chart has no years. "Jan." is January 2026, and Nov/Dec 2025 are silently left out.
- My scrolls at steps 24 and 27 didn't move anything. That was just the end of the page, so it's fine.

**Fixing an old typo (S3.2): succeeded.** I tapped the fifth "Edit" (step 34), which opened "Editing the fill-up from Di., 03.11.2026", Shell, 71.82. My paper says 02.11, but the station and amount make it clearly this one, so the date was my mistake, not the app's. In the edit form all numbers appear with points: "39.17", "1.834", "71.82" (screen-13), unlike everywhere else. "Distance since last fill-up" was empty, although both odometer readings are shown (53111 and "last logged: 52.537 km"), so it could have said 574. I typed "70,82" (step 36). It kept the litres and recalculated the price to 1.808 (screen-14), exactly what I wanted. "Save" matched "Save changes" (step 39). It returned to History with "Changes saved." (screen-15). Totals updated correctly: "1.757,00 EUR" (was 1.758,00), November "131,07 EUR spent" (was 132,07), and the row reads "39,17 L · 70,82 EUR · 1,808 EUR/L" (screen-16).

**CSV export (S4.4): succeeded, with gaps for analysis.** "Export spreadsheet (CSV)" opened the save dialog (step 47). I saved verbrauch-2026.csv and the app said "Spreadsheet saved with 27 fill-ups." (step 48, screen-18). In the file, dates are ISO, decimals use a point consistently, the corrected 70.82 is there, octane 95 is there, and my note with its comma is quoted correctly. That's all good for an import. But:
- The "distance" column is empty for 26 of 27 rows. Only today's row has 515, because that's the only one where the app worked it out at entry.
- There's no consumption column, so I have to rebuild L/100 km from the odometer.
- Double-clicked in German Excel, "70.82" will not read as a number. A note, or a choice of semicolon with decimal comma, would help.

**Tyre note:** the note is saved. But I can't use it anywhere, for example as a marker on the consumption chart or as a split "before / after winter tyres", so it's only a comment.

## Where I got stuck or confused
- "Monthly spend 304,05 EUR" and "Monthly distance 2.447 km" under "Based on last 13 days · 2 fill-ups".
- "Based on last year · 2 fill-ups": there are 23.
- "Yearly average spend 1.547,10 EUR" right next to "Past year spend 1.504,71 EUR".
- Charts limited to 12 tanks, with dates like "12/1" and "12/3".
- "63.35", "39.17", "1.834" written with points in a German-formatted app, right next to "54.633 km" where the point is the thousands separator.
- The edit form leaves "Distance since last fill-up" empty.

## What I liked
- Comma decimals are accepted without complaint, and dates, totals and History all use German formatting.
- "Any two of amount, price, total" works both ways. When I corrected the total, it changed the price, not the litres, which is exactly right.
- The odometer hint "last logged" and the distance filled in automatically.
- After saving, it tells me the consumption of this tank at once.
- Octane and note are tucked under "More details" but easy to find, and the note shows in full in History.
- The monthly totals in History updated immediately after the correction.
- The CSV is clean, with ISO dates, consistent decimals and correct quoting.

## What I'd change (most important first)
1. Fix the spend and distance projections. The window must not include distance driven before it started. Better still, base "typical month" on the last 3 to 12 months, not 13 days.
2. Let the consumption and price charts show the whole history, or at least a selectable period (6 / 12 months / all), so summer and winter can be compared. Ideally show notes, like the tyre change, as markers.
3. Use the locale everywhere: decimal commas in the worked-out fields, the edit form and the chart axes, and day.month order on chart labels. Show fewer labels so they aren't cut off or run together.
4. Fix the "2 fill-ups" label in the yearly view, and explain or drop "Yearly average" when a full past year exists.
5. CSV: fill the distance column for every row (from the odometer) and add L/100 km. Offer a semicolon/decimal-comma variant for German Excel.
6. The edit form should show the distance since the previous fill-up.
7. Minor: History cards for odometer entries could show "km driven" too, like today's. And "Dezember 2026 · 188,63 EUR spent" mixes languages.

```json
[
  {"title": "Monthly projection more than doubles spend and distance", "where": "Dashboard, Show spending (Monthly)", "steps": [19], "severity": 3, "kind": "data", "suggestion": "'Based on last 13 days · 2 fill-ups' divides 1,045 km and 129.86 EUR, which were driven and bought over 29 days (02.12 to 31.12), by 13 days. The result is 2,447 km and 304.05 EUR a month, against a real 1,000 km and 125 EUR. Start the window at the previous fill-up, and base the projection on a longer period."},
  {"title": "Consumption and price charts limited to the last 12 tanks", "where": "Dashboard, Fuel economy per tank and Price per L charts", "steps": [22, 23, 25, 28], "severity": 3, "kind": "missing", "suggestion": "Offer a period choice (6 months / 12 months / all) or scrolling, so summer and winter can be compared (S2.3). Winter tanks from January to March 2026 are not visible at all."},
  {"title": "Yearly view says '2 fill-ups' for the past year", "where": "Dashboard, Show spending (Yearly)", "steps": [29], "severity": 2, "kind": "bug", "suggestion": "Show the real count (23 fill-ups in the past 365 days). Also explain or drop 'Yearly average spend 1,547.10' when 'Past year spend 1,504.71' covers a full year."},
  {"title": "Chart date labels in US order, truncated and overlapping", "where": "Dashboard charts", "steps": [22, 23], "severity": 2, "kind": "visual", "suggestion": "Use the phone's date format (de-DE 04.07., 31.12.), show fewer labels, and never truncate ('12/1' for 19.12, '12/3' for 31.12, '10/1' for 17.10). Add the year to the monthly chart."},
  {"title": "Decimal point instead of comma in worked-out fields, edit form and chart axes", "where": "Log form (Total paid), Edit form, chart axes", "steps": [7, 34, 36, 22], "severity": 2, "kind": "wording", "suggestion": "Format worked-out and pre-filled numbers and axis labels with the locale's decimal separator (63,35; 39,17; 1,834; 188,6). On the same screen, '54.633 km' uses the point as the thousands separator."},
  {"title": "CSV distance column empty for odometer entries, no consumption column", "where": "Exported CSV", "steps": [48], "severity": 2, "kind": "data", "suggestion": "Write the distance since the previous fill-up for every row (26 of 27 are empty) and add an L/100 km column (empty for partial or missed fills). Optionally offer semicolon with decimal comma for German Excel."},
  {"title": "Notes cannot be used for comparison", "where": "History, Dashboard charts", "steps": [14, 31], "severity": 2, "kind": "missing", "suggestion": "Show notes as markers on the consumption chart, or allow a before/after split around a note such as a tyre change."},
  {"title": "Edit form leaves 'Distance since last fill-up' empty", "where": "Edit fill-up form", "steps": [34], "severity": 1, "kind": "usability", "suggestion": "Fill in 574 km from the odometer 53111 and 'last logged 52.537', as the new-entry form does."},
  {"title": "Average price card does not say its period", "where": "Dashboard", "steps": [19], "severity": 1, "kind": "wording", "suggestion": "Label it, for example 'Average price (all time)', since the cards next to it are for this month."},
  {"title": "History odometer entries do not show distance driven; mixed languages", "where": "History list", "steps": [31], "severity": 1, "kind": "wording", "suggestion": "Show 'km driven' on every full-tank card, not only on entries where it was typed. 'Dezember 2026 · 188,63 EUR spent' mixes German and English."}
]
```
