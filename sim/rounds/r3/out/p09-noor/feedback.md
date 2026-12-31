# Feedback: Noor (p09-noor), round 3

**Who I am:** Noor, 36, graphic designer in Dublin. I've just moved to a new phone and installed Gas Tracker fresh. I use km, litres, euro and L/100 km.

**What I set out to do:**
1. Log this morning's Circle K fill-up before I forget.
2. Restore my two years of history from the backup I made on the old phone. I picked the wrong file first by mistake.
3. Make a new backup on this phone and check that it worked.

## What happened

### Logging this morning's fill-up (first time): succeeded
- Step 4: the welcome card already had km, L, EUR and L/100 km. One tap on "Save and start" and I was on the form.
- Steps 7–10: 512 km trip, 40.2 L, 1.749 EUR/L. "Total paid" filled itself in as 70.31. 40.2 × 1.749 = 70.31, correct.
- Step 12: "Fill-up saved. This tank: 7.9 L/100 km." 40.2 / 512 × 100 = 7.85, so 7.9 is right. Step 20: History said "1 fill-up · 70.31 EUR", with my Circle K entry shown correctly.

### Picking the wrong file: succeeded
- Step 17: broken-backup.json was refused with "That file is not a Gas Tracker backup, or it is damaged. Nothing was changed." Step 20: my 1 fill-up was still there. Good.
- That red message then stayed pinned above the tabs for the rest of the restore (more on this below).

### Restoring the real backup: succeeded
- Step 24: "The backup has 34 fill-ups and this phone has 1. You can add the backup's fill-ups to your history, or replace your history with the backup." Buttons: "Add to my history", "Replace", "Cancel".
- My script was written before "Add to my history" existed, so I tapped Cancel at step 27 and Replace at step 33. A real person looking at this screen would tap "Add to my history" at step 26: it's the first button and it says exactly what I wanted. So this run still doesn't show how adding handles my one existing fill-up.
- Step 27: Cancel left everything as it was, but nothing on screen said "cancelled". The only message was still the old broken-file one.
- Step 33: "Restored 34 fill-ups from the backup." The broken-file banner finally went away here.
- Steps 35–39: "34 fill-ups · 2,685.07 EUR". The euro fill-ups in my file add up to 2,535.66. The rest is the two dollar fill-ups converted, about 149.41 EUR, which is the same as last round. Month totals match my file: Aug 2026 65.19, Jul 2026 170.64 (76.83 + 93.81), Jun 2026 104.96, May 2026 174.11, Aug 2025 161.61 (73.36 + 88.25), Jul 2025 79.73, Jun 2025 89.12, May 2025 88.81. Per-tank figures match litres ÷ km: 19 Aug 7.7, 30 Jul 7.9, 4 Jul 7.6, 15 Jun 9.5, 19 Sept 2025 8.4, 26 Aug 7.4, 1 Aug 7.2, 7 Jul 8.7, 11 Jun 8.2, 22 May 7.2.
- Step 35: Sat 30 May 2026 still shows "473.1 km driven | BP · Octane 98" and no L/100 km. 41.9 L over 473.1 km is 8.9 L/100 km. Nothing says why it's missing.

### Dashboard after the restore: numbers now agree, wording doesn't
- Step 40 / screen 13: "Fuel economy, all time: 8.2 L/100 km". All litres ÷ all km with a distance gives me 8.24. Fine.
- "Last full tank: 7.7 L/100 km, Wed, 19 Aug 2026": right. "Spent this month: 0.00 EUR": right at that point, before I re-logged today. "Average price: 1.775 EUR/L": same as last time and close to my own 1.774.
- The spending block is new: "Based on since 30 Jul · 2 fill-ups", "Spend in view: 159.00 EUR", "Distance in view: 1,126 km", "Not enough history yet to estimate a monthly amount, so these are totals for the fill-ups in view.", "Fuel economy in this period: 7.8 L/100 km", "Cost per km: 0.141 EUR/km". I checked:
  - 93.81 + 65.19 = 159.00 ✓
  - 632.4 + 493.3 = 1,125.7 → 1,126 km ✓
  - 159.00 / 1,125.7 = 0.141 EUR/km ✓
  - (49.9 + 37.9) / 1,125.7 × 100 = 7.8 ✓
  - It says 2 fill-ups, and there are 2 since 30 Jul ✓

  So no more made-up monthly figure, and the cards finally agree with each other. That's a real improvement.
