# Feedback: Sam (p08-sam), round 2

**Who I am:** Sam, 30, software tester in Chicago, blind, using TalkBack. I judge only from what is announced (the "Screen now" blocks). There were no screenshots this round, and I wouldn't have used them anyway. I use miles, US gallons and USD, and I have a year of history.

**What I set out to do:** Same session as round 1. Log today's fill-up at Costco (odometer 40,912, 13.42 gal at $3.189), hear that it saved and this tank's mpg, listen to my last few entries, hear the current mpg and what the charts say, and check that every control has a meaningful label (S6.2, S1.2, S3.1, S2.1). This round's script was written for the old build, so where a step went somewhere odd I say what I'd really have done.

## What happened

**1. Logging today's fill-up (S1.2). Succeeded.**
- The form opens with "Odometer, last logged: 40,599 mi" (step 0), still my favourite thing in the app.
- After 40912 (step 3), "Distance since last fill-up" filled in "313". Correct: 40,912 − 40,599 = 313.
- After 13.42 gal (step 6) and 3.189 (step 7), "Total paid" was worked out as "42.8", hint "worked out from the amount and price". The math is right (13.42 × 3.189 = 42.80), but it still reads "42.8", not "42.80".
- The unit buttons now carry their meaning: "Distance unit: mi", "Fuel amount unit: gal (US)", "Currency: USD" (step 0). On the button itself I now know what it changes.
- Tapping the Costco station button (step 11) filled Station with "Costco". "More details" (step 13) revealed Octane, and later Note. I entered 87 and "Commute week" (steps 15 and 16). The button still reads "More details" after it opened, with no expanded/collapsed state.
- "Filled the tank" announced "(on)" with its explanation, and the "I forgot…" checkbox "(off)".
- "Save fill-up" (step 20) gave "Fill-up saved. This tank: 23.3 mpg (US)." Correct: 313 / 13.42 = 23.32. The form emptied. Focus was left on the empty Note field near the bottom.

**2. Listening to recent entries (S3.1). Succeeded.**
- History header "31 fill-ups · 1,471.45 USD" (step 23). I checked it: 30 earlier fill-ups plus today's, and the costs add up to 1,471.45.
- "December 2026, 140.86 USD spent": 42.80 + 49.98 + 48.08 = 140.86. Correct. November "141.34 USD spent" is also right once you add the Nov 4 entry (53.89 + 44.87 + 42.58). April 148.01, May 99.34 and January 132.57 (steps 26 and 28) are right too.
- Each entry is one item with date, gallons, cost, price per gallon, odometer, mpg and station. I checked mpg against the odometer gaps for Dec 20 (342 / 15.23 = 22.5), Dec 7 (23.5), Nov 28 (283 / 12.1 = 23.4), Jun 7 (372 / 15.27 = 24.4), Apr 29 (251 / 10.4 = 24.1) and Feb 26 (259 / 11.78 = 22.0). All right. The first entry (Jan 5) has no mpg, which is correct.
- Prices now sound like Chicago: "15.23 gal · 49.98 USD · 3.282 USD/gal" (Dec 20). That makes every number easier to judge.
- **The big fix:** each entry is now followed by "Edit fill-up from Thu, Dec 31, 2026" and "Delete fill-up from Thu, Dec 31, 2026" (step 23), and the same for every other entry (steps 26 and 28). When I land on a Delete button I know exactly what it will delete.
- Only today's entry says "313 mi driven"; the older ones still don't announce a distance.
- Some numbers drop their trailing zero, so precision changes from entry to entry: "12.1 gal" (Nov 28), "10.4 gal" (Apr 29), "3.41 USD/gal" and "3.39 USD/gal" (Jun 21 and Jun 7) among "3.282", "3.422", "3.519".
- As in round 1, the rig's scroll jumped from mid-November to late June (step 26), so I didn't hear July to October. Swiping item by item would reach them; that's the rig, not the app.

