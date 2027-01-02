# Feedback: Noor (p09-noor), round 1

**Who I am:** Noor, 36, graphic designer in Dublin. I've just moved to a new phone and installed Gas Tracker fresh. Units are km, litres, euro and L/100 km.

**What I set out to do:**
1. Log this morning's Circle K fill-up before I forget.
2. Restore my two years of history from the backup I exported on the old phone. I picked the wrong file first by mistake.
3. Make a new backup on this phone and check that it worked.

## What happened

### Logging this morning's fill-up (first time): succeeded
- Step 4: the welcome card already had km, L, EUR and L/100 km, which is exactly what I use. One tap on "Save and start" and I was on the log form.
- Steps 7–10: I typed 512 km in "Distance since last fill-up", 40.2 L and 1.749 EUR/L. The app filled in "Total paid" as 70.31 by itself. 40.2 × 1.749 = 70.31, so that's right.
- Step 12: "Fill-up saved. This tank: 7.9 L/100 km." 40.2 / 512 × 100 = 7.85, so that's right too. History (step 20) showed it correctly: 40.2 L · 70.31 EUR · 1.749 EUR/L, 512 km, Circle K.

### Picking the wrong file: succeeded
- Step 17: I picked broken-backup.json. A red banner said "That file is not a Gas Tracker backup, or it is damaged. Nothing was changed." That's exactly what I needed to hear. Step 20: History still had my 1 fill-up. Good.

### Restoring the real backup: succeeded, with friction
- Step 24: the dialog said "Replace your history? The backup has 34 fill-ups. Restoring it replaces the 1 fill-ups on this phone. Export a backup first if you want to keep them." It's honest, and 34 is the right count. But my only choices were "Cancel" and "Replace". I wanted to keep this morning's fill-up and add the old ones to it.
- Step 27: Cancel worked and nothing changed. Step 33: I gave in and tapped Replace. It said "Restored 34 fill-ups from the backup."
- Steps 35–39: History showed "34 fill-ups · 2,685.07 EUR". I checked this against my backup file. The euro entries add up to 2,535.66. The two fill-ups I paid in dollars convert to 68.73 and about 80.68 EUR. That makes 2,685.07, so the total is right. The month totals I checked were all right: Aug 2026 65.19, Jul 2026 170.64 (76.83 + 93.81), Jun 104.96, May 174.11, Oct 2025 104.43, Sep 71.97, Aug 2025 161.61. So were the per-tank figures: 7.7, 7.9, 7.6, 9.5, 8.7, 8.5, 8.4 and 7.4 L/100 km all match litres ÷ km. The dollar fill-up shows "74.71 USD · 1.55 USD/L ≈ 68.73 EUR", which is clear.
- My Circle K fill-up from this morning was gone, as the dialog had warned.

### Logging this morning's fill-up again after the restore: FAILED, and I lost it
- Steps 43–47: I typed the same thing again (512 km, 40.2 L, 1.749, Circle K). Total paid filled in as 70.31 again.
- Step 48: I tapped "Save fill-up" and nothing happened on screen. No "saved" message and no error. The form just sat there with my numbers still in it (screens 14 and 15). The test rig recorded `IllegalArgumentException: mixed currencies in dataset: [EUR, USD]`. So the app fell over because my restored history has two fill-ups paid in dollars. On a real phone I'd expect a crash or a frozen screen.
- Step 57: after reopening the app, History still said "34 fill-ups". The new fill-up was never saved. So this morning's fill-up is now lost for good: once by the Replace, and again by the failed save.

### Making a new backup: partly succeeded
- Step 53: Export backup worked. It said "Backup saved with 34 fill-ups." That's honest given that my new fill-up never saved. I opened the exported file afterwards. It has the same 34 fill-ups as my old backup, with the same dates, litres, km, costs, currencies, stations and octanes, including the one with no km and the one with no price. So the backup itself is trustworthy.
- I had hoped it would say 35, which it couldn't because of the failed save. The suggested file name was "gas-tracker-refills.json", with no date in it, so on my laptop it will be hard to tell which backup is which.

### Dashboard after the restore: numbers partly misleading
- Step 40: "Fuel economy 8.6 L/100 km". When I do the sum myself (all litres ÷ all km, leaving out the first fill-up), I get about 8.3. The 8.6 only comes out if I count the 56.6 L from the 10 May 2026 Mobil fill-up but none of its km. That entry has no distance in my backup; I must have forgotten the trip reading that day. That fill-up shouldn't drag my average up.
- Step 57: the next full tank, Sat 30 May 2026 (41.9 L, 473.1 km driven), shows "17.7 L/100 km". 41.9 / 473.1 × 100 = 8.9. My car has never done 17.7. That's a wrong number sitting in my history, and probably the same gap again.
- "Spent this month 0.00 EUR" was technically right after my fill-up vanished. But under "Monthly" it said "Based on no data", with dashes for "Spend in view", "Distance in view", "Fuel economy" and "Cost per km". I had just restored two years of data, so that reads as if the restore didn't work. It only means December is empty, but it doesn't say so.
- The "Cost per month (EUR)" chart has 12 points ending at August (65.19). My own totals for Sep 2025 to Aug 2026 match its shape, including the peak of 177.8 in Feb 2026. But the four empty months up to December just aren't on it, so the chart looks as if it's up to date when it stops in August.

## Where I got stuck or confused

