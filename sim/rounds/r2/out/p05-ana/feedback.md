# Feedback: p05-ana (round 2)

**Who I am:** Ana, 38, sales rep in Valencia. I drive a lot for work and I'm bad at logging. Before today I had 3 fill-ups in the app (1 nov, 18 nov, 6 dic).

**What I set out to do:** the same as last time.
- Log last Tuesday's fill-up (22 dic: 41,20 L, 74,98 EUR, Repsol, odometer 14390) with the right date (S1.6).
- Mark that I forgot to log one before it, so I don't get a silly consumption number (S1.5).
- See the app catch my typing mistakes (S1.8).
- Then, because I'm not sure the first one went in, enter it again, notice the double, delete one, panic, undo and delete again (S3.3).

## What happened

**1. Logging a past date (S1.6): succeeded.** Step 3 opened the calendar, step 5 picked Tuesday 22, step 6 OK. The button changed to "Date: mar, 22 dic 2026" (screen-3). The odometer hint said "last logged: 13.337 km", which is right: 6 dic is the fill-up before the 22nd. The date stayed on the 22nd through all my errors, and the saved entry is dated "mar, 22 dic 2026" (screen-24).

**2. Mistakes caught (S1.8): succeeded, and better than last time.** At step 9 I typed 1439 instead of 14390, and the field said "lower than the last logged reading (13.337 km)" right away. At step 11 I tapped Save with no litres. This time the screen did **not** jump away: both red messages were on screen together, the odometer one at the top and "enter the amount of fuel, like 42.5" under it (screen-4). That's what I wanted. After I fixed the odometer (step 14) the app filled in "1053" km driven (screen-5). 14.390 − 13.337 = 1.053, correct. Save at step 16 still refused because the litres were missing, and only the fuel field was red (screen-6), which is right. After I typed 41.2 at step 19 it filled in "1,82" EUR/L (screen-7). 74,98 / 41,2 = 1,82. Correct.

**3. Missed fill-up (S1.5): succeeded.** I ticked "I forgot to log a fill-up before this one" (step 22, screen-8), added Repsol and saved (step 26). The message said "Fill-up saved. Fuel economy for this stretch is skipped because a fill-up was missed." (screen-9). In History the entry shows "Odometer 14.390 km · 1.053 km driven", "After a missed fill-up · Repsol" and no L/100 km (screen-24). Good: 41 L over 1.053 km would come out at about 3,9 L/100 km, which is nonsense for my car.

The dashboard (step 28, screen-10) is still right where it matters: "Fuel economy, all time 7,4 L/100 km" (66,25 L / 900 km = 7,36), "Last full tank 7,3 L/100 km, dom, 6 dic 2026" (37,02 / 504 = 7,35), "Spent this month 141,94 EUR" (66,96 + 74,98), "Average price 1,80 EUR/L" (248,66 EUR / 138,12 L = 1,800). All correct. The monthly spending block still doesn't add up, though (see below).

**4. Duplicate, delete, undo (S3.3): the app stopped my mistake before it happened. The delete/undo part never ran.**
- Steps 31 to 38: I entered the same fill-up again: same date, odometer 14390 (distance "0" km), 41.2 L, 74.98 EUR, box ticked, no station.
- Step 39: on Save the app asked **"Already logged?"** with "You already have a fill-up on mar, 22 dic 2026 with the same amount. Save this one too?" and two buttons, "Go back" and "Save anyway" (screen-11).
- Steps 41 to 56 then all failed ("NOT FOUND"), because my plan expected to be in History deleting a double, and the dialog was still open. Screens 12 to 23 all show the same dialog. That's my script being out of date, not the app being broken.
- **What I'd really have done:** read the dialog and tapped **"Go back"**. That box answers the exact thing I was worried about at step 30 ("I can't tell if that went in"): it tells me the 22nd is already there. Then I'd have checked History, seen one entry, and had nothing to delete. Any person would find "Go back"; it's one of only two buttons, right in the middle of the screen.
- **Was the warning right?** Yes, completely. What I typed was the same fill-up: same day, same 41,2 L, same 74,98 EUR, same odometer, 0 km since the last one. It was a real duplicate, and the warning didn't block me: "Save anyway" was there if I had really filled up twice that day.
- After the restart at step 57, History shows "4 fill-ups · 248,66 EUR", December "141,94 EUR spent", and exactly one 22 dic entry: the complete one, with Repsol and 1.053 km driven (step 58, screen-24). The second entry I never confirmed was not saved. So my data is clean, and that's the main thing.
- Because I never got to delete or undo, this run can't show whether Undo still swaps the order or what the delete message says.

