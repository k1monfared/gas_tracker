# Feedback: Noor (p09-noor), round 2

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

### Restoring the real backup: succeeded
- Step 24: the dialog now says "The backup has 34 fill-ups and this phone has 1. You can add the backup's fill-ups to your history, or replace your history with the backup." There are three buttons now: "Add to my history", "Replace" and "Cancel". That's exactly what I asked for last time.
- My script was written before this button existed, so at step 27 I tapped Cancel and at step 33 Replace. Seeing this screen as a real person, I'd have tapped "Add to my history" at step 26, and I wouldn't have had to type this morning's fill-up in again. Anyone would find it: it's the first button. Because I didn't press it, I can't say how it handles duplicates.
- Step 27: Cancel worked and nothing changed. Step 33: "Restored 34 fill-ups from the backup."
- Steps 35–39: "34 fill-ups · 2,685.07 EUR". That matches my file: the euro entries add up to 2,535.66, plus the two dollar fill-ups at about 68.73 and 80.68 EUR. Month totals match: Aug 2026 65.19, Jul 170.64 (76.83 + 93.81), Jun 104.96, May 174.11, Aug 2025 161.61 (73.36 + 88.25), Jul 2025 79.73, Jun 2025 89.12, May 2025 88.81. Per-tank figures match litres ÷ km: 7.7, 7.9, 7.6, 9.5, 8.4, 7.4, 7.2, 8.7, 8.2, 7.2.
- Sat 30 May 2026 (step 35): last time it showed an impossible "17.7 L/100 km". Now it shows "473.1 km driven | BP · Octane 98", with no economy at all. The wrong number is gone, but 41.9 L over 473.1 km is 8.9 L/100 km, and that tank was full with a trip reading. Nothing says why it's left blank.

### Dashboard after the restore: mostly right, one block doesn't add up
- Step 40: "Fuel economy, all time: 8.2 L/100 km". Last time it said 8.6. Adding up all litres and km for every fill-up that has a distance, I get 8.25. The 8.2 comes out if the 30 May tank is left out too. That's close enough and no longer misleading. The real problem is the blank on 30 May (see above).
- "Last full tank: 7.7 L/100 km, Wed, 19 Aug 2026" is right. "Spent this month: 0.00 EUR" was right at that point, before I logged today's fill-up.
- "Average price: 1.775 EUR/L". I get about 1.774 using my own conversion of the two dollar fill-ups, so that's fine.
- "Based on no data" is gone. Now it says "Based on last 6 months · 2 fill-ups", "Monthly spend 99.21 EUR" and "Monthly distance 751 km", both "Projected from your recent fill-ups", then "Fuel economy in this period 7.8 L/100 km" and "Cost per km 0.141 EUR/km". I checked these:
  - 7.8 and 0.141 come from 30 Jul + 19 Aug only: 87.8 L / 1,125.7 km = 7.8, and 159.00 EUR / 1,125.7 km = 0.141. Those are right for those two.
  - My last six months (July to December) have three fill-ups, not two: 4 Jul, 30 Jul and 19 Aug.
  - The cards don't agree with each other. 751 km a month × 0.141 EUR/km = 105.9 EUR, not 99.21.
  - Four of those six months are empty, and I really spent 235.83 EUR in them, about 39 a month. "99.21 EUR" a month for "last 6 months" reads as fact, and I can't tell how it was worked out.
- Step 40, screen 13: the "Cost per month (EUR)" chart now has month labels (Oct … Aug), and the shape matches my totals, including the Feb peak of about 178. But it still stops at August (latest value 65.19 EUR). September to December aren't on it, so it looks up to date when it isn't.