- Step 48: "Save fill-up" did nothing at all. No message, and the fill-up was not saved. This is the worst one.
- Step 24: "Restoring it replaces the 1 fill-ups on this phone." I wanted a third button to add the backup to what's here. Also "1 fill-ups" should be "1 fill-up".
- Steps 17–33: the red "That file is not a Gas Tracker backup, or it is damaged. Nothing was changed." banner stayed pinned above the tabs while I went to History and back to Settings. It was still there behind the next restore dialog (screens 7 and 9) and after I cancelled (screen 8). After my Cancel there was no message about the Cancel itself, just the old one about the broken file. For a moment I wasn't sure which file "Nothing was changed" was about.
- Steps 33–53: in the same way, "Restored 34 fill-ups from the backup." stayed at the top of every tab, including the Log form, until I restarted. Banners at the top push the tab bar down, and the "Restore from backup" button scrolled out of view in step 17.
- Step 40: "Based on no data" on a dashboard full of history.

## What I liked

- The first fill-up took seconds, and Total paid worked itself out from litres × price.
- The broken file was refused clearly with "Nothing was changed", and my data really was untouched.
- The restore dialog told me the count in the backup (34) and what would be replaced, before anything happened. Cancel really did cancel.
- The restored history was faithful. Every month total and per-tank figure I checked matched my file, and the dollar fill-ups show both the dollar price and the euro conversion.
- The exported backup contains everything, including the odd entries with a missing price or distance.

## What I'd change (most important first)

1. Saving a fill-up must never fail silently, and it must work after restoring a backup that has fill-ups in another currency. Mine has two in USD. Right now I can't log anything at all after my restore.
2. Give me "Add to my history" as well as "Replace" when restoring, so a fill-up I logged on the new phone isn't thrown away.
3. A fill-up with no km (10 May 2026) shouldn't count toward fuel economy. Right now it pushes my average to 8.6 instead of about 8.3 and makes the next tank read 17.7 L/100 km instead of 8.9. Either skip that stretch, as you do for "I forgot to log a fill-up", or ask me for the missing km.
4. In the restore dialog, show what's in the file before I commit: the date range (Aug 2024 – Aug 2026), units and currency. Then I'd know I picked the right file.
5. Clear the old banner when I do something new, or let it time out. Say "Restore cancelled, nothing changed" when I cancel.
6. On the dashboard, say "No fill-ups in December yet" instead of "Based on no data", and show empty months on the chart up to today.
7. Suggest a backup file name with the date in it, like gas-tracker-backup-2026-12-31.json.
8. Fix "1 fill-ups" in the dialog and the History header.

```json
[
  {"title": "Saving a fill-up fails silently after restoring a backup that contains other-currency fill-ups", "where": "Log screen, Save fill-up", "steps": [48, 49, 57], "severity": 4, "kind": "bug", "suggestion": "Saving must work when history holds fill-ups in several currencies (the restored backup has two USD entries). The rig recorded IllegalArgumentException: mixed currencies in dataset: [EUR, USD]. Convert to the home currency or skip unconvertible entries in whatever summary runs on save, and if a save ever fails, show an error and keep the form."},
  {"title": "Restore can only replace, not add, so a fill-up logged on the new phone is lost", "where": "Replace your history? dialog", "steps": [24, 27, 31, 33], "severity": 3, "kind": "missing", "suggestion": "Offer 'Add to my history' (merge, skipping exact duplicates) next to 'Replace', and say how many fill-ups each choice would leave."},
  {"title": "A fill-up with no distance inflates overall fuel economy", "where": "Dashboard, Fuel economy card", "steps": [40], "severity": 3, "kind": "data", "suggestion": "Shows 8.6 L/100 km; litres over km for entries that have a distance gives about 8.3. The 56.6 L from the 10 May 2026 entry, which has no km, is counted without its distance. Leave fuel without a distance out of the economy figure, as for a missed fill-up."},
  {"title": "Tank after a no-distance fill-up shows an impossible 17.7 L/100 km", "where": "History, Sat 30 May 2026 entry", "steps": [57], "severity": 3, "kind": "data", "suggestion": "41.9 L over 473.1 km is 8.9 L/100 km. When the previous fill-up has no distance, either use this entry's own trip distance and litres, or skip economy for it and say why."},
  {"title": "Restore dialog does not show what is in the backup", "where": "Replace your history? dialog", "steps": [24, 31], "severity": 2, "kind": "missing", "suggestion": "Show the date range, units and currencies of the file (for example 21 Aug 2024 to 19 Aug 2026, km, L, EUR and USD) so the person can tell they picked the right file before replacing."},
  {"title": "Old status banners stay pinned above the tabs and outlive the action they describe", "where": "Top banner on every tab", "steps": [14, 17, 20, 24, 27, 33, 42, 47], "severity": 2, "kind": "usability", "suggestion": "Clear or replace the banner when a new action starts (opening the picker, cancelling a dialog, switching to Log), or let it time out. After Cancel, say 'Restore cancelled. Nothing was changed.'"},
  {"title": "Dashboard says 'Based on no data' right after restoring two years of history", "where": "Dashboard, Monthly spending section", "steps": [40], "severity": 2, "kind": "wording", "suggestion": "Name the period: 'No fill-ups in December 2026 yet.' Optionally offer to jump to the last month with data."},
  {"title": "Cost-per-month chart ends at the last month with data, not at today", "where": "Dashboard, Cost per month chart", "steps": [40], "severity": 2, "kind": "data", "suggestion": "The 12 points run Sep 2025 to Aug 2026 and leave out Sep to Dec 2026. Plot the last 12 calendar months up to the current one, with empty months shown as zero or as gaps, and label the x axis with months."},
  {"title": "Suggested backup file name has no date", "where": "Export backup save dialog", "steps": [52], "severity": 1, "kind": "usability", "suggestion": "Suggest gas-tracker-backup-YYYY-MM-DD.json so several backups can be told apart."},
  {"title": "'1 fill-ups' plural", "where": "Replace your history? dialog and History header", "steps": [20, 24], "severity": 1, "kind": "wording", "suggestion": "Use proper plural forms: '1 fill-up'."}
]
```
