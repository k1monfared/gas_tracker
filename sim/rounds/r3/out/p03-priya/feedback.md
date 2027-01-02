# Feedback: p03-priya (round 3)

## Who I am
Priya, 27, a student in Manchester on a tight budget. I usually put in exactly £20 rather than filling up. I use the trip meter, not the odometer, I read the pence-per-litre price off the pump, and I think in miles and UK mpg.

## What I set out to do
Same as the last two times:
- Log today's £20 top-up at Sainsbury's from the pump price (142.9p a litre) and the total, without knowing the litres (S1.3).
- Mark it as not a full tank and make sure the £20 still counts toward my spending (S1.4).
- Use my trip reading, 187 miles, instead of the odometer (S1.7).
- Check fuel economy in UK mpg (S2.1), and check that distances, prices and cost per mile are in miles and pounds (S2.4).
- See what petrol costs me a week, because I budget weekly.

## What happened

**Trip distance instead of odometer (S1.7): succeeded.** I typed 187 into "Distance since last fill-up" (step 4) and the box showed "mi". I left the odometer empty and nothing complained. History shows "187 mi driven" on today's entry (step 32, screen-11).

**Working out the litres from price and total (S1.3): succeeded.** I typed the pump's 142.9 (step 6). The box went red and said "That looks like cents or pence. Did you mean 1.429?", and this time there's a "Use 1.429" button under it (screen-2). In the session I retyped 1.429 myself (step 10). Looking at the screen, though, I'd just have tapped "Use 1.429". It sits right under the message and anyone would find it. One thing still bothers me. When I typed 20 in "Total paid" (step 7), the app worked out "Fuel amount 0.14" L, "worked out from the price and total", while the price box was still red (screen-2). After the fix it worked out 14 L (step 10, screen-3), which is right: 20 / 1.429 = 13.996.

**Partial fill (S1.4): succeeded.** I switched off "Filled the tank" (step 14, screen-4), tapped the Sainsbury's chip (step 16, screen-5) and saved (step 18). The message said "Partial fill saved. Fuel economy is worked out at your next full tank." (screen-6). It still doesn't say the £20 was counted, so I went and checked. History reads "14 L · 20.00 GBP · 1.429 GBP/L | 187 mi driven | Partial fill · Sainsbury's", and December shows "103.46 GBP spent" (step 32). 20.00 + 47.20 + 36.26 = 103.46, so it's counted. The dashboard's "Spent this month: 103.46 GBP" matches (step 21). "Last full tank: 42.3 mpg (UK), Sun, 20 Dec 2026" is right, because today wasn't a full tank. The total at the top of History, "19 fill-ups · 815.90 GBP", matches my 18 old entries plus today's £20.

**UK mpg (S2.1): succeeded.** Everything is in "mpg (UK)". I checked the History entries against what I logged. 20 Dec: 312.5 mi on 33.56 L = 42.3. 7 Dec: 253.9 mi on 24.09 L = 47.9. 25 Nov: 361.6 mi on 35.75 L = 46.0. 10 Nov: 296.4 mi on 29.86 L = 45.1. 8 Jun: 317.2 mi on 32.1 L = 44.9. 9 May: 373.7 mi on 33.89 L = 50.1. 23 Apr: 329 mi on 34.37 L = 43.5. All right. "Fuel economy, all time: 46.1 mpg (UK)" also matches all my full tanks added together. The per-tank chart runs from 42.0 to 50.1, which are my worst and best tanks. It has 18 points, so today's partial fill is rightly left out (screen-8).

**My own units everywhere (S2.4): succeeded.** History shows every entry in miles ("312.5 mi driven", "277.8 mi driven", "329 mi driven", steps 32 and 35, screen-11 and screen-12). Settings says GBP, mi, L, mpg (UK) (step 41, screen-14). Prices are in "GBP/L" and cost per mile is in "GBP/mi". The prices per litre in History match total ÷ litres (47.20 / 33.56 = 1.406, 43.83 / 32.1 = 1.365). The monthly totals also match my own sums: November 96.00, May 81.36, April 51.59.

**Weekly budget: succeeded, and the cost-per-mile problem from last time is gone.** Monthly shows "Monthly spend 94.33 GBP" and "Monthly distance 649 mi", and "Cost per mi" is now 0.145 GBP/mi (step 21, screen-7). 94.33 / 649 = 0.145, so the cards agree. Weekly shows "Weekly spend 19.60 GBP", "Weekly distance 146 mi" and "Cost per mi 0.135 GBP/mi" (step 27, screen-9). 19.60 / 146 comes to 0.134 on my calculator, but that's only because the 146 is rounded. The fills since 7 Dec are £67.20 for 499.5 miles, which is 0.1345. Fine. Cost per mile now changes when I switch period, which is what I wanted. "Average price 1.459 GBP/L" is right too: 815.90 over all my litres.

One wobble, though. The line above the cards now reads "Based on since 7 Dec · 3 fill-ups". The grammar is broken, and last round it read sensibly as "Based on last 25 days". It also made me doubt the number. My three fill-ups since 7 Dec add up to £103.46 in 24 days, which would be about £30 a week, not £19.60. After a minute I worked out that it leaves out the 7 Dec fill itself, which paid for driving before 7 Dec, and then 67.20 over 24 days is £19.60 a week. The number is right, but the label points me to the wrong sum. Monthly has the same thing: "Based on since 13 Oct · 7 fill-ups".

