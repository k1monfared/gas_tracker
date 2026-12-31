# Feedback: p05-ana (round 1)

**Who I am:** Ana, 38, sales rep in Valencia. I drive a lot for work and I am bad at logging; I only had 3 fill-ups in the app (1 nov, 18 nov, 6 dic).

**What I set out to do:**
- Log last Tuesday's fill-up (22 dic: 41,20 L, 74,98 EUR, Repsol, odometer 14390) with the right date (S1.6).
- Mark that I forgot to log one before it, so I do not get a silly consumption number (S1.5).
- See the app stop my typing mistakes (S1.8).
- I then logged it twice by accident, deleted the duplicate, panicked, used Undo and deleted again (S3.3).

## What happened

**1. Logging a past date (S1.6): succeeded.** Step 3 opened the calendar, step 5 picked Tuesday 22, step 6 OK. The button changed to "Date: mar, 22 dic 2026" (screen-3). The odometer hint said "last logged: 13.337 km", which is right: 6 dic is the fill-up before the 22nd. The date stayed on the 22nd through all my errors (the history at step 41 shows "mar, 22 dic 2026").

**2. Mistakes caught (S1.8): succeeded.** At step 9 I typed 1439 instead of 14390, and right away the field said "lower than the last logged reading (13.337 km)". That is exactly what I needed to see. At step 11 I tapped Save with no litres and it refused: "enter the amount of fuel, like 42.5" (screen-4). One snag: when Save failed at step 11, the screen jumped down to the fuel field, so the odometer error was no longer on screen. The only red thing I could see was the fuel amount. I had noticed the odometer error a moment earlier, but someone in a hurry would fix the litres and then wonder why it still won't save. After I fixed the odometer (step 14) the app worked out "1053 km" driven by itself (screen-5). After I typed 41.2 L it filled in "1.82" EUR/L (screen-7). 74,98 / 41,2 = 1,82, so that's correct.

**3. Missed fill-up (S1.5): succeeded.** I ticked "I forgot to log a fill-up before this one" (step 22, screen-8) and saved (step 26). The message said "Fill-up saved. Fuel economy for this stretch is skipped because a fill-up was missed." (screen-9). In History the entry says "After a missed fill-up" and shows no L/100 km. Good: 41 L over 1053 km would have come out as about 3,9 L/100 km, which is nonsense for my car. The dashboard (step 29, screen-10) still shows 7,4 L/100 km overall and 7,3 for the last full tank (6 dic). I checked: 29,23 L / 396 km = 7,38 and 37,02 L / 504 km = 7,35, combined 66,25 / 900 = 7,36. So the new entry did not spoil anything. "Spent this month: 141,94 EUR" = 66,96 + 74,98. Correct.

**4. Duplicate, delete, undo (S3.3): partly succeeded. The app did what I tapped, but I ended up keeping the worse copy.**
- At steps 31 to 39 I entered the same fill-up again because I wasn't sure the first one went in. That was my own fault: the save message had been on screen. But the app took it without a word. Same date, same odometer 14390, same 41,2 L and 74,98 EUR. The distance field even showed "0" km (step 35) and still nobody asked "you already logged this?". History then showed "5 fill-ups · 323,64 EUR" and "216,92 EUR spent" in December, with my money counted twice (screen-12).
- The two cards were not the same: the first one had "1.053 km driven · Repsol", and the second had no station and no distance.
- Step 44: I deleted the top card. That was the complete one with Repsol. The message "Deleted the fill-up from mar, 22 dic 2026." with Undo appeared (screen-13). Totals went back to 4 fill-ups and 248,66 EUR, which is correct.
- Step 47: Undo brought it back. But now the order was **swapped**: the incomplete copy was on top and the Repsol one was second (screen-14). Both say "mar, 22 dic 2026" and both look the same at a glance.
- Step 50: I told myself "delete the second one this time" and tapped the second Delete. Because of the swap, I deleted the **same complete entry again**. The copy that survived has no station and no "km driven" (screen-15, screen-16, and after restart screen-18). My worry that I'd deleted the wrong one came true, and the app gave me no way to tell them apart. The message only says "Deleted the fill-up from mar, 22 dic 2026.", which is the same for both.
- The totals and the dashboard are right after all this (4 fill-ups, 248,66 EUR, December 141,94 EUR, dashboard unchanged on screen-17). After the restart (step 57) everything was still there (screen-18). So no money numbers were corrupted. I just lost the station, and the remaining entry was saved with "0" as its distance.

No step failed because of a wrong label guess. Every control I looked for was where I expected.

## Where I got stuck or confused