**3. Edit (S3.2, side check). Mostly succeeded.**
- The script tapped the first "Edit" on the scrolled screen, which was "Edit fill-up from Thu, Feb 26, 2026" (step 31). I meant today's. That's my old script's guess. With the new labels, a real TalkBack user swipes to "Edit fill-up from Thu, Dec 31, 2026" and knows it's the right one, so I'd count this as found.
- The form announced "Editing the fill-up from Thu, Feb 26, 2026", with the right values (11.78 gal, 40.49 USD, 3.437 USD/gal; 40.49 / 11.78 = 3.437). There is now a "Cancel editing" button next to "Save changes" (step 31). Good, though it comes at the end of the form, not next to the heading.
- "Distance since last fill-up" is still blank in edit mode (steps 31 and 32), even though the odometer is 32,565 and "last logged: 32,306 mi" is read right there. A new entry would fill in 259.
- I left with the History tab (step 33) without pressing Cancel editing. When I came back to Log from Settings (step 51), the form was still "Editing the fill-up from Thu, Feb 26, 2026". At least the heading says so, so I wasn't fooled. But my note at step 53 was "Is the form empty again?" and it wasn't. If I'd come back to log a new fill-up, I'd have had to notice the heading and tap "Cancel editing" first. I didn't press "Cancel editing" in this run, so I can't say what it does.

**4. Current mpg and charts (S2.1). Mostly succeeded.**
- Dashboard (step 35), one line per tile now, no double reading:
  - "Fuel economy, all time: 23.2 mpg (US)". Checked: 9,572 mi over 412.17 gal = 23.2.
  - "Last full tank: 23.3 mpg (US), Thu, Dec 31, 2026". Correct.
  - "Spent this month: 140.86 USD". Correct.
  - "Average price: 3.47 USD/gal". It's the all-time average (1,471.45 / 424.01 gal = 3.470), which is right, but it still doesn't say "all time" when the tile above it does.