### Logging this morning's fill-up again after the restore: succeeded
- Steps 43–47: same numbers again, and Total paid came out as 70.31 again.
- Step 48: "Fill-up saved. This tank: 7.9 L/100 km." Last time this did nothing and my fill-up was lost. Now it works with the dollar fill-ups in my history. "Recent stations" also offered BP, Shell, Total and Circle K, which is a nice touch.
- Screen 14: the "Fill-up saved" message sits at the bottom, on top of the "Save fill-up" button. You can see the purple edge of the button under it.

### Making a new backup and checking it: succeeded
- Step 52: the suggested name is "gas-tracker-backup-2026-12-31.json". Dated, as I asked for.
- Step 53: "Backup saved with 35 fill-ups." That's the number I wanted to see (step 55).
- I opened the saved file. It has all 34 old fill-ups with the same dates, litres, km, costs, currencies, stations and octanes, including the one with no price (15 Sep 2024) and the one with no km (10 May 2026). It also has today's entry: 40.2 L, 512 km, 70.31 EUR, Circle K.
- Steps 56–57: after a restart, History says "35 fill-ups · 2,755.38 EUR". 2,685.07 + 70.31 = 2,755.38, and December 2026 shows 70.31 EUR. Everything survived.

## Round 1 issues: fixed or not

1. **Saving fails silently after restoring a backup with dollar fill-ups:** fixed. Step 48 saved with a message, and steps 53 and 57 confirm the fill-up is there.
2. **Restore can only replace, not add:** fixed. Steps 24 and 31 offer "Add to my history". I didn't press it, so I can't tell from this run how it merges. The dialog title still says "Replace your history?".
3. **A fill-up with no distance inflates overall fuel economy (8.6):** fixed. Step 40 shows 8.2; my own figure is 8.25.
4. **The tank after the no-distance fill-up showed 17.7 L/100 km:** partly fixed. Step 35: the wrong number is gone, but the field is now blank with no reason given, although 8.9 can be worked out.
5. **Restore dialog doesn't show what's in the backup:** not fixed. Steps 24 and 31 show only the count, with no date range, units or currencies. Step 59: I still have no way to check a file before choosing.
6. **Old banners stay pinned and outlive what they describe:** partly fixed. Success messages now pop up at the bottom and go away (step 12 → 15, step 33/35 → 36). But the broken-file error stayed pinned above the tabs through steps 17, 20, 22, 23, 24, 27 and 31, behind both restore dialogs, until the Replace in step 33 cleared it. After Cancel (step 27) there was still no "Restore cancelled" message, just the old broken-file text. In step 22 the banner also pushed "Restore from backup" off the bottom of the screen.
7. **"Based on no data" right after restoring:** fixed as wording (step 40). The new projection numbers have their own problem; see the new issue below.
8. **Cost-per-month chart ends at the last month with data:** not fixed. Step 40, screen 13: it still ends at Aug with 65.19 EUR. Month labels are new, which helps.
9. **Backup file name has no date:** fixed (step 52).
10. **"1 fill-ups":** fixed. Step 20 says "1 fill-up · 70.31 EUR", and the dialog in step 24 says "this phone has 1".

## Where I got stuck or confused

- Step 40: "Based on last 6 months · 2 fill-ups" next to "Monthly spend 99.21 EUR". I count three fill-ups in that window, the cards don't multiply out (751 × 0.141 ≠ 99.21), and four of the six months are empty.
- Steps 24 and 31: the title "Replace your history?" over a choice whose first button is "Add to my history". For a second I thought adding wasn't the main option.
- Steps 17–31: "That file is not a Gas Tracker backup, or it is damaged. Nothing was changed." hung around at the top for the whole second restore attempt. When I cancelled in step 27, that old line was the only message on screen.
- Step 35: the 30 May entry has km but no L/100 km, and nothing says why.

## What I liked

- I can log after my restore now, and nothing got lost. That was the big one.
- "Add to my history" is there.
- The restore was faithful again. Every total I checked matches my file, and the new backup has everything, odd entries included.
- "Backup saved with 35 fill-ups." plus a dated file name is exactly the reassurance I wanted.
- Success messages no longer clutter every tab.
- "Recent stations" chips after the restore.

