# Feedback: Sam (p08-sam), round 1

**Who I am:** Sam, 30, software tester in Chicago, blind, using TalkBack. I judge only from what is announced. I never looked at the screenshots. I use miles, US gallons and USD, and I have a year of history.

**What I set out to do:** Log today's fill-up at Costco (odometer 40,912, 13.42 gal at $3.189), hear that it saved and this tank's mpg, listen to my last few entries, hear the current mpg and what the charts say, and check that every control has a meaningful label (S6.2, S1.2, S3.1, S2.1).

## What happened

**1. Logging today's fill-up (S1.2). Succeeded.**
- The odometer field read "Odometer, last logged: 40,599 mi" (step 0). That's very useful. I knew the previous reading without leaving the form.
- After I typed 40912 (step 3), "Distance since last fill-up, mi" filled in "313". Correct: 40,912 − 40,599 = 313.
- After 13.42 gal (step 6) and 3.189 in "Price per gal" (step 7), "Total paid" became "42.8" with the hint "worked out from the amount and price". The math is right (13.42 × 3.189 = 42.80), but it is announced as "42.8", not "42.80".
- "Recent stations" offered Costco as a button (step 11), and it filled the Station field.
- "More details" (step 13) revealed Octane and Note. I entered 87 and "Commute week" (steps 15 and 16). Nothing announced that the section had expanded; the More details button reads the same before and after.
- The "Filled the tank" switch announced its state "(on)" along with a full explanation, and the "I forgot…" checkbox announced "(off)". Good.
- "Save fill-up" (step 20) gave "Fill-up saved. This tank: 23.3 mpg (US)." That is exactly what I wanted to hear, and it's correct: 313 / 13.42 = 23.32. Focus was left on the now-empty Note field near the bottom of the form.

**2. Listening to recent entries (S3.1). Mostly succeeded.**
- The History header read "31 fill-ups · 420.20 USD" (step 23). I checked it against my history: 30 earlier fill-ups plus today's, and the costs add up to 420.20.
- "December 2026, 68.70 USD spent": 12.70 + 13.20 + 42.80 = 68.70, correct. "November 2026, 37.34 USD spent" is also correct.
- Each entry reads as one item: date, gallons, cost, price per gallon, odometer, mpg, station. Today's: "Thu, Dec 31, 2026 | 13.42 gal · 42.80 USD · 3.189 USD/gal | Odometer 40,912 mi · 313 mi driven | 23.3 mpg (US) · Costco · Octane 87 | Commute week". I checked several mpg values against the odometer gaps: Dec 20 22.5 (342 mi / 15.23), Dec 7 23.5 (330 / 14.05). Both right. The oldest entry (Jan 5) has no mpg, which is correct for a first entry.
- Every entry is followed by two buttons announced only as "Edit" and "Delete". With 31 entries, that means 31 identical "Edit" and 31 identical "Delete" buttons. When I swipe onto one, nothing says which fill-up it belongs to. That is risky for Delete.
- Only today's entry says "313 mi driven"; the older ones never announce a distance.
- My scrolling jumped from mid-November to late June (step 26), so I can't speak to the July to October entries. That jump came from the test rig's coarse scrolling; swiping item by item with TalkBack would reach them.

**3. Edit (S3.2, side check). Partly succeeded.**
I meant to open Edit on today's entry. The rig tapped the first "Edit" on the scrolled screen, which was Feb 26 (step 31). That was the rig's label guess, not the app's fault. But it shows the problem above: an Edit that doesn't name its entry is easy to hit for the wrong one. The form announced "Editing the fill-up from Thu, Feb 26, 2026", which is a good, clear heading. In edit mode, though, "Distance since last fill-up" was empty, even though the odometer (32,565) and "last logged: 32,306 mi" were both there. A new entry fills that in automatically (it would be 259). I left by tapping the History tab (step 33). I didn't hear a "Cancel editing" control in what was announced, and I couldn't confirm afterwards whether the form was still in edit mode (see 5).

