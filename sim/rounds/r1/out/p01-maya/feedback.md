# Feedback: p01-maya (round 1)

**Who I am:** Maya, 34, a nurse in Toronto. I commute about 40 km a day and fill up most weeks at Costco on the way home. I use km, litres and CAD, and I've logged about a year of fill-ups in this app.

**What I set out to do:** log tonight's fill-up from the receipt (48.370 L, $70.18, odometer 109,257) before bed (S1.2), check that it saved and see what this tank came to (S1.9), find out what I spend on gas in a month and a year so I can tell my partner (S2.2), and scroll back through my history (S3.1).

## What happened

**1. Logging tonight's fill-up (S1.2): succeeded, and it was quick.**
- Step 0 / screen-1: the date was already today and the odometer box showed "last logged: 108,695 km". That was reassuring.
- Step 4: I typed 109257 and "Distance since last fill-up" filled itself in as 562 km. That's right (109,257 - 108,695).
- Steps 6 and 7: I typed 48.37 L and $70.18, and "Price per L" filled in as 1.451 CAD/L, "worked out from the amount and total" (screen-2). That's correct (70.18 / 48.37 = 1.4509) and it's what the Costco sign said.
- Step 10: I tapped Costco. The "Recent stations" buttons weren't visible on my screen at that point, so I'd have had to scroll a bit to find them, but once they're on screen they're obvious. Station was set to "Costco".
- Steps 11 and 12: "More details" opened an Octane box and I typed 87 (screen-3).
- Step 14: "Save fill-up" was below the bottom of the screen in screen-3. The rig found it, and a real person would scroll down to it, but on a phone at the pump I'd want it reachable without scrolling.

**2. Seeing that it saved and what the tank came to (S1.9): succeeded.**
- Step 14 / screen-4: "Fill-up saved. This tank: 8.6 L/100 km." That's correct: 48.37 / 562 x 100 = 8.61. Exactly what I wanted to see.
- After saving, the form stayed scrolled down near the bottom, with the cursor in an empty Octane box and "More details" still open. Not a problem tonight, but the next time I open Log I'd want to start at the top.

**3. Monthly and yearly spend (S2.2): partly succeeded. The numbers I actually care about are confusing, and one is wrong.**
- Step 17 / screen-5: "Spent this month: 147.33 CAD" is correct (77.15 on Dec 11 + 70.18 tonight).
- The "typical month" number is the problem. In the Monthly view I see "Based on last 21 days · 2 fill-ups" and "Monthly spend 213.54 CAD, Projected from your recent fill-ups". I have a whole year of fill-ups, and it's guessing my month from two of them. The guess is also inflated. 213.54 is 147.33 x 30.4 / 21, but the Dec 11 fill-up paid for the driving I did from Nov 30 to Dec 11. So those two tanks cover 31 days of driving, not 21. At my actual recent pace I spend about 145 CAD a month. Averaged over my year it's about 255 CAD a month (3,056.05 / 12). The 213.54 is neither, so I can't quote it to anyone.
- "Monthly distance 1,645 km, estimated" has the same problem. The two tanks cover 1,135 km (108,122 to 109,257), and the app stretches that over 21 days. I actually drove about 1,100 km in that month, and my yearly average is about 1,700 km a month.
- There are two "Fuel economy" tiles on the same screen with different values, "8.9 L/100 km" at the top and "8.7 L/100 km" in the Monthly block, and neither says what period it covers. I worked out that 8.9 is the whole year (the total litres after the first fill-up, divided by 20,648 km) and 8.7 is the last two tanks. Both are correct, but I had to do the arithmetic to know that.
- Step 22 / screen-7 (Yearly): "Past year spend 3,056.05 CAD" and "Past year distance 20,648 km" are correct. I checked them against my history: all 41 fill-ups, and 88,609 to 109,257 km. That's the number I'll tell my partner.
- But the Yearly view also says "Based on last year · 2 fill-ups". It's based on 41 fill-ups, not 2. It looks like the line from the Monthly view was left in place.
- Next to the real total there's "Yearly average spend 3,089.91 CAD, Projected from your recent fill-ups", plus "Yearly average distance 20,877 km". With a full year of data, having an "estimate" sitting beside the actual figure, about 34 dollars apart, just makes me wonder which one is right. It also isn't from my "recent" fill-ups; it's from the whole year.
- Steps 20 to 29, charts (screen-6, screen-9): the "Cost per month" chart matches my month totals (Jan 337.43 at the top, Dec 147.33 at the bottom). But the dates under the per-tank charts are cut off: "10/1 10/2 10/3 11/1 11/2 11/3 12/1 12/3". "12/3" reads as December 3rd, but it's tonight's fill-up on Dec 31. "12/1" is really Dec 11, and the "10/1" point is really Oct 14. That's misleading if you go by the axis.

**4. Scanning history (S3.1): succeeded.**
- Steps 31 to 41 (screen-10 to screen-13): every card has the date, litres, what I paid, price per litre, L/100 km, station and octane. The month headings show what I spent that month ("December 2026 147.33 CAD spent", "November 2026 244.18 CAD spent", "June 2026 310.18 CAD spent", "January 2026 337.43 CAD spent"). I checked all four against my receipts and they're right. The per-tank L/100 km values I spot-checked (Nov 30 9.1, Jul 12 8.3, Jan 13 9.2) are right too.
- Small inconsistencies:
  - Only tonight's card says "562 km driven". The older cards don't show the distance at all.
  - The Jan 5 card has no L/100 km and doesn't say why (it's my first one).
  - Prices drop trailing zeros: "1.57 CAD/L" and "1.69 CAD/L" sit next to "1.564 CAD/L", and "49.4 L" sits next to "48.37 L".