- But the wording is off. "Based on since 30 Jul" isn't a sentence. And "Not enough history yet" is a strange thing to tell me straight after I've loaded two years and 34 fill-ups. The real reason is that I haven't logged anything since August. I also had to work out for myself why the window starts on 30 Jul and not 4 Jul.
- The "Cost per month (EUR)" chart still ends at Aug ("12 points. Latest value 65.19 EUR"), with labels Oct … Aug. Today is 31 December, and September to December aren't on it. The shape matches my monthly totals (peaks around 178 in Feb, Apr/May and Jul).

### Logging this morning's fill-up again after the restore: succeeded
- Steps 43–47: same numbers. Total paid came out as 70.31 again.
- Step 48: "Fill-up saved. This tank: 7.9 L/100 km." "Recent stations" offered BP, Shell, Total and Circle K.
- Screen 14: the "Fill-up saved" bar now sits above the "Save fill-up" button, with a clear gap. The button isn't covered any more.

### Making a new backup and checking it: succeeded
- Step 52: suggested name "gas-tracker-backup-2026-12-31.json".
- Step 53: "Backup saved with 35 fill-ups." That's the number I wanted (step 55).
- I opened the saved file: 35 fill-ups, 33 in EUR and 2 in USD. The euro costs add up to 2,605.97, which is 2,535.66 + today's 70.31. Today's entry is there as 40.2 L, 512 km, 70.31 EUR, Circle K, full tank. The odd old entries are still in it.
- Steps 56–57: after a restart, History says "35 fill-ups · 2,755.38 EUR". 2,685.07 + 70.31 = 2,755.38, and December 2026 shows "70.31 EUR spent". Everything survived.

## Round 2 issues: fixed or not

1. **Monthly projection didn't agree with itself and miscounted the window:** fixed. Step 40: spend, distance, cost per km and economy all come from the same two fill-ups, and the count matches the "since 30 Jul" window. The new wording has its own problems (see below).
2. **30 May tank shows no fuel economy and no reason:** not fixed. Step 35: still only "473.1 km driven", with no 8.9 L/100 km and no explanation.
3. **Restore dialog doesn't show what's in the backup:** not fixed. Steps 24 and 31: still only "34 fill-ups", with no dates, units or currencies. Step 59: I still can't check a file before choosing.
4. **Error banner stays pinned through the next restore, and Cancel gives no message:** not fixed. The broken-file message sat above the tabs from step 17 to step 31, behind both restore dialogs (screen 7), and only went away at step 33. In step 22 it pushed "Restore from backup" off the bottom of the screen again. After Cancel (step 27, screen 8), there was still no "Restore cancelled", only the old error.
5. **Cost-per-month chart ends at the last month with data:** not fixed. Step 40 / screen 13: it still ends at Aug, latest value 65.19 EUR.
6. **Dialog title says "Replace your history?" while offering to add:** not fixed. Steps 24 and 31, screen 7.
7. **"Fill-up saved" message covers the Save button:** fixed. Step 48, screen 14: the message sits above the button now.

## Where I got stuck or confused

- Step 40: "Based on since 30 Jul · 2 fill-ups". It reads like a word went missing.
- Step 40: "Not enough history yet to estimate a monthly amount", right after "Restored 34 fill-ups". I have plenty of history. What I don't have is recent fill-ups.
- Steps 17–31: "That file is not a Gas Tracker backup, or it is damaged. Nothing was changed." stayed on screen through my whole second attempt with the right file. When I cancelled at step 27, that old line was the only message there.
- Steps 24 and 31: the title "Replace your history?" sits over a first button that says "Add to my history".
- Step 35: 30 May has km and litres but no L/100 km, and nothing says why.