**4. Current mpg and charts (S2.1). Partly succeeded.**
- "Fuel economy: 23.2 mpg (US)" (step 35). I checked it: 9,572 mi over 412.0 gal since the first fill-up is 23.2. Correct.
- "Last full tank: 23.3 mpg (US), Thu, Dec 31, 2026": correct.
- "Spent this month: 68.70 USD": correct.
- "Average price: 0.991 USD/gal". That is the all-time average (420.20 / 424.04 gal), and it doesn't say so. Next to today's 3.189, it sounds wrong.
- The spending section: "Based on last 25 days · 3 fill-ups", "Monthly spend: 83.64 USD, estimated", "Monthly distance: 1,199 mi, estimated". I checked these: 68.70 and 985 mi over 25 days, scaled to a month, give 83.64 and 1,199. Weekly (step 42) gives 19.24 USD and 276 mi, which is also consistent. Good that "estimated" and "Projected from your recent fill-ups" are spoken.
- The page then says "Fuel economy: 23.1 mpg (US)" again, a second item with the same name as the 23.2 at the top. By ear, I can't tell which one is "my mpg". (23.1 is the last three tanks: 985 mi / 42.70 gal.)
- "Cost per mi: 0.07 USD/mi" (68.70 / 985 = 0.0697). Two decimals is too coarse for a per-mile cost.
- Each tile seems to be read twice: "Fuel economy: 23.2 mpg (US) | Fuel economy | 23.2 mpg (US)". The combined label is followed by the same label and value again.
- Charts: "Chart of Cost per month. 12 points. Latest value 68.70 USD." That is better than just "chart", but it gives me only the last point, not the trend or the range. After each chart, the axis labels are read out as separate items: "Jan, Feb, Mar … Dec" and "8/28, 9/6, 9/17 … 12/31". That's 12 stops of noise per chart.
- "Fuel economy per tank (mpg (US))": the nested brackets sound awkward spoken.

**5. Settings and the date button (S6.2). Failed at the end.**
- Settings reads "Home currency" and then a separate "[button] USD", "Distance" then "[button] mi", "Fuel amount" then "[button] gal". The row name and the button are separate stops, so on the button itself I hear only "mi" with no hint about what it changes. The same happens on the Log form: after "Fuel amount" comes a bare "gal" button.
- I opened the fuel economy menu (step 47): "L/100 km, km/L, mpg (US), mpg (UK)". I pressed Back to close it without changing anything (step 49), but the menu stayed open. Everything after that failed with "nothing tappable labelled Log", "Date" and "Cancel" (steps 51, 54 and 56). So I never got back to the Log tab to hear whether the form had left edit mode, or how the Date button and calendar read. On a real phone, Back normally closes a menu like this. This may be the rig, not the app, but it needs checking on a device with TalkBack, because a menu that Back can't close traps a screen-reader user.

**About my history's prices.** My older entries all read around $0.87 to $0.97 per gallon (for example "15.23 gal · 13.20 USD · 0.867 USD/gal" on Dec 20). The app shows exactly what is in the test history (`sim/fixtures/us-miles-usd.json`: volume 15.23, cost 13.2), so this is not an app arithmetic bug. But those prices aren't realistic for Chicago, where gas is about $3.19. That's why "Average price 0.991 USD/gal", "Cost per mi 0.07" and the projected monthly spend all sound far too low, and why today's 3.189 looks like a jump. The fixture should be fixed so later rounds can judge these numbers properly.

## Where I got stuck or confused

- Dozens of identical "Edit" and "Delete" buttons in History, none naming its entry.
- Two items both called "Fuel economy" on the Dashboard, with different values (23.2 and 23.1).
- "Average price: 0.991 USD/gal" doesn't say over what period.
- Back did not close the "L/100 km, km/L, mpg (US), mpg (UK)" menu (step 49), and I was stuck there.
- Bare unit buttons "mi", "gal", "USD" with no context.
- In edit mode, "Distance since last fill-up" was blank.
- "Total paid" announced as "42.8" rather than "42.80".

## What I liked

- "Odometer, last logged: 40,599 mi" is a great hint for a screen-reader user.
- Fields announce when a value was worked out for me ("worked out from the amount and price").
- The save message speaks the tank's mpg, and the number is correct.
- Each History entry is one well-ordered announcement with every fact I need, and the monthly headings carry spend totals.
- The switch and checkbox announce both their state and a plain explanation.
- The edit heading "Editing the fill-up from Thu, Feb 26, 2026" is clear.
- Chart descriptions at least give the number of points and the latest value.
- Every number I checked against my history and inputs was computed correctly.

## What I'd change (most important first)

