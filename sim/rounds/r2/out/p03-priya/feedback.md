# Feedback: p03-priya (round 2)

## Who I am
Priya, 27, a student in Manchester on a tight budget. I usually put in exactly £20 rather than filling up, I use the trip meter instead of the odometer, I read the pence-per-litre price off the pump, and I think in miles and UK mpg.

## What I set out to do
Same as last time:
- Log today's £20 top-up at Sainsbury's from the pump price (142.9p a litre) and the total, without knowing the litres (S1.3).
- Mark it as not a full tank and make sure the £20 still counts toward my spending (S1.4).
- Use my trip reading, 187 miles, instead of the odometer (S1.7).
- Check fuel economy in UK mpg (S2.1), and that distances, prices and cost per mile are in miles and pounds (S2.4).
- See what petrol costs me a week, because I budget weekly.

## What happened

**Trip distance instead of odometer (S1.7): succeeded.** I typed 187 into "Distance since last fill-up" (step 4) and it showed "mi" in the box. I left the odometer empty and nothing complained. History shows "187 mi driven" on today's entry (step 32, screen-11).

**Working out the litres from price and total (S1.3): succeeded, and better than last time.** I typed the pump's 142.9 again (step 6). This time the box went red straight away and said "That looks like cents. Did you mean 1.429?" (screen-2). That's exactly the nudge I needed. Two small things, though. It says "cents", and we say pence here. And when I then typed 20 in "Total paid" (step 7), the app still went ahead and worked out "Fuel amount = 0.14" L while the price was still flagged. The "Did you mean 1.429?" is just text, so I couldn't tap it to accept it. I had to retype 1.429 myself (step 10). Then it worked out 14 L (screen-3), which is right: 20 / 1.429 = 13.996.

**Partial fill (S1.4): succeeded.** I switched off "Filled the tank" (step 14), tapped the Sainsbury's chip (step 16) and saved (step 18). The message said "Partial fill saved. Fuel economy is worked out at your next full tank." (screen-6). It still doesn't say the £20 was counted, so I went to check. History reads "14 L · 20.00 GBP · 1.429 GBP/L | 187 mi driven | Partial fill · Sainsbury's", and December says "103.46 GBP spent" (step 32). 20.00 + 47.20 + 36.26 = 103.46, so it counts. The dashboard's "Spent this month: 103.46 GBP" matches (step 21). "Last full tank: 42.3 mpg (UK), Sun, 20 Dec 2026" is correct, because today wasn't a full tank. No duplicate fill-up warning came up. It shouldn't have, as my last fill was 11 days ago.

**UK mpg (S2.1): succeeded.** Everything is in "mpg (UK)". I checked the History entries against what I logged: 20 Dec 312.5 mi on 33.56 L = 42.3, 7 Dec 253.9 mi on 24.09 L = 47.9, 25 Nov 361.6 mi on 35.75 L = 46.0, 10 Nov 296.4 mi on 29.86 L = 45.1. All right. The dashboard's two economy cards now say "Fuel economy, all time: 46.1 mpg (UK)" and "Fuel economy in this period: 45.2 mpg (UK)" (screen-7), so I know which is which.

**My own units everywhere (S2.4): succeeded.** History shows every entry in miles: "312.5 mi driven", "253.9 mi driven", "361.6 mi driven", and further down "277.8 mi", "317.2 mi", "243.9 mi", "373.7 mi", "329 mi" (steps 32 and 35, screen-11 and screen-12). Settings shows "Distance: mi" (step 41, screen-14). Prices are in "GBP/L" and cost per mile is in "GBP/mi". Prices per litre in History match total ÷ litres (47.20 / 33.56 = 1.406, 36.26 / 24.09 = 1.505).

**Weekly budget: mostly succeeded, with one number that doesn't add up.** Monthly now says "Based on last 3 months · 7 fill-ups", "Monthly spend: 94.33 GBP" and "Monthly distance: 649 mi" (step 21, screen-7). That's what my life actually looks like: my months from May to November average about £94. Weekly says "Based on last 25 days · 3 fill-ups", "Weekly spend: 19.60 GBP" and "Weekly distance: 146 mi" (step 27, screen-9). I checked: the two fills after 7 Dec are £67.20 and 499.5 miles over 24 days, which is £19.60 and 146 miles a week. That's believable for me, and the "Projected from your recent fill-ups" note under each card helps. But right next to them, "Cost per mi: 0.147 GBP/mi" doesn't match: 19.60 / 146 = 0.134, so 13.4p, not 14.7p. It also shows the same 0.147 on both Weekly and Monthly, so I can't tell whether it follows the period I picked at all. For a budget, 13p and 15p a mile are different answers.

**Charts: mostly fixed.** The dates are now "25 May", "2 Aug", "13 Oct", so no more guessing whether 12/7 is July or December, and they no longer run into each other. The price axis now reads 1.531 / 1.448 / 1.365, so each value is different (screen-8). The last label on both per-tank charts is still cut off at the right edge, though: "20 De" and "31 De". The month chart's points look right: Sep is the peak at 119 and Dec is at about 103.

**Checking my saved entry: test-rig miss, not the app.** Same as last time. I had scrolled down, so the first "Edit" on screen was the 22 Jun entry (step 37, screen-13). On a real phone I'd have scrolled up and tapped "Edit" on the 31 Dec card. The History card already showed me 187 mi and 14 L anyway. The 22 Jun entry it opened was right too: 277.8 mi, 29.95 L, 44.82 GBP, 1.496 GBP/L.

