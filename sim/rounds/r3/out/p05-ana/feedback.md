# Feedback: p05-ana (round 3)

**Who I am:** Ana, 38, sales rep in Valencia. I drive a lot for work and I'm bad at logging. Before today I had 3 fill-ups in the app (1 nov, 18 nov, 6 dic).

**What I set out to do:** the same as the last two times.
- Log last Tuesday's fill-up (22 dic: 41,20 L, 74,98 EUR, Repsol, odometer 14390) with the right date (S1.6).
- Mark that I forgot to log one before it, so I don't get a silly consumption number (S1.5).
- See the app catch my typing mistakes (S1.8).
- Then, because I'm not sure the first one went in, enter it again, notice the double, delete one, panic, undo and delete again (S3.3).

## What happened

**1. Logging a past date (S1.6): succeeded.** Step 3 opened the calendar, step 5 picked Tuesday 22, step 6 OK. The button changed to "Date: mar, 22 dic 2026" (screen-3). The odometer hint said "last logged: 13.337 km", which is right: 6 dic is the fill-up before the 22nd. The date stayed on the 22nd through all my errors (screen-5, screen-11), and the saved entry is dated "mar, 22 dic 2026" (screen-24). The calendar itself is still in English and starts on Sunday (screen-2).

**2. Mistakes caught (S1.8): succeeded.** At step 9 I typed 1439 instead of 14390 and the field said "lower than the last logged reading (13.337 km)" straight away. At step 11 I tapped Save with no litres: both red messages showed together, the odometer one at the top and "enter the amount of fuel, like 42.5" under it, and the screen didn't jump (screen-4). After I fixed the odometer (step 14) the app filled in "1053" km driven (screen-5): 14.390 − 13.337 = 1.053, correct. Save at step 16 refused again, only the fuel field red (screen-6), which is right. After 41.2 at step 19 it filled in "1,82" EUR/L: 74,98 / 41,2 = 1,820. Correct.

**3. Missed fill-up (S1.5): succeeded.** I ticked "I forgot to log a fill-up before this one" (step 22, screen-8), added Repsol and saved (step 26). The message said "Fill-up saved. Fuel economy for this stretch is skipped because a fill-up was missed." (screen-9). In History the entry shows "Odometer 14.390 km · 1.053 km driven", "After a missed fill-up · Repsol" and no L/100 km (screen-24). Good: 41,2 L over 1.053 km would be about 3,9 L/100 km, nonsense for my car.

I checked every number on the dashboard (step 28/29, screen-10) by hand:
- "Fuel economy, all time 7,4 L/100 km": the two measured stretches are 29,23 L / 396 km and 37,02 L / 504 km, so 66,25 L / 900 km = 7,36. Correct, and the missed stretch is left out.
- "Last full tank 7,3 L/100 km, dom, 6 dic 2026": 37,02 / 504 = 7,35. Correct.
- "Spent this month 141,94 EUR": 66,96 + 74,98. Correct.
- "Average price 1,80 EUR/L": 248,66 EUR / 138,12 L = 1,800. Correct.
- "Monthly spend 116,77 EUR", "Monthly distance 1.166 km", "Cost per km 0,10 EUR/km": 116,77 / 1.166 = 0,100. **They agree with each other now.** As far as I can work it out, it's the spend after my first fill-up (195,66 EUR) and the km from 12.437 to 14.390 (1.953 km), both over the 51 days from 1 nov to 22 dic, scaled to a month. That's sensible.
- New line underneath: "A fill-up was marked as missed in this period, so spending here is lower than it really was." That's exactly the warning I asked for.
- Chart: 107 for November and 142 for December, matching History's "106,72 EUR spent" and "141,94 EUR spent".

History totals after the restart (step 58, screen-24): "4 fill-ups · 248,66 EUR" (74,98 + 66,96 + 53,72 + 53,00), "diciembre 2026 141,94 EUR spent", "noviembre 2026 106,72 EUR spent". Price per litre on each card: 66,96/37,02 = 1,809, 53,72/29,23 = 1,838, 53,00/30,67 = 1,728. All correct.