- Monthly spending: "Based on last 3 months · 8 fill-ups", "Monthly spend: 120.18 USD, estimated", "Monthly distance: 803 mi, estimated", "Fuel economy in this period: 22.9 mpg (US)", "Cost per mi: 0.15 USD/mi". I checked: 8 fill-ups since Oct 10; spend after the first one 323.78 USD and 2,164 mi over 82 days scale to 120.18 and 803 a month; 2,530 mi / 110.36 gal = 22.9; 380.69 USD / 2,530 mi = 0.150. All correct.
- Weekly (step 42): "Based on last 25 days · 3 fill-ups", "Weekly spend: 27.06 USD", "Weekly distance: 191 mi", "Fuel economy in this period: 23.1 mpg (US)", "Cost per mi: 0.143 USD/mi". Checked: 92.78 USD and 655 mi over 24 days give 27.06 and 191 a week; 985 / 42.70 = 23.1; 140.86 / 985 = 0.143. Correct, and 191 mi a week sounds like my real driving (last year's 276 was too high).
- The two mpg figures now have different names ("all time" and "in this period"). Fixed.
- Cost per mile shows three decimals in Weekly ("0.143") but "0.15" in Monthly, because the trailing zero of 0.150 is dropped.
- Charts: the axis labels are gone from TalkBack (steps 35 and 38). That's a big improvement. But the descriptions are still only "Chart of Fuel economy per tank (mpg (US)). 26 points. Latest value 23.3 mpg (US)." No range, no min or max, no trend. And I have 30 tanks with an mpg and 31 prices, so "26 points" leaves me wondering which 26. The title still has nested brackets, "(mpg (US))".

**5. Settings, Back and the date picker (S6.2). Succeeded.**
- Settings buttons now read "Home currency: USD", "Distance: mi", "Fuel amount: gal (US)", "Fuel economy: mpg (US)" (step 44). Fixed. The row name is still read once as text and again inside the button ("Distance", then "Distance: mi"), which is a small repetition.
- I opened the fuel economy menu (step 47): "L/100 km, km/L, mpg (US), mpg (UK)". **Back closed it** (step 49, "the pop-up closed"), and nothing changed. Fixed. Everything after that worked.
- Back on Log (step 51) I was still in edit mode (see 3). The Date button read "Date: Thu, Feb 26, 2026". Opening it (step 54) gave a well-labelled picker: "Current selection: Thursday, February 26, 2026", "Change to previous month", "Switch to text input mode", and every day as a full date such as "Thursday, February 26, 2026 (selected)". "Cancel" (step 56) closed it and left the date alone. A real user would have pressed "Cancel editing" first to get today's empty form. I expect the picker reads the same there, but this run didn't show that.

## Round 1 issues: fixed or not

1. **Edit and Delete buttons don't name their entry.** Fixed. "Edit fill-up from Thu, Dec 31, 2026" and "Delete fill-up from …" on every entry (steps 23, 26, 28).
2. **Back didn't close the fuel economy menu; I was trapped.** Fixed. "pressed Back, the pop-up closed" (step 49), and later steps worked (51 to 57).
3. **Two Dashboard items both called "Fuel economy".** Fixed. "Fuel economy, all time" and "Fuel economy in this period" (steps 35 and 42).
4. **"Average price" doesn't say what period it covers.** Not fixed. Still "Average price: 3.47 USD/gal" (step 35). With realistic prices it no longer sounds wrong, so it matters less.
5. **Dashboard tiles read twice.** Fixed. One announcement per tile (step 35).
6. **Chart axis labels read as separate items; description gives only the latest value.** Half fixed. The axis labels are gone (steps 35 and 38). The description still gives only a count and the latest value (step 38).
7. **Bare unit buttons "mi", "gal", "USD".** Fixed. "Distance unit: mi", "Fuel amount unit: gal (US)", "Currency: USD" on Log (step 0), and "Distance: mi" and so on in Settings (step 44).
8. **Edit form leaves "Distance since last fill-up" blank.** Not fixed (steps 31, 32, 51).
9. **No clear way to cancel editing; edit state after leaving unclear.** Mostly fixed. "Cancel editing" exists (step 31), and the edit heading is still read when I return (step 51). But the Log tab stays in edit mode after I've left it (steps 33 and 51), and Cancel editing is at the bottom of the form. I didn't press it in this run, so I can't tell what it does.
10. **Cost per mile with only two decimals.** Mostly fixed. Weekly reads "0.143 USD/mi" (step 42). Monthly reads "0.15 USD/mi" (step 35) because the trailing zero is dropped.
11. **Computed total "42.8" instead of "42.80".** Not fixed (steps 7 and 9).
12. **"More details" doesn't announce expanded/collapsed.** Not fixed as far as announced: the label is still "More details" with no state after it opened (step 13).
13. **Only the newest History entry announces miles driven.** Not fixed (steps 23, 26, 28).
14. **Nested brackets in "Fuel economy per tank (mpg (US))".** Not fixed (step 38).
15. **Test fixture had unrealistic prices.** Fixed. Prices now run about $3.19 to $3.68 a gallon (steps 23, 26, 28), and every dashboard number makes sense.

## Where I got stuck or confused

- Coming back to Log, I heard "Editing the fill-up from Thu, Feb 26, 2026" (step 51) when I expected an empty form for a new fill-up.
- "Distance since last fill-up" is blank in the edit form (step 31), right under "last logged: 32,306 mi".
- "Chart of Fuel economy per tank (mpg (US)). 26 points." Which 26, out of 31 fill-ups?
- "Average price: 3.47 USD/gal" right after "Fuel economy, all time". Is it all time too? (It is; I worked it out.)
- "Cost per mi: 0.15" in one view and "0.143" in the other.

No new serious problems. Nothing announced a wrong number.

## What I liked

- Edit and Delete now say which fill-up they belong to. That was my biggest worry, and it's gone.
- Back closes the unit menus.
- Every unit button tells me what it's for.
- The Dashboard reads cleanly: one line per tile, mpg named by period, no axis-label noise.
- The date picker is excellent by ear: full weekday dates, selected state, clear month buttons.
- The odometer hint, the "worked out from…" hints and the save message with this tank's mpg are still great.
- Every number I checked against my entries and my history was right: totals, month spend, per-tank mpg, all-time and period mpg, projections and cost per mile.

## What I'd change (most important first)

1. Leave edit mode when I leave the Log tab, or, if you keep it, put "Cancel editing" right after the "Editing the fill-up from…" heading so it's the next thing I hear.
2. Fill in "Distance since last fill-up" in the edit form when the previous odometer is known (259 for Feb 26).
3. Make chart descriptions say something: date range, lowest, highest, direction ("26 tanks from Mar 12 to Dec 31, 21.8 to 24.4 mpg, latest 23.3"), and say why it's 26.
4. Say "Average price, all time", to match "Fuel economy, all time".
5. Keep a fixed number of decimals: "42.80" in Total paid, "0.150 USD/mi", "12.10 gal", "3.410 USD/gal".
6. Announce "expanded" / "collapsed" on More details.
7. Announce "N mi driven" on every entry where the previous odometer is known.
8. Trim repeated labels: "Edit fill-up from Thu, Dec 31, 2026, Edit" and "Distance unit: mi, mi" end with the visible text again, and Settings reads "Distance" then "Distance: mi".
9. "Fuel economy per tank, US mpg" instead of "(mpg (US))".

```json
[
  {"title": "Log tab stays in edit mode after leaving it; Cancel editing is at the end of the form", "where": "Log form in edit mode", "steps": [31, 33, 51, 52, 53], "severity": 2, "kind": "usability", "suggestion": "Clear edit mode when the user leaves the Log tab (or ask), or at least place 'Cancel editing' directly after the 'Editing the fill-up from...' heading so it is the next TalkBack stop. A user returning to log a new fill-up could otherwise type over an old entry and press 'Save changes'."},
  {"title": "Edit form leaves 'Distance since last fill-up' blank", "where": "Log form in edit mode", "steps": [31, 32, 51], "severity": 2, "kind": "bug", "suggestion": "When editing an entry whose previous odometer is known, fill the distance (32,565 - 32,306 = 259 mi) the same way a new entry does."},
  {"title": "Chart descriptions give only a point count and the latest value; '26 points' unexplained", "where": "Dashboard charts", "steps": [35, 38, 42], "severity": 2, "kind": "accessibility", "suggestion": "Extend each chart's description with its date range, minimum, maximum and trend (for example '26 tanks from Mar 12 to Dec 31, 21.8 to 24.4 mpg, latest 23.3'), so the count of 26 out of 31 fill-ups makes sense."},
  {"title": "'Average price' does not say it is the all-time average", "where": "Dashboard", "steps": [35, 36], "severity": 1, "kind": "wording", "suggestion": "Label it 'Average price, all time' to match 'Fuel economy, all time'."},
  {"title": "Computed total announced as '42.8' instead of '42.80'", "where": "Log form, Total paid (computed)", "steps": [7, 9], "severity": 1, "kind": "wording", "suggestion": "Format computed money values with the currency's two decimals."},
  {"title": "Trailing zeros dropped, so precision varies: '0.15' vs '0.143 USD/mi', '12.1 gal', '3.41 USD/gal'", "where": "Dashboard cost per mile; History entries", "steps": [23, 26, 35, 42], "severity": 1, "kind": "wording", "suggestion": "Use a fixed number of decimals per quantity: three for cost per distance and price per gallon (0.150, 3.410), two for gallons (12.10)."},
  {"title": "'More details' does not announce expanded/collapsed state", "where": "Log form", "steps": [13, 14], "severity": 1, "kind": "accessibility", "suggestion": "Add stateDescription 'expanded'/'collapsed', or change the label to 'Fewer details' when open."},
  {"title": "Only the newest History entry announces miles driven", "where": "History list", "steps": [23, 26, 28], "severity": 1, "kind": "data", "suggestion": "Show 'N mi driven' for every entry where the previous odometer is known (Dec 20 would read '342 mi driven')."},
  {"title": "Labels repeated: button descriptions followed by the visible text, and Settings row titles read before buttons that repeat them", "where": "History Edit/Delete buttons; Log unit buttons; Settings rows; Dashboard 'Show costs in'", "steps": [0, 23, 35, 44], "severity": 1, "kind": "accessibility", "suggestion": "Make sure only the content description is spoken ('Edit fill-up from Thu, Dec 31, 2026', not '..., Edit'), and hide the separate row title text ('Distance', 'Show costs in') from TalkBack now that the button carries it."},
  {"title": "Nested parentheses in 'Fuel economy per tank (mpg (US))'", "where": "Dashboard chart title and description", "steps": [38], "severity": 1, "kind": "wording", "suggestion": "Write 'Fuel economy per tank, US mpg' or similar."}
]
```