## What I liked

- The spending numbers on the dashboard finally add up. I checked every one by hand and they're right. It no longer invents a monthly figure from four empty months.
- The restore was faithful again. Every month total and per-tank figure I checked matches my file.
- "Backup saved with 35 fill-ups." plus a dated file name. The saved file has everything, including today's entry.
- The "Fill-up saved" bar no longer sits on top of the Save button.
- Logging after the restore just works now, and "Recent stations" picked up my old stations.

## What I'd change (most important first)

1. Clear the broken-file error when I start a new restore, and say "Restore cancelled. Nothing was changed." when I cancel.
2. Show what's in a backup before I commit: dates from–to, units, currencies.
3. Give the 30 May tank its 8.9 L/100 km, or say why it's skipped ("previous fill-up had no distance").
4. Fix the spending wording: "Since 30 Jul · 2 fill-ups", and instead of "Not enough history yet", say something like "No fill-ups since 19 Aug, so these are totals, not a monthly estimate."
5. Run the cost chart up to the current month, with empty months shown as gaps or zero.
6. Retitle the dialog, for example "Restore this backup?".

```json
[
  {"title": "Broken-file error stays pinned through the next restore, and Cancel gives no message", "where": "Top banner on Settings and History; restore dialog", "steps": [17, 20, 22, 23, 24, 27, 31], "severity": 2, "kind": "usability", "suggestion": "'That file is not a Gas Tracker backup, or it is damaged. Nothing was changed.' stayed above the tabs from step 17 until the Replace in step 33, behind both restore dialogs (screen 7), and pushed 'Restore from backup' off screen in step 22. Clear it when a new restore starts, and after Cancel show 'Restore cancelled. Nothing was changed.'"},
  {"title": "Restore dialog still doesn't show what's in the backup", "where": "Replace your history? dialog", "steps": [24, 31, 59], "severity": 2, "kind": "missing", "suggestion": "Show the date range, units and currencies in the file (for example 21 Aug 2024 to 19 Aug 2026, km, L, EUR and USD), so the person can tell they picked the right file before choosing Add or Replace."},
  {"title": "Full tank after a no-distance fill-up shows no fuel economy and no reason", "where": "History, Sat 30 May 2026 entry", "steps": [35], "severity": 2, "kind": "data", "suggestion": "The entry has its own trip distance (473.1 km) and litres (41.9 L), which gives 8.9 L/100 km. Show that figure, or say why it's skipped (for example 'Not worked out: previous fill-up had no distance')."},
  {"title": "'Not enough history yet' shown right after restoring two years of fill-ups", "where": "Dashboard, Show spending section", "steps": [40], "severity": 2, "kind": "wording", "suggestion": "With 34 fill-ups back to Aug 2024, 'Not enough history yet to estimate a monthly amount' reads as wrong. The real reason is that there are no fill-ups since 19 Aug. Say that, for example 'No fill-ups since 19 Aug, so these are totals for 30 Jul to 19 Aug, not a monthly estimate', and make clear why the window starts on 30 Jul."},
  {"title": "Cost-per-month chart still ends at the last month with data, not at today", "where": "Dashboard, Cost per month chart", "steps": [40], "severity": 2, "kind": "data", "suggestion": "On 31 Dec 2026 the chart has 12 points labelled Oct to Aug, latest value 65.19 EUR. Plot the last 12 calendar months up to the current one, showing empty months as gaps or zero."},
  {"title": "Garbled header 'Based on since 30 Jul'", "where": "Dashboard, Show spending section", "steps": [40], "severity": 1, "kind": "wording", "suggestion": "Use 'Since 30 Jul · 2 fill-ups' or 'Based on fill-ups since 30 Jul · 2 fill-ups'."},
  {"title": "Dialog title says 'Replace your history?' while offering to add", "where": "Replace your history? dialog", "steps": [24, 31], "severity": 1, "kind": "wording", "suggestion": "Use a neutral title such as 'Restore this backup?', since 'Add to my history' is the first choice."}
]
```