## Round 1 issues: fixed or not

1. **Undo puts the restored entry back in a different position (r1 steps 44, 47, 50): can't tell from this run.** Steps 44 to 50 never ran because the duplicate dialog was open.
2. **No duplicate warning for an identical fill-up (r1 steps 35, 39, 41): fixed.** Step 39 showed "Already logged?" with "Go back" / "Save anyway" (screen-11), and nothing was saved until I chose (step 58).
3. **Same-day entries hard to tell apart; delete message doesn't say which (r1 steps 42, 44, 50): can't tell from this run.** No delete happened. What I can see: the new card shows "1.053 km driven" and the station, but the older cards (6 dic, 18 nov, 1 nov) still show no distance (screen-24).
4. **Surviving duplicate stored with 0 km and no station (r1 steps 35, 50, 58): can't tell, and it didn't come up.** The duplicate never got saved, so the only 22 dic entry is the complete one (step 58). The form still shows "0" km at step 35 without a message of its own, but the duplicate warning caught it.
5. **Monthly spend, monthly distance and cost per km don't agree (r1 steps 29, 55): not fixed.** Now it says "Monthly spend 116,77 EUR", "Monthly distance 1.166 km", "Cost per km 0,134 EUR/km" (screen-10). 1.166 × 0,134 ≈ 156 EUR, not 116,77. Going the other way, 116,77 / 1.166 ≈ 0,100 EUR/km. The labels are clearer now ("Based on last 3 months · 4 fill-ups", "Projected from your recent fill-ups"), but the three numbers still contradict each other, and there's still no note that a missed fill-up makes the spend too low.
6. **Two cards both called "Fuel economy" with no period (r1 steps 29, 55): fixed.** Now "Fuel economy, all time", "Last full tank ... dom, 6 dic 2026" and "Fuel economy in this period" (screen-10).
7. **Mixed number and date formats for Spanish (r1 steps 3, 19, 29): partly fixed.** The chart axis now uses commas ("141,9 / 124,3 / 106,7", screen-10). But the boxes I typed in still show "74.98" and "41.2" with points, the hint still says "like 42.5" (screen-4), and the "Price per L" box the app filled in shows "1,82" with a comma right next to them (screen-8). The date picker is still English with Sunday first: "Select date", "Dec 31, 2026", "S M T W T F S" (screen-2). I didn't try typing a comma, so I can't say whether "41,20" is accepted.
8. **When Save fails, the screen scrolls to the last error and hides the odometer error (r1 steps 11, 12): fixed.** At step 11 both errors were visible together with the odometer at the top (screen-4).
9. **Save message covers the Save button and doesn't say what was saved (r1 steps 26, 27, 39, 40): not fixed.** "Fill-up saved. Fuel economy for this stretch is skipped because a fill-up was missed." still sits over the Save button (screen-9). It still doesn't say the date, litres or amount. It also followed me onto the Dashboard (step 28).

## Where I got stuck or confused

- The spending block (screen-10): "Monthly spend 116,77 EUR", "Monthly distance 1.166 km", "Cost per km 0,134 EUR/km". These can't all be true at once. My guess: the 0,134 is the honest figure (7,4 L/100 km × 1,80 EUR/L ≈ 0,133), and the 116,77 is low because the fill-up I forgot isn't in it. The gap of about 40 EUR a month is about one tank spread over the period. The card says nothing about that.
- "Already logged? ... with the same amount." Which amount, the litres or the euros? It would reassure me more if it showed what it matched: "22 dic · 41,2 L · 74,98 EUR · 14.390 km · Repsol". And "Go back": does it go back to the form and keep what I typed, or throw it away? I'd have tapped it anyway, but "Don't save" or "Keep editing" would be clearer.
- At step 24, when I wanted to check that the date was still the 22nd (step 25), the form had scrolled and the Date button was half hidden under the tabs. Only the bottom half of "Date: mar, 22 dic 2026" showed (screen-8). Same after saving (screen-9).
- "Last full tank: 7,3 L/100 km, dom, 6 dic 2026". My last full tank was the 22nd. I understand why it skips it, but the wording made me look twice.
- History shows the price per litre with 2 decimals on my new entry ("1,82 EUR/L") and with 3 decimals on the old ones ("1,809", "1,838", "1,728") (screen-24).
- Typing "74.98" and then seeing "1,82" appear in the box below it (screen-8) makes me wonder which separator I'm supposed to use.