## What I'd change (most important first)

1. Make the monthly projection honest: count the fill-ups I can see in the window, make spend, distance and cost per km agree, and say when months in the window have no fill-ups at all, rather than projecting as if I'd kept driving.
2. Show what's in a backup before I commit: dates from–to, units, currencies.
3. Give the 30 May tank its 8.9 L/100 km, or say why it's skipped ("previous fill-up had no distance").
4. Clear the error banner when I start a new restore, and say "Restore cancelled. Nothing was changed." when I cancel.
5. Run the cost chart up to the current month, with empty months shown as gaps or zero.
6. Retitle the dialog, for example "Restore this backup?", now that there are two ways to do it.
7. Keep the "Fill-up saved" message from covering the Save button.

```json
[
  {"title": "Monthly projection numbers don't agree with each other and miscount the fill-ups in the window", "where": "Dashboard, Monthly spending section", "steps": [40], "severity": 3, "kind": "data", "suggestion": "Header says 'Based on last 6 months · 2 fill-ups', but 4 Jul, 30 Jul and 19 Aug 2026 all fall in July to December. 'Monthly distance 751 km' × 'Cost per km 0.141 EUR/km' = 105.9 EUR, not the 'Monthly spend 99.21 EUR' shown. Four of the six months are empty, and actual spend in the window was 235.83 EUR (about 39 a month). Count every fill-up in the window, derive spend and distance on the same basis, and say when the window has empty months instead of projecting as if driving continued."},
  {"title": "Full tank after a no-distance fill-up shows no fuel economy and no reason", "where": "History, Sat 30 May 2026 entry", "steps": [35], "severity": 2, "kind": "data", "suggestion": "The entry has its own trip distance (473.1 km) and litres (41.9 L), which gives 8.9 L/100 km. Show that figure, or if it is deliberately skipped, say why (for example 'Not worked out: previous fill-up had no distance'). Leaving it out also nudges the all-time figure to 8.2 instead of 8.25."},
  {"title": "Restore dialog still doesn't show what's in the backup", "where": "Replace your history? dialog", "steps": [24, 31, 59], "severity": 2, "kind": "missing", "suggestion": "Show the date range, units and currencies in the file (for example 21 Aug 2024 to 19 Aug 2026, km, L, EUR and USD), and how many fill-ups each choice would leave, so the person knows they picked the right file."},
  {"title": "Error banner stays pinned through the next restore, and Cancel gives no message", "where": "Top banner on Settings and History", "steps": [17, 20, 22, 23, 24, 27, 31], "severity": 2, "kind": "usability", "suggestion": "The broken-file error stayed above the tabs for the whole second restore attempt, behind both dialogs, and pushed 'Restore from backup' off screen in step 22. Clear it when a new restore starts, and after Cancel show 'Restore cancelled. Nothing was changed.'"},
  {"title": "Cost-per-month chart still ends at the last month with data, not at today", "where": "Dashboard, Cost per month chart", "steps": [40], "severity": 2, "kind": "data", "suggestion": "12 points running Sep 2025 to Aug 2026 (latest 65.19 EUR) on 31 Dec 2026. Plot the last 12 calendar months up to the current one, showing empty months as gaps or zero."},
  {"title": "Dialog title says 'Replace your history?' while offering to add", "where": "Replace your history? dialog", "steps": [24, 31], "severity": 1, "kind": "wording", "suggestion": "Use a neutral title such as 'Restore this backup?', since 'Add to my history' is now the first choice."},
  {"title": "'Fill-up saved' message covers the Save fill-up button", "where": "Log screen, bottom message", "steps": [48], "severity": 1, "kind": "visual", "suggestion": "Screen 14: the message bar sits over the purple Save button. Lift the button above the message, or show the message somewhere that doesn't hide a control."}
]
```