- After Undo, the two "mar, 22 dic 2026" cards changed places (step 47). I picked "the second one" and deleted the one I meant to keep.
- "Deleted the fill-up from mar, 22 dic 2026." does not say which of two same-day fill-ups. The amount or the station would have helped.
- The app accepted a second fill-up at "Odometer 14.390 km" when the hint itself said "last logged: 14.390 km", and the distance field showed "0" (step 35). No warning at all.
- The dashboard's spending block says "Monthly spend 166,17 EUR", "Monthly distance 1.823 km" and "Cost per km 0,133 EUR/km" (screen-10). Those don't agree with each other: 1.823 km × 0,133 = about 242 EUR, not 166. I think the distance includes the 504 km driven before 6 dic, which is outside the "last 26 days", and the money doesn't include the fill-up I forgot. Either way, these numbers next to each other confuse me. Also, 166 EUR a month is too low, because I know there is a fill-up missing and the card doesn't say so.
- There are two cards both called "Fuel economy" on the same dashboard, one saying 7,4 and one saying 7,3 (screen-10), with nothing to say what period each covers.
- My phone is in Spanish, and the app shows "41,2 L" and "1,82 EUR/L" with commas. But the boxes I type in show "74.98" and "1.82" with points, and the hint says "like 42.5". The date picker is in English ("Select date", "Dec 31, 2026", weeks starting Sunday). The chart axis shows "141.9 / 124.3 / 106.7" with points. It's a mix.
- The "Fill-up saved..." message sits on top of the Save button (screen-9, screen-11) until I close it.

## What I liked

- The odometer warning appears the moment I type a wrong number and names the last reading. That's very useful when I'm holding a receipt in my other hand.
- The "I forgot to log a fill-up before this one" box is exactly what someone like me needs, and the explanation under it is clear. The save message confirms what it did.
- Price per litre is worked out for me.
- Undo after delete exists and the totals update right away.
- History grouped by month with "EUR spent" per month is easy to read.

## What I'd change (most important first)

1. Warn me when I'm saving something that looks like a duplicate (same date, same odometer or 0 km, same amount): "You already logged a fill-up on 22 dic at 14.390 km. Save anyway?"
2. Keep the list order stable after Undo. The restored entry should go back exactly where it was, so "the second one" means the same thing before and after.
3. Make same-day entries easy to tell apart. Show the station or "no station", the distance, maybe the time saved. Put the amount in the delete message: "Deleted 41,2 L · 74,98 EUR (Repsol) from 22 dic".
4. Make the spending block consistent. Distance, spend and cost per km should come from the same period. Say when a missed fill-up means the spend is probably higher than shown.
5. Label the two fuel economy cards ("all time", "last 26 days").
6. Use Spanish number formatting in the input boxes, hints, chart axis and date picker too, and accept "41,20" with a comma.
7. When Save fails, show a short summary at the top or scroll to the first error, not the last.

```json
[
  {"title": "Undo puts the restored entry in a different position, so the next delete hit the same entry again", "where": "History, after Undo on the delete message", "steps": [44, 47, 50], "severity": 3, "kind": "bug", "suggestion": "Restore the entry to its original position and keep a stable order for same-day entries (e.g. by time saved)."},
  {"title": "No duplicate warning for an identical fill-up (same date, same odometer, 0 km, same amount and cost)", "where": "Log screen, Save fill-up", "steps": [35, 39, 41], "severity": 3, "kind": "missing", "suggestion": "Before saving, warn when a fill-up on the same date with the same odometer or 0 km distance and the same amount already exists; offer Save anyway or Cancel."},
  {"title": "Same-day duplicate entries are hard to tell apart and the delete message does not say which one was deleted", "where": "History cards and delete message", "steps": [42, 44, 50], "severity": 2, "kind": "usability", "suggestion": "Show station or 'no station' and distance on every card, and put amount, cost and station in 'Deleted the fill-up from ...'."},
  {"title": "Surviving duplicate was stored with 0 km distance and no station; the complete entry was the one deleted", "where": "History, entry for 22 dic", "steps": [35, 50, 58], "severity": 2, "kind": "data", "suggestion": "Recompute the distance from the odometer when neighbouring entries change, or warn on a 0 km distance when saving."},
  {"title": "Monthly spend, monthly distance and cost per km don't agree (1.823 km x 0,133 EUR/km is about 242 EUR, not 166,17 EUR)", "where": "Dashboard, Monthly spending block", "steps": [29, 55], "severity": 3, "kind": "data", "suggestion": "Work out distance and spend over the same window (the distance seems to include the 504 km driven before the window started), and note that a missed fill-up means spend is under-counted."},
  {"title": "Two cards both labelled 'Fuel economy' show different values (7,4 and 7,3) with no period given", "where": "Dashboard", "steps": [29, 55], "severity": 2, "kind": "wording", "suggestion": "Label them 'Fuel economy, all time' and 'Fuel economy, last 26 days'."},
  {"title": "Mixed number and date formats for es-ES: input boxes, hints and chart axis use a decimal point; the date picker is in English with a Sunday start", "where": "Log form, date picker, Cost per month chart", "steps": [3, 19, 29], "severity": 2, "kind": "wording", "suggestion": "Format input values, hints, chart axis labels and the date picker with the phone's locale, and accept a decimal comma when typing."},
  {"title": "When Save fails, the screen scrolls to the last error and hides the odometer error above it", "where": "Log screen, Save fill-up with several errors", "steps": [11, 12], "severity": 2, "kind": "usability", "suggestion": "Scroll to the first invalid field, or show a short summary such as '2 fields need fixing: Odometer, Fuel amount'."},
  {"title": "Save confirmation covers the Save button and does not say what was saved", "where": "Log screen, save message", "steps": [26, 27, 39, 40], "severity": 1, "kind": "usability", "suggestion": "Include date, litres and cost in the message ('Saved 22 dic: 41,2 L, 74,98 EUR') and don't cover the Save button."}
]
```