**4. Duplicate, delete, undo (S3.3): the app stopped my mistake before it happened, same as last time. The delete/undo part never ran.**
- Steps 31 to 38: I entered the same fill-up again: same date, odometer 14390 (distance "0" km), 41.2 L, 74.98 EUR, box ticked, no station.
- Step 39: on Save the app asked **"Already logged?"**, "You already have a fill-up on mar, 22 dic 2026 with the same amount. Save this one too?", with "Go back" and "Save anyway" (screen-11).
- Steps 41 to 56 all failed ("NOT FOUND") because my plan expected to be in History deleting a double while the dialog was still open. Screens 12 to 23 all show that same dialog. That's my plan being out of date, not the app.
- **What I'd really have done:** read the box and tapped **"Go back"**. It answers the exact worry I had at step 30 ("I can't tell if that went in"). Then I'd have looked in History, seen one 22 dic entry, and had nothing to delete. Anyone would find "Go back": it's one of only two buttons in the middle of the screen.
- **Was the warning right?** Yes. It really was the same fill-up: same day, same litres, same euros, same odometer, 0 km since the last one. And it didn't block me; "Save anyway" was there.
- After the restart at step 57, History has exactly one 22 dic entry, the complete one with Repsol and 1.053 km driven (step 58, screen-24). Nothing was saved behind my back. My data is clean.
- Because I never deleted or undid anything, this run still can't show whether Undo puts the entry back in the right place or what the delete message says.

## Where I got stuck or confused

- "Based on since 1 nov · 4 fill-ups" (screen-10). "Based on since" isn't a sentence. I think it means "Based on your fill-ups since 1 nov".
- "Cost per km 0,10 EUR/km" (screen-10). The note above says the spending is lower than it really was, and cost per km is worked out from that spending, so it's low too. My car really costs about 7,4 L/100 km × 1,80 EUR/L ≈ 0,13 EUR/km. The note sits between the spend cards and the cost-per-km card, so I wasn't sure it applied to that one. Also only two decimals: last time it showed "0,134", and "0,10" feels rounded off.
- "Already logged? ... with the same amount." Same litres or same euros? I'd be calmer if it showed the entry it matched: "22 dic · 41,2 L · 74,98 EUR · 14.390 km · Repsol". And "Go back": back to the form with my typing kept, or thrown away?
- After step 23 and after saving (screen-8, screen-9), the Date button had scrolled under the tabs and only the bottom half of "Date: mar, 22 dic 2026" showed, right when I wanted to check the date (step 25).
- The save message (screen-9) no longer sits on the Save button, good, but now it covers the Station field; only "optional" peeks out under it. It still doesn't say what was saved. At step 28 it was still there when I went to the Dashboard, though it was gone a step later.
- "Last full tank: 7,3 L/100 km, dom, 6 dic 2026". My last full tank was the 22nd. I get why it skips it, but I had to look twice.
- Boxes I typed in show "74.98" and "41.2" with points, the hint says "like 42.5", and the box the app filled shows "1,82" with a comma (screen-8). Which one am I supposed to type?
- History shows "1,82 EUR/L" on my new entry and three decimals on the others ("1,809", "1,838", "1,728") (screen-24).

## What I liked

- The spending block finally adds up, and it tells me straight out that my missed fill-up makes it too low. That was my biggest complaint and it's fixed.
- The "Already logged?" warning still catches the double at the right moment, doesn't block me, and saves nothing until I choose.
- All the totals and averages were right to the cent.
- The odometer error still comes the moment I type the wrong number and names the last reading; when Save fails I see every problem at once.
- "I forgot to log a fill-up before this one" works, and the History card says "After a missed fill-up".
- The save message no longer hides the Save button.

## What I'd change (most important first)

1. Make the cost per km honest too: either say the missed-fill-up note covers it, or show the real figure from economy × price (about 0,13 EUR/km), and give it three decimals like before.
2. Spanish formatting where I type: "74,98" and "41,2" in the boxes, "like 42,5" in the hint, a Spanish calendar that starts on Monday, and let me type a comma.
3. Put the matched entry's details in the duplicate warning, and call "Go back" something like "Don't save" or "Keep editing".
4. Say what was saved in the save message ("Saved 22 dic: 41,2 L, 74,98 EUR"), don't cover the field I just typed in, and don't carry it to other tabs.
5. Keep the Date button readable when the form scrolls.
6. Fix "Based on since 1 nov" to plain words.
7. Small things: "Last full tank" could be "Last measured tank", and use the same decimals for every price per litre in History.

## Round 2 issues: fixed or not