**Charts: fixed.** The last dates now read in full, "20 Dec" and "31 Dec" (screen-8, screen-10). The month chart has Sep at the top at 119 and Apr at the bottom at 52, which matches my £118.73 and £51.59. The price axis reads 1.531 / 1.448 / 1.365, and those are my highest and lowest prices.

**Checking my saved entry: a test-rig miss, not the app.** Same as before. I had scrolled down, so the first "Edit" on screen was the 22 Jun entry (step 37, screen-13). On a real phone I'd have scrolled up and tapped "Edit" on the 31 Dec card. The History card already showed me 187 mi and 14 L anyway. The 22 Jun entry it opened was right too: 277.8 mi, 29.95 L, 44.82 GBP, 1.496 GBP/L.

**New this round:** the "Dashboard" tab at the top is cut off as "Dashboarc" on every screen (screen-2 to screen-14). Last round it fitted.

## Where I got stuck or confused
- "Fuel amount 0.14 … worked out from the price and total" appeared while the price box was still red (step 7).
- "That looks like cents or pence." I'm paying in pounds, so it can only be pence.
- "Based on since 7 Dec · 3 fill-ups": broken wording, and adding up those 3 fill-ups doesn't give the weekly figure.
- "Dashboarc" in the tab bar.
- The save message still sits on top of the Tesco / Sainsbury's / BP chips (screen-6).

## What I liked
- The "Use 1.429" button. That's exactly what I asked for.
- Cost per mile now agrees with the spend and distance next to it, and it follows Weekly/Monthly.
- Every number I checked against my own records was right: litres, prices, mpg, monthly totals, the overall total, and the weekly and monthly estimates.
- The chart dates are readable all the way to the right edge now.
- I still love the "fill in any two" form, the trip-distance box, the partial-fill switch and the recent-station chips.

## What I'd change (most important first)
1. Don't work out the litres from a price that's been flagged as wrong. Leave the litres empty, or flag them as well, until I fix the price.
2. Fix the "Based on since …" line. Say something like "Since 7 Dec (24 days)", and don't give a fill-up count that suggests adding up those fills. Or say what's counted.
3. Fit "Dashboard" in the tab bar again.
4. For pounds, just say "pence": "That looks like pence. Did you mean £1.429?"
5. Say what the partial fill added, for example "£20.00 added to December's spending".
6. Keep the station chips visible above the save message.

## Round 2 issues: fixed or not
1. **Cost per mile doesn't match the spend and distance, and doesn't change with the period: fixed.** Monthly is 0.145 (94.33 / 649) and weekly is 0.135 (67.20 / 499.5), and it changes when I switch period (steps 21, 27).
2. **Pence warning says "cents" for GBP: partly fixed.** It now says "That looks like cents or pence." (step 6). For pounds it should just say pence.
3. **Suggested price can't be tapped, and litres are still worked out from the flagged price: half fixed.** There's now a "Use 1.429" button (steps 6–7, screen-2). The script retyped instead (step 10), but a real person would have tapped the button. The litres are still worked out as 0.14 while the price is flagged (step 7): not fixed.
4. **Partial-fill confirmation doesn't say the cost was counted: not fixed.** It still says only "Partial fill saved. Fuel economy is worked out at your next full tank." (step 18).
5. **Last chart date label cut off: fixed.** It now shows "20 Dec" and "31 Dec" in full (steps 24, 30, screen-8, screen-10).
6. **Save message covers the Recent stations chips: not fixed.** On screen-6 the Tesco, Sainsbury's and BP chips are half hidden behind it (steps 18–19).

```json
[
  {"title": "Litres still worked out from a price that's flagged as wrong", "where": "Log form, Fuel amount and Price per L", "steps": [6, 7], "severity": 2, "kind": "usability", "suggestion": "While Price per L shows 'That looks like cents or pence', don't fill in 'Fuel amount 0.14 worked out from the price and total'. Leave it empty or flag it too until the price is fixed or 'Use 1.429' is tapped."},
  {"title": "Projection period line reads 'Based on since 7 Dec · 3 fill-ups', and the count invites the wrong sum", "where": "Dashboard, Show spending (Weekly/Monthly)", "steps": [21, 27], "severity": 2, "kind": "wording", "suggestion": "The wording is broken ('Based on since'). Adding up the 3 fill-ups since 7 Dec gives 103.46 GBP in 24 days (about 30 GBP a week), not the 19.60 shown, because the 7 Dec fill itself isn't counted. Say something like 'Since 7 Dec (24 days)', or name what is counted."},
  {"title": "Dashboard tab label cut off as 'Dashboarc'", "where": "Top tab bar, all screens", "steps": [2, 21, 32, 42], "severity": 2, "kind": "visual", "suggestion": "Round 2 showed 'Dashboard' in full. Let the tabs share the width so all four labels fit at font scale 1.0, or shorten the labels."},
  {"title": "Pence warning says 'cents or pence' for GBP", "where": "Log form, Price per L error", "steps": [6], "severity": 1, "kind": "wording", "suggestion": "Use the currency's own minor unit: 'That looks like pence. Did you mean £1.429?' for GBP."},
  {"title": "Partial-fill confirmation still doesn't say the cost was counted", "where": "Log form, message after save", "steps": [18], "severity": 1, "kind": "wording", "suggestion": "For example: 'Partial fill saved: 20.00 GBP added to December. Fuel economy is worked out at your next full tank.'"},
  {"title": "Save message still covers the Recent stations chips", "where": "Log form after save", "steps": [18, 19], "severity": 1, "kind": "visual", "suggestion": "Keep the Tesco, Sainsbury's and BP chips above the message, or let it time out sooner."}
]
```
