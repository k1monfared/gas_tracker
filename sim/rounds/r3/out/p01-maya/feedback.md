# Feedback: p01-maya (round 3)

**Who I am:** Maya, 34, a nurse in Toronto. I commute about 40 km a day and fill up most weeks at Costco on the way home. I use km, litres and CAD, and I've logged about a year of fill-ups in this app.

**What I set out to do:** the same evening as before. Log tonight's fill-up from the receipt (48.370 L, $70.18, odometer 109,257) before bed (S1.2), check that it saved and see what this tank came to (S1.9), find out what I spend on gas in a month and in a year so I can tell my partner (S2.2), and scroll back through my history (S3.1).

## What happened

Every step went through. Nothing failed because a label was wrong, and no new warning or dialog came up.

**1. Logging tonight's fill-up (S1.2): succeeded, quick.**
- Step 0 / screen-1: date already "Thu, Dec 31, 2026", odometer box says "last logged: 108,695 km", and "Save fill-up" is pinned at the bottom.
- Step 4 / screen-2: I typed 109257 and "Distance since last fill-up" filled itself in as 562 km. Correct (109,257 - 108,695).
- Step 7 / screen-2: 48.37 L and 70.18 gave "Price per L 1.451 CAD/L, worked out from the amount and total". Correct (70.18 / 48.37 = 1.4509), and it matches the Costco sign.
- Step 10: tapping Costco set the station (screen-3 shows "Station: Costco"). But on screen-1 and screen-2 the Station box and the recent-station buttons aren't visible. They're under the pinned Save bar, and you only see the top edge of the Station box. In real life I'd have had to scroll down first. I would have, because I know they're there, but a first-timer could easily miss them.
- Steps 11 and 12 / screen-3: "More details" opened Octane and I typed 87.
- Step 14: saved with one tap.

**2. Seeing that it saved and what the tank came to (S1.9): succeeded.**
- Step 14 / screen-4: "Fill-up saved. This tank: 8.6 L/100 km." Correct: 48.37 / 562 x 100 = 8.61.
- The form emptied and More details closed, but the form stayed scrolled down. The top of screen-4 is the "Distance since last fill-up" box, not "Log a fill-up" with the date and odometer. Next week I'd open Log halfway down the form, same as last time.

**3. Monthly and yearly spend (S2.2): succeeded. One number changed that shouldn't have.**
- Step 17 / screen-5, top tiles: "Fuel economy, all time 8.9 L/100 km", "Last full tank 8.6 L/100 km, Thu, Dec 31, 2026", "Spent this month 147.33 CAD" (77.15 + 70.18), "Average price 1.614 CAD/L" (3,056.05 / 1,893.06 L). All correct.
- Monthly view: "Based on since 5 Oct · 10 fill-ups", "Monthly spend 215.33 CAD, Projected from your recent fill-ups", "Monthly distance 1,562 km", "Fuel economy in this period 8.8 L/100 km", "Cost per km 0.138 CAD/km".
  - I checked these against my history. From Oct 5 to tonight is 87 days and 4,464 km (104,793 to 109,257). The money is 615.47 CAD, which is every fill-up since Oct 5 except the Oct 5 one itself. That works out to 215.33 CAD and 1,562 km a month. Economy 8.8 is right (393.31 L / 4,464 km). Cost per km 0.138 now matches the two tiles above it (215.33 / 1,562 = 0.1379). Good.
  - It's better that it now says where the window starts. But "Based on since 5 Oct" isn't a sentence. And when I add up what I spent since Oct 5 the way I'd naturally do it (all of October, November and December: 274.98 + 244.18 + 147.33 = 666.49) and spread that over the 87 days, I get about 233 a month, not 215.33. The difference is the 51.02 I paid on Oct 5, which the app leaves out. It counts that fill-up in "10 fill-ups" but not in the money, and nothing on screen says so.
- Step 22 / screen-7, Yearly view: "Based on last year · 41 fill-ups", "Past year spend 3,056.05 CAD", "Past year distance 20,648 km" (88,609 to 109,257), "Fuel economy in this period 8.9 L/100 km". All correct. 3,056.05 is still the number I'll tell my partner.
  - **"Cost per km 0.148 CAD/km" is new.** Last round, with exactly the same fill-ups, this said 0.144. Now it's just 3,056.05 / 20,648. That includes the 88.22 I paid on Jan 5, and that tank was for driving I did before Jan 5, outside these 20,648 km. Without it, it's 2,967.83 / 20,648 = 0.144. The Monthly view right next to it leaves out its first tank (that's why it's 0.138), and the "Fuel economy in this period 8.9" on the same Yearly card also leaves out the Jan 5 litres. If it included them I'd get 9.2. So the two views now work out cost per km in two different ways, and my yearly cost per km went up about 3% when nothing about my driving changed. If I were comparing this to what my partner's car costs, I'd be quoting a slightly wrong number.