- Steps 43 to 46: "Edit" opened tonight's entry under "Editing the fill-up from Thu, Dec 31, 2026", with everything as I typed it (screen-14). I left by tapping History and nothing changed (screen-15). I didn't see a Cancel button near the top of the edit screen. I didn't scroll down to look for one, so I'm not sure there's a clear way to leave edit mode.

## Where I got stuck or confused

- "Based on last 21 days · 2 fill-ups" / "Monthly spend 213.54 CAD": why only 21 days when I have a year of data? And that's not what I spend.
- "Based on last year · 2 fill-ups": 2? I have 41.
- "Yearly average spend 3,089.91 CAD, Projected from your recent fill-ups" sitting next to "Past year spend 3,056.05 CAD": which one is my number?
- Two tiles both called "Fuel economy" (8.9 and 8.7) with no period on them.
- The chart axis label "12/3" for a fill-up on Dec 31.

## What I liked

- Logging took seconds. "last logged: 108,695 km", the distance filling itself in, and the price per litre working itself out are exactly right for standing at the pump with a receipt.
- "Fill-up saved. This tank: 8.6 L/100 km." tells me it worked and gives me the one number I wanted.
- One-tap recent stations (Costco, Petro-Canada, Esso, Shell).
- History grouped by month with the month's spend on the heading. That's the number I look for.
- "Past year spend 3,056.05 CAD" is correct and easy to find.

## What I'd change

1. Work out "a typical month" from my real history, not the last 21 days. Something like "Average month: about 255 CAD (past 12 months)". If you project from recent fill-ups, don't count the first fill-up's money and distance against a window it doesn't belong to.
2. Fix "Based on last year · 2 fill-ups" so it shows the real count.
3. When there's a full year of data, show the actual yearly total and drop the near-identical "estimate", or explain clearly what the difference is.
4. Label the two fuel economy tiles with their period, for example "Fuel economy, all time" and "Fuel economy, last 2 tanks".
5. Don't truncate chart dates. Show fewer labels, or month names, instead of "12/3" for Dec 31.
6. Keep "Save fill-up" reachable without scrolling, for example pinned at the bottom, and scroll the form back to the top after saving.
7. Small history polish: show km driven on every card, keep the decimals consistent, and say why the first entry has no L/100 km.

```json
[
  {"title": "Monthly spend and distance projected from 2 fill-ups over 21 days, inflated and ignores a year of history", "where": "Dashboard, Monthly view", "steps": [17, 20, 27], "severity": 3, "kind": "data", "suggestion": "Base the typical month on the past 12 months (3,056.05 / 12 = about 255 CAD). If you project from recent fill-ups, leave the first fill-up's cost and distance out of the window or use the window that fuel actually covers: 147.33 CAD and 1,135 km cover 31 days, not 21, which gives about 145 CAD and 1,114 km a month, not 213.54 and 1,645."},
  {"title": "Yearly view says 'Based on last year · 2 fill-ups' when 41 fill-ups are used", "where": "Dashboard, Yearly view", "steps": [22], "severity": 3, "kind": "bug", "suggestion": "Show the real number of fill-ups in the window (41), not the count from the Monthly view."},
  {"title": "Yearly 'estimate' shown next to the actual past-year total, nearly identical and labelled as from recent fill-ups", "where": "Dashboard, Yearly view", "steps": [22, 25], "severity": 2, "kind": "wording", "suggestion": "When a full year of history exists, show only 'Past year spend' and 'Past year distance', or explain what the average adds. Don't call it 'Projected from your recent fill-ups' when it uses the whole year."},
  {"title": "Two 'Fuel economy' tiles with different values and no period", "where": "Dashboard", "steps": [17, 22], "severity": 2, "kind": "wording", "suggestion": "Name the period on each tile, for example 'Fuel economy, all time' (8.9) and 'Fuel economy, last 2 tanks' (8.7)."},
  {"title": "Chart date labels truncated so 12/31 reads as 12/3 and 12/11 as 12/1", "where": "Dashboard, Fuel economy per tank and Price per L charts", "steps": [20, 21, 29], "severity": 2, "kind": "visual", "suggestion": "Show fewer x-axis labels or shorter formats (for example 'Dec 31' on the first and last points only) so no label is cut off."},
  {"title": "Save button below the fold on the Log form; form stays scrolled down with Octane focused after saving", "where": "Log", "steps": [13, 14, 15], "severity": 1, "kind": "usability", "suggestion": "Pin 'Save fill-up' to the bottom of the screen and scroll back to the top after a save."},
  {"title": "Recent station buttons not visible without scrolling", "where": "Log", "steps": [8, 10], "severity": 1, "kind": "usability", "suggestion": "Put the recent station buttons directly under the Station field, high enough to see on a normal phone screen."},
  {"title": "History cards inconsistent: km driven only on newest card, first card lacks economy without explanation, trailing zeros dropped", "where": "History", "steps": [31, 36, 41], "severity": 1, "kind": "visual", "suggestion": "Show distance driven on every card, say 'first fill-up, no economy yet' on the oldest, and keep 3 decimals for price per L (1.570, 1.690) and 2 for litres (49.40)."}
]
```