1. Label Edit and Delete with their entry ("Edit fill-up from Dec 31", "Delete fill-up from Dec 31"), or put them in the entry's custom actions so TalkBack offers them on the entry itself.
2. Make sure Back (and TalkBack's dismiss gesture) closes the unit menus, and check this on a real device.
3. Give the two Dashboard "Fuel economy" items different names ("Fuel economy, all time" and "Fuel economy, last 25 days"), and say what period "Average price" covers.
4. Stop the double reading of Dashboard tiles: one announcement per tile.
5. Hide chart axis labels from TalkBack and put the useful content into the chart description: range, trend, min and max ("12 tanks from Aug 28 to Dec 31, between 22.0 and 24.4 mpg, latest 23.3").
6. Merge each unit button with its row or field name ("Distance unit: miles, double-tap to change"), and on the form ("Fuel amount unit: gallons").
7. Fill in "Distance since last fill-up" when editing an entry that has odometer readings.
8. Format money with two decimals in fields ("42.80"), and show cost per mile with three decimals or as cents.
9. Announce the expanded or collapsed state of "More details".
10. Test harness: fix the unrealistic per-gallon prices in the US fixture.

```json
[
  {"title": "Edit and Delete buttons in History do not name their entry", "where": "History list", "steps": [23, 24, 31], "severity": 3, "kind": "accessibility", "suggestion": "Give each button a content description including the entry date (for example 'Delete fill-up from Thu, Dec 31'), or expose Edit/Delete as custom accessibility actions on the entry item so they are not separate ambiguous stops."},
  {"title": "Back did not close the fuel economy pop-up menu; user trapped", "where": "Settings, Fuel economy menu", "steps": [47, 49, 51, 54, 56], "severity": 3, "kind": "bug", "suggestion": "Check that Back and TalkBack's dismiss gesture close the DropdownMenu (onDismissRequest). This may be a test-rig limitation; verify on a device. If the app is at fault, raise to severity 4, because it blocks a screen-reader user."},
  {"title": "Two Dashboard items both called 'Fuel economy' with different values", "where": "Dashboard", "steps": [35, 36, 38], "severity": 3, "kind": "wording", "suggestion": "Name them by period: 'Fuel economy, all time' (23.2) and 'Fuel economy, last 25 days' (23.1), visually and in the content description."},
  {"title": "'Average price' does not say it is the all-time average", "where": "Dashboard", "steps": [35, 36], "severity": 2, "kind": "wording", "suggestion": "Label the period ('Average price, all time', or over the selected period) so it is not read as current price."},
  {"title": "Dashboard tiles announce label and value twice", "where": "Dashboard tiles", "steps": [35, 36, 42], "severity": 2, "kind": "accessibility", "suggestion": "Merge each tile into one node with a single description ('Fuel economy: 23.2 mpg (US)') and hide the child texts from accessibility."},
  {"title": "Chart axis labels read as 12 separate items; description gives only the latest value", "where": "Dashboard charts", "steps": [35, 38, 42], "severity": 2, "kind": "accessibility", "suggestion": "Hide axis tick labels from TalkBack and extend the chart description with date range, min, max and trend."},
  {"title": "Unit buttons announced as bare 'mi', 'gal', 'USD' without context", "where": "Settings rows; Log form unit buttons", "steps": [0, 44, 45], "severity": 2, "kind": "accessibility", "suggestion": "Give unit buttons descriptions like 'Distance unit: miles' / 'Fuel amount unit: gallons, change', or merge the row label and button into one node."},
  {"title": "Edit form leaves 'Distance since last fill-up' blank", "where": "Log form in edit mode", "steps": [31, 32], "severity": 2, "kind": "bug", "suggestion": "When editing an entry whose previous odometer is known, fill the distance (32,565 - 32,306 = 259 mi) the same way a new entry does."},
  {"title": "No clear way announced to cancel editing; edit-mode state after leaving unconfirmed", "where": "Log form in edit mode", "steps": [31, 32, 33], "severity": 2, "kind": "usability", "suggestion": "Put a 'Cancel editing' button right after the 'Editing the fill-up from...' heading, and clear edit mode (or announce it is still active) when the user switches tabs."},
  {"title": "Cost per mile shown with only two decimals", "where": "Dashboard, Cost per mi", "steps": [35, 42], "severity": 1, "kind": "data", "suggestion": "Show per-distance cost with three decimals or in cents (6.97 cents/mi), so it reads as more than 0.07."},
  {"title": "Computed total announced as '42.8' instead of '42.80'", "where": "Log form, Total paid (computed)", "steps": [7, 9], "severity": 1, "kind": "wording", "suggestion": "Format computed money values with the currency's decimals (42.80); the same applies to '10.7' in the edit form."},
  {"title": "'More details' does not announce expanded/collapsed state", "where": "Log form", "steps": [13, 14], "severity": 1, "kind": "accessibility", "suggestion": "Add stateDescription 'expanded'/'collapsed', or change the label to 'Fewer details' when open."},
  {"title": "Only the newest History entry announces miles driven", "where": "History list", "steps": [23, 24], "severity": 1, "kind": "data", "suggestion": "Show 'N mi driven' for every entry where the previous odometer is known, not only for entries saved with a stored distance."},
  {"title": "Nested parentheses in 'Fuel economy per tank (mpg (US))'", "where": "Dashboard chart title", "steps": [35, 38], "severity": 1, "kind": "wording", "suggestion": "Write 'Fuel economy per tank, US mpg' or similar."},
  {"title": "Test fixture has unrealistic prices (~$0.87-0.97 per US gallon)", "where": "Test fixture sim/fixtures/us-miles-usd.json (not an app bug)", "steps": [23, 35], "severity": 2, "kind": "data", "suggestion": "Regenerate the US fixture with realistic per-gallon costs (about $3 to $4 per gallon) so dashboard averages, cost per mile and projections can be judged in later rounds. Optionally have the app warn when a price per unit jumps more than about 2x from recent entries."}
]
```