1. **Monthly spend, monthly distance and cost per km disagree, no note about the missed fill-up (r2 steps 28, 29): fixed.** Now 116,77 EUR / 1.166 km = 0,100, shown as "0,10 EUR/km", and there's "A fill-up was marked as missed in this period, so spending here is lower than it really was." (step 28, screen-10). Leftovers: the cost per km is low for the same reason and shown with only two decimals, and the new label "Based on since 1 nov" is garbled (both listed below).
2. **Input boxes and hint use a point, app-filled values a comma; date picker English with Sunday first (r2 steps 3, 11, 19, 24): not fixed.** "74.98" and "41.2" in the boxes and "1,82" filled in (screen-8), hint "like 42.5" (step 11, screen-4), picker "Select date", "Dec 31, 2026", "S M T W T F S" (step 3, screen-2). I didn't try typing a comma, so I can't say whether "41,20" works.
3. **Duplicate warning says only "with the same amount"; "Go back" unclear (r2 steps 39, 40): not fixed.** Same words and buttons at step 39 (screen-11).
4. **Save message covers the Save button, follows me to the Dashboard, doesn't say what was saved (r2 steps 26, 27, 28): partly fixed.** It now sits above the Save button (screen-9), but it covers the Station field instead, still says nothing about the date, litres or amount, and was still on screen on the Dashboard at step 28 (gone by step 29).
5. **Date button half hidden under the tabs after scrolling (r2 steps 24, 25, 27): not fixed.** Same at step 24 (screen-8) and after saving at step 27 (screen-9).
6. **"Last full tank" shows 6 dic though the latest full tank was 22 dic (r2 steps 28, 29): not fixed.** Same wording at step 28 (screen-10).
7. **Price per litre with 2 decimals on the new entry, 3 on the others (r2 steps 58, 59): not fixed.** "1,82 EUR/L" against "1,809", "1,838", "1,728" (step 58, screen-24).

Still can't tell, as in round 2: whether Undo puts a deleted entry back in its place and what the delete message says, because the delete steps (44 to 52) never ran with the duplicate box open.

```json
[
  {"title": "Cost per km shows 0,10 EUR/km, low because of the missed fill-up (real cost about 0,13 EUR/km from 7,4 L/100 km x 1,80 EUR/L); the missed-fill-up note only mentions spending, and only two decimals are shown", "where": "Dashboard, spending block (Monthly), Cost per km card", "steps": [28, 29], "severity": 2, "kind": "data", "suggestion": "Either show the note as covering cost per km too, or work cost per km out from fuel economy x average price when a fill-up was missed; show three decimals as before (0,134)."},
  {"title": "Typed values and hint still use a decimal point while app-filled values use a comma; date picker still in English with Sunday first", "where": "Log form (Fuel amount, Total paid, Price per L, hint 'like 42.5'), date picker", "steps": [3, 11, 19, 24], "severity": 2, "kind": "wording", "suggestion": "Use the phone's locale (es-ES) in typed values, hints and the date picker: comma decimals, Spanish month and day names, Monday first; accept a decimal comma when typing."},
  {"title": "Dashboard label reads 'Based on since 1 nov · 4 fill-ups'", "where": "Dashboard, spending block", "steps": [28, 29], "severity": 1, "kind": "wording", "suggestion": "Say 'Based on 4 fill-ups since 1 nov'."},
  {"title": "Duplicate warning says only 'with the same amount' and 'Go back' doesn't say what happens to the typed entry", "where": "'Already logged?' dialog", "steps": [39, 40], "severity": 1, "kind": "wording", "suggestion": "Show the matching entry's details (date, litres, total, odometer, station) and label the buttons by outcome, e.g. 'Don't save' / 'Save anyway'."},
  {"title": "Save message no longer covers Save but now covers the Station field, still doesn't say what was saved, and is carried onto the Dashboard", "where": "Log screen save message; Dashboard", "steps": [26, 27, 28], "severity": 1, "kind": "usability", "suggestion": "Include date, litres and total in the message, keep it clear of the form fields, and dismiss it when leaving the Log tab."},
  {"title": "Date button scrolls half under the tab bar, so the chosen date can't be read", "where": "Log form, after filling Station and after Save", "steps": [24, 25, 27], "severity": 1, "kind": "visual", "suggestion": "Keep the date readable when the form scrolls, e.g. a fixed summary line or not letting the button sit half under the tabs."},
  {"title": "'Last full tank' shows 6 dic though the latest full tank was 22 dic (skipped for economy)", "where": "Dashboard, Last full tank card", "steps": [28, 29], "severity": 1, "kind": "wording", "suggestion": "Call it 'Last measured tank', or add a line saying the latest full tank was skipped because of a missed fill-up."},
  {"title": "Price per litre shown with 2 decimals on the new entry and 3 decimals on older entries", "where": "History cards", "steps": [58, 59], "severity": 1, "kind": "visual", "suggestion": "Use the same number of decimals for price per litre on every card."}
]
```