**Settings (step 41):** GBP, mi, L, mpg (UK). All as I'd expect.

## Round 1 issues: fixed or not
1. **Weekly and monthly projections about 40% too high: fixed.** Monthly is now 94.33 GBP and 649 mi (step 21), weekly 19.60 GBP and 146 mi (step 27), and both match my own sums.
2. **History shows older entries in km: can't tell from this run.** Every entry now shows miles (steps 32, 35), but my history this time was logged in miles to begin with. So this run doesn't show whether an entry saved in km would be converted for display.
3. **Settings shows Distance "km": fixed on screen.** It now shows "Distance: mi" (step 41). As with item 2, my setup changed too, so I can't say whether the app or the setup fixed it.
4. **Pence typed as pounds accepted silently: mostly fixed.** It now warns "That looks like cents. Did you mean 1.429?" (step 6). But it says "cents" rather than pence, the suggestion can't be tapped, and it still worked out 0.14 L while the warning was showing (step 7).
5. **Chart dates in US order, overlapping and cut off: mostly fixed.** It now uses "25 May"-style dates with no overlap (step 24). The last labels are still cut off: "20 De" and "31 De" (screen-8).
6. **Price chart axis shows the same value twice: fixed.** It now reads 1.531 / 1.448 / 1.365 (step 24).
7. **Two unexplained "Fuel economy" cards: fixed.** They now say "Fuel economy, all time" and "Fuel economy in this period" (step 21).
8. **Partial-fill confirmation doesn't say the cost was counted: not fixed.** It still says only "Partial fill saved. Fuel economy is worked out at your next full tank." (step 18).
9. **Save snackbar covers the Recent stations chips: not fixed.** On screen-6 the Tesco, Sainsbury's and BP chips are half hidden behind the message (step 19).

## Where I got stuck or confused
- "That looks like cents. Did you mean 1.429?" We say pence. And I couldn't tap it to accept.
- "Fuel amount | worked out from the price and total = 0.14" still appeared while the price box was red.
- "Cost per mi: 0.147 GBP/mi" next to "Weekly spend: 19.60 GBP" and "Weekly distance: 146 mi", which work out to 0.134. It also didn't change when I switched from Monthly to Weekly.
- Chart labels "20 De" and "31 De" are cut off at the right edge.
- The save message still covers the station chips.

## What I liked
- The pence warning. It caught exactly the mistake I make at every pump.
- Every distance in History and Settings is in miles now, and the numbers are right.
- The monthly and weekly estimates finally look like my real budget, and "Projected from your recent fill-ups" tells me where they come from.
- "Fuel economy, all time" and "Fuel economy in this period" are clear labels.
- "25 May" dates on the charts are readable.
- I still love the "fill in any two" form, the trip-distance box, the partial-fill switch and the recent-station chips.

## What I'd change (most important first)
1. Make "Cost per mi" match the spend and distance shown next to it, or say how it's worked out. And make it follow Weekly/Monthly/Yearly if it's meant to.
2. Say "pence" for pounds (and cents for euros or dollars). Make "Did you mean 1.429?" tappable. Don't work out the litres from a price that's been flagged, or flag the 0.14 L too.
3. Say what the partial fill added, for example "£20.00 added to December's spending".
4. Stop the last chart date getting cut off ("20 De", "31 De").
5. Keep the station chips visible above the save message.

```json
[
  {"title": "Cost per mile doesn't match the spend and distance shown beside it, and doesn't change with the period", "where": "Dashboard, Show spending (Weekly/Monthly)", "steps": [21, 27], "severity": 2, "kind": "data", "suggestion": "Weekly shows 19.60 GBP and 146 mi, which is 0.134 GBP/mi, but 'Cost per mi' says 0.147 on both Weekly and Monthly. Work it out as spend divided by distance for the chosen period, or label what it is (for example 'average price ÷ fuel economy') so the cards agree."},
  {"title": "Pence warning says 'cents' for GBP", "where": "Log form, Price per L error", "steps": [6], "severity": 2, "kind": "wording", "suggestion": "Use the currency's own minor unit: 'That looks like pence. Did you mean £1.429?' for GBP."},
  {"title": "Suggested price can't be tapped, and litres are still worked out from the flagged price", "where": "Log form, Price per L and Fuel amount", "steps": [6, 7, 10], "severity": 2, "kind": "usability", "suggestion": "Make 'Did you mean 1.429?' a button that fills in 1.429. While the price is flagged, don't fill in 'Fuel amount = 0.14', or flag that field too."},
  {"title": "Partial-fill confirmation still doesn't say the cost was counted", "where": "Log form, snackbar after save", "steps": [18], "severity": 1, "kind": "wording", "suggestion": "For example: 'Partial fill saved: 20.00 GBP added to December. Fuel economy is worked out at your next full tank.'"},
  {"title": "Last chart date label cut off at the right edge", "where": "Dashboard, Fuel economy per tank and Price per L charts", "steps": [24, 27], "severity": 1, "kind": "visual", "suggestion": "'20 De' and '31 De' are clipped. Pad the right edge or right-align the last label inside the chart."},
  {"title": "Save snackbar still covers the Recent stations chips", "where": "Log form after save", "steps": [18, 19], "severity": 1, "kind": "visual", "suggestion": "Keep the chips above the snackbar, or let it time out sooner."}
]
```