## What I liked

- The "Already logged?" warning. It's exactly what I asked for last time, it came at the right moment, it didn't block me, and nothing was saved behind my back while it was open.
- When Save fails, I can now see every problem at once without hunting for it.
- The odometer warning still appears the moment I type a wrong number and names the last reading.
- "I forgot to log a fill-up before this one" still works well, and the History card now says "After a missed fill-up" next to the station and the km driven.
- The dashboard cards have real names now ("Fuel economy, all time", "Fuel economy in this period"), and the chart uses commas.
- All the money totals were right: 248,66 EUR, December 141,94 EUR, 1,80 EUR/L.

## What I'd change (most important first)

1. Make the spending block agree with itself. Monthly spend ÷ monthly distance should give the cost per km shown. When a fill-up was marked as missed, say that the spend is probably low, or estimate it from the cost per km.
2. Use Spanish formatting everywhere I type too: "74,98" and "41,2" in the boxes, "like 42,5" in the hint, and a Spanish date picker starting on Monday. Let me type a comma.
3. Put the details in the duplicate warning (date, litres, euros, odometer, station), and rename "Go back" to something that says what happens to what I typed.
4. Say what was saved in the save message ("Saved 22 dic: 41,2 L, 74,98 EUR"), and don't let it cover the Save button or follow me to other tabs.
5. Keep the Date button visible, or at least readable, when the form scrolls.
6. Small things: "Last full tank" could say "last measured tank", and show the same number of decimals for every price per litre in History.

```json
[
  {"title": "Monthly spend, monthly distance and cost per km still disagree (1.166 km x 0,134 EUR/km is about 156 EUR, not 116,77 EUR), with no note that a missed fill-up makes spend too low", "where": "Dashboard, spending block (Monthly)", "steps": [28, 29], "severity": 3, "kind": "data", "suggestion": "Derive cost per km from the same spend and distance shown, or explain the difference; when a fill-up is marked missed, flag the spend as under-counted or estimate the missing cost from cost per km."},
  {"title": "Input boxes and hint still use a decimal point while app-filled values use a comma; date picker still in English with Sunday first", "where": "Log form (Fuel amount, Total paid, Price per L, hint 'like 42.5'), date picker", "steps": [3, 11, 19, 24], "severity": 2, "kind": "wording", "suggestion": "Format typed values, hints and the date picker with the phone's locale (es-ES: comma decimals, Spanish month and day names, Monday first), and accept a decimal comma when typing."},
  {"title": "Duplicate warning says only 'with the same amount' and 'Go back' doesn't say what happens to the typed entry", "where": "'Already logged?' dialog", "steps": [39, 40], "severity": 1, "kind": "wording", "suggestion": "Show the matching entry's details (date, litres, total, odometer, station) and label the buttons by outcome, e.g. 'Don't save' / 'Save anyway'."},
  {"title": "Save message still covers the Save button, stays on screen when switching to Dashboard, and doesn't say what was saved", "where": "Log screen save message; Dashboard", "steps": [26, 27, 28], "severity": 1, "kind": "usability", "suggestion": "Include date, litres and total in the message, place it so it doesn't cover Save, and dismiss it when leaving the Log tab."},
  {"title": "Date button scrolls half under the tab bar while filling in the lower fields, so the chosen date can't be read", "where": "Log form, after filling Station and after Save", "steps": [24, 25, 27], "severity": 1, "kind": "visual", "suggestion": "Keep the date visible (for example a fixed summary line), or make sure the scrolled form doesn't cut the button in half under the tabs."},
  {"title": "'Last full tank' shows 6 dic though the latest full tank was 22 dic (skipped for economy)", "where": "Dashboard, Last full tank card", "steps": [28, 29], "severity": 1, "kind": "wording", "suggestion": "Call it 'Last measured tank', or add 'latest full tank skipped: missed fill-up before it'."},
  {"title": "Price per litre shown with 2 decimals on the new entry and 3 decimals on older entries", "where": "History cards", "steps": [58, 59], "severity": 1, "kind": "visual", "suggestion": "Use the same number of decimals for price per litre on every card."}
]
```