- Charts, steps 17 to 29 (screen-5, 6, 7, 8):
  - "Cost per month (CAD)": the month labels now sit right under their points. "Feb" is under the second point (about 216), "Jun" under the 310 peak, "Dec" under 147. January's 337 is the unlabelled first point, which is fine. I checked the shape against my month totals and it matches (Jun 310 > Aug 298 > Jul 287, Sep dips to 231, Oct 275).
  - "Fuel economy per tank" and "Price per L": the last label now reads "31 Dec" in full. The highs and lows match my history (9.44 for the Sep 7 tank, 8.31 for Aug 6, price 1.71 to 1.45). Both charts still start at my May 20 tank with no label saying so, though. The first date shown is "30 Jun". In the Yearly view (screen-7), which says "last year", that's misleading. I'd assume I was looking at the whole year.
- Every screen this round: the tab at the top reads "Dashboarc". The "d" is cut off (screen-1 to screen-15). Last round it read "Dashboard" in full.

**4. Scanning history (S3.1): succeeded.**
- Step 31 / screen-10: "41 fill-ups · 3,056.05 CAD" at the top. "December 2026 147.33 CAD spent", "November 2026 244.18 CAD spent" (64.33 + 58.53 + 56.87 + 64.45), "June 2026 310.18 CAD spent", "January 2026 337.43 CAD spent" (88.22 + 88.12 + 77.60 + 83.49). All correct.
- Spot checks of per-tank L/100 km, all right: Dec 31 8.6, Dec 11 8.8 (50.53 / 573 km), Nov 30 9.1, Jul 12 8.3, Jun 30 9.4, Feb 9 8.9, Jan 13 9.2.
- Same small things as before:
  - "562 km driven" appears only on tonight's card.
  - The Jan 5 card has no L/100 km and doesn't say why (screen-12).
  - Decimals aren't consistent: "1.57 CAD/L" on Nov 15, and "49.4 L · 83.49 CAD · 1.69 CAD/L" on Jan 30, next to "1.564 CAD/L" and "48.37 L".
- Steps 43 and 44 / screen-14: "Edit" opened "Editing the fill-up from Thu, Dec 31, 2026" with everything as I typed it, and "Cancel editing" next to "Save changes". I'd have tapped "Cancel editing". My script tapped the History tab instead (step 46), which simply went back to my list with nothing changed. I didn't go back to Log, so I can't say whether edit mode was still on.

## Round 2 issues: fixed or not

1. **Cost per month chart month labels shifted off their points: fixed.** Steps 17, 22 / screen-5, screen-7: each label sits under its own point. "Feb" is under the second point, "Dec" under the last.
2. **Per-tank charts: last date clipped to "31 D", chart start not shown: half fixed.** Steps 20, 25, 29 / screen-6, screen-8: the last label now reads "31 Dec". Not fixed: nothing shows that the chart starts at May 20, and the first label is "30 Jun", even in the Yearly view (screen-7).
3. **Monthly projection label doesn't explain the 215.33: partly fixed.** Steps 17, 27 / screen-5: it now says "since 5 Oct", so I can see the window. But the wording "Based on since 5 Oct" is broken, and it still doesn't say that the Oct 5 fill-up is counted in "10 fill-ups" but left out of the money. That's why my own sum comes to about 233 a month.
4. **Monthly cost per km didn't match the tiles: fixed.** Steps 17, 27: 0.138, which equals 215.33 / 1,562. (But see the new Yearly cost per km issue below.)
5. **Log form stays scrolled down after saving: not fixed.** Step 14 / screen-4: the top of the screen is "Distance since last fill-up".
6. **Recent station buttons not visible without scrolling: not fixed.** Steps 0 to 8 / screen-1, screen-2: the Station box is still hidden behind the Save bar, and the buttons are below it.
7. **History card inconsistencies: not fixed.** Steps 31, 36 / screen-10, screen-12: km driven only on the newest card, nothing said on the Jan 5 card, "1.57", "1.69", "49.4".

## Where I got stuck or confused

- "Cost per km 0.148 CAD/km" in the Yearly view. Same fill-ups, and last time it was 0.144. The Monthly view and the economy tile on the same card don't count the first tank, so this one shouldn't either.
- "Based on since 5 Oct · 10 fill-ups": broken wording, and my own Oct 5 to Dec 31 spending (666.49) doesn't lead to 215.33 unless I know the Oct 5 money is left out.
- The per-tank charts in the Yearly view start in late May without saying so.
- "Dashboarc" on the tab bar.

## What I liked

- Logging is fast: distance and price per litre fill themselves in, Save is always at the bottom, and "Fill-up saved. This tank: 8.6 L/100 km." tells me what I wanted straight away.
- The cost-per-month chart is finally readable. The labels are under the right months.
- The monthly tiles agree with each other now, and the window is named.
- The Yearly totals (3,056.05 CAD, 20,648 km, 41 fill-ups) and the History month totals are all exactly right.
- "Cancel editing" is clear.

## What I'd change

1. Work out the Yearly cost per km the same way as Monthly and as the economy tile: leave out the first tank's money (2,967.83 / 20,648 = 0.144). Or, if you count it, say so. Either way, don't let the same data give a different number from one version to the next without saying why.
2. Fix the wording to something like "Since Oct 5 (87 days) · 9 tanks", and say that the Oct 5 fill-up paid for driving before the window.
3. Show where the per-tank charts start, or chart the whole year in the Yearly view.
4. Make the "Dashboard" tab fit again.
5. Scroll the Log form back to the top after saving.
6. Bring the Station box and the recent-station buttons up where I can see them without scrolling.
7. History polish: km driven on every card, "first fill-up" on the oldest one, consistent decimals.

```json
[
  {"title": "Yearly 'Cost per km' changed from 0.144 to 0.148 with the same data; it now charges the first tank's money to the year's distance, unlike the Monthly view and the economy tile on the same card", "where": "Dashboard, Yearly view", "steps": [22, 25], "severity": 2, "kind": "data", "suggestion": "Leave out the first fill-up's cost, as Monthly does and as 'Fuel economy in this period' does with its litres: 2,967.83 CAD / 20,648 km = 0.144 CAD/km."},
  {"title": "Monthly window label reads 'Based on since 5 Oct' and counts the Oct 5 fill-up in '10 fill-ups' while leaving its money out, so my own sum (about 233 a month) doesn't match 215.33", "where": "Dashboard, Monthly view", "steps": [17, 27], "severity": 1, "kind": "wording", "suggestion": "Use correct wording such as 'Since Oct 5 (87 days) · 9 tanks', or add a short note that the first fill-up in the window paid for earlier driving and isn't counted."},
  {"title": "Per-tank charts start at May 20 with no label saying so, even in the Yearly view; first label shown is '30 Jun'", "where": "Dashboard, Fuel economy per tank and Price per L charts", "steps": [20, 22, 25, 29], "severity": 1, "kind": "visual", "suggestion": "Label the first point's date, title the chart 'last 26 tanks', or show the full year in the Yearly view."},
  {"title": "Dashboard tab label is clipped to 'Dashboarc' on every screen (was shown in full last round)", "where": "Top tab bar", "steps": [2, 17, 32, 44], "severity": 1, "kind": "visual", "suggestion": "Give the tab enough width or allow a smaller font so 'Dashboard' fits."},
  {"title": "Log form stays scrolled down after saving", "where": "Log", "steps": [14, 15], "severity": 1, "kind": "usability", "suggestion": "Scroll back to 'Log a fill-up' and the date after a save, so the next fill-up starts at the top."},
  {"title": "Station box and recent-station buttons hidden behind the pinned Save bar until you scroll", "where": "Log", "steps": [2, 8, 10], "severity": 1, "kind": "usability", "suggestion": "Move Station and its recent-station buttons higher in the form, or show the most-used station as a one-tap button near the top."},
  {"title": "History cards inconsistent: km driven only on the newest card, oldest card has no economy and no reason, trailing zeros dropped", "where": "History", "steps": [31, 36], "severity": 1, "kind": "visual", "suggestion": "Show distance driven on every card, say 'first fill-up, no economy yet' on Jan 5, and keep 3 decimals for price per L (1.570, 1.690) and 2 for litres (49.40)."}
]
```
