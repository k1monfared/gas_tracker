# Feedback: p03-priya (round 1)

## Who I am
Priya, 27, a student in Manchester on a tight budget. I usually put in exactly £20 rather than filling up, I reset the trip meter at every fill instead of reading the odometer, I read the pence-per-litre price off the pump, and I think in miles and UK mpg.

## What I set out to do
- Log today's £20 top-up at Sainsbury's from the pump price (142.9p a litre) and the total, without knowing the litres (S1.3).
- Mark it as not a full tank and make sure the £20 still counts toward my spending (S1.4).
- Use my trip reading, 187 miles, instead of the odometer (S1.7).
- Check fuel economy in UK mpg (S2.1), and that distances, prices and cost per mile are in my units, miles and pounds (S2.4).
- See what petrol costs me a week, because I budget weekly.

## What happened

**Trip distance instead of odometer (S1.7): succeeded.** I typed 187 in "Distance since last fill-up" (step 4) and it showed "mi" next to it. I left the odometer empty and nothing complained. After saving, History shows "187 mi driven" on today's entry (step 32).

**Working out the litres from price and total (S1.3): partly succeeded.** I typed the price as the pump shows it, 142.9 (step 6), then 20 in "Total paid" (step 7). The app quietly worked out "Fuel amount = 0.14" L (screen-2). It took me a second to realise the box wants pounds, not pence. Nothing on screen warned me that 142.9 pounds a litre or 0.14 litres is impossible. I changed the price to 1.429 (step 10) and it worked out 14 L (screen-3), which is right: 20 / 1.429 = 13.996. The calculation itself is fine. The problem is that every UK pump shows pence, so I think lots of people will type 142.9 first.

**Partial fill (S1.4): succeeded.** I switched off "Filled the tank" (step 14, screen-4), tapped the Sainsbury's chip (step 16), and saved (step 18). The message said "Partial fill saved. Fuel economy is worked out at your next full tank." (screen-6). In History, today's entry reads "14 L · 20.00 GBP · 1.429 GBP/L | 187 mi driven | Partial fill · Sainsbury's" (step 32, screen-11), and December is "103.46 GBP spent". I checked: 20.00 + 47.20 + 36.26 = 103.46, so my £20 does count. The dashboard's "Spent this month: 103.46 GBP" matches (step 21). The "Last full tank" card still shows 20 Dec (42.3 mpg), which is right because today wasn't a full tank. The save message didn't actually say the £20 was counted, so I had to go and check.

**UK mpg (S2.1): succeeded, with one confusion.** Everything is in "mpg (UK)". I checked the numbers against my history and they are right: the 20 Dec tank is 503 km on 33.56 L = 42.3 UK mpg, and the overall 46.1 mpg matches all my tanks put together. But the dashboard has two "Fuel economy" cards with different numbers, "46.1 mpg (UK)" at the top and "44.7 mpg (UK)" under "Show spending" (step 21, screen-7). Nothing says that one is all-time and the other is the last 25 days.

**My own units everywhere (S2.4): partly succeeded.** The dashboard uses miles and pounds: "Monthly distance 917 mi", "Cost per mi 0.147 GBP/mi", "Price per L (GBP)" (steps 21–25). But:
- In History, all my older entries show kilometres: "503 km driven", "408.6 km driven", "581.9 km driven" (steps 32 and 35, screen-11 and screen-12). Only today's says "187 mi driven". I'd remembered my last one as 312 miles, and 503 km is 312.5 miles, so the data is right. It's just shown in km, so I had to convert it myself.
- In Settings, "Distance" shows "km" (step 41, screen-14), even though the Log screen and the dashboard use miles. So which one is my setting? I didn't change it, but if I trusted that button I'd think the app thinks I use km. (This might be a quirk of how the test was set up, but this is what I saw on screen.)

**Weekly budget: the numbers look too high.** I tapped "Weekly" (step 27) and got "Weekly spend: 28.97 GBP" and "Weekly distance: 211 mi", "Based on last 25 days · 3 fill-ups" (screen-9). Monthly it said "125.96 GBP" and "917 mi" (screen-7). I have never spent £126 on petrol in a month. My own months are £81–119, about £94 on average from May to November, and November was £96.00. And I definitely don't drive 917 miles a month. My history works out at roughly 630 miles a month. I worked out where the numbers come from. The three fill-ups since 7 Dec add up to £103.46 and 753 miles, and the app divides those by 25 days. But the 408.6 km logged on 7 Dec was driven before 7 Dec, from 25 Nov onwards, so those miles cover about 36 days, not 25. That overstates both spending and distance by about 40%. For a budget, that is the one number I'd actually use, and it's wrong.

**Checking my saved entry: test-rig miss, not the app.** I meant to open today's entry to check it kept 187 miles and 14 litres. But I had scrolled down first, and the first "Edit" on screen belonged to the 22 Jun entry, so that's the one that opened (step 37, screen-13). On the real screen I'd just have scrolled back up and tapped "Edit" under the 31 Dec card, which is obvious. Not an app problem. The History card already showed me what I wanted anyway.

**Settings check (step 41):** currency GBP, fuel amount L and economy mpg (UK) are right. Distance showed km, as described above.

## Where I got stuck or confused
- "Fuel amount | worked out from the price and total = 0.14" after I typed the pump's "142.9". It didn't flag that as silly.
- Two cards both called "Fuel economy", showing "46.1 mpg (UK)" and "44.7 mpg (UK)".
- "Monthly spend 125.96 GBP" / "Weekly spend 28.97 GBP" / "Monthly distance 917 mi": much higher than my real months.
- History mixing "187 mi driven" with "503 km driven".
- Settings "Distance: km" while everything else is in miles.
- Chart dates like "12/7" and "7/21" (screen-8). In the UK, 12/7 means 12 July, but here it's 7 December. And "7/21" just looks like nonsense to me. The labels also run into each other ("9/149/29", "10/110/211/111/2") and get cut off ("12/2" for 20 Dec, "12/3" for 31 Dec).
- The price chart's side axis reads "1.5", "1.5", "1.4", with the same number twice, so I can't read the scale.

## What I liked
- "Fill in any two of amount, price and total" is exactly how I buy petrol. Once the price was in pounds, it worked out 14 L instantly.
- The trip-distance box is right there, and the odometer is optional. That's perfect for me.
- The partial-fill switch explains itself in plain words, and History labels the entry "Partial fill".
- The recent-station chips (Tesco, Sainsbury's, BP) saved me typing.
- Monthly totals in History ("103.46 GBP spent") and the cost-per-month chart are really useful for a budget.
- The Weekly / Monthly / Yearly switch is exactly what I wanted.

## What I'd change (most important first)
1. Fix the weekly and monthly projections. They count distance and money from before the window started, so they come out about 40% too high. For a budget, an honest weekly figure matters more than anything else on the dashboard.
2. Show all distances in History in my chosen unit (miles), not in whatever unit each entry was saved in. And make Settings show the unit the app is actually using.
3. Catch pence typed as pounds. If I type 142.9 in a GBP price box, ask "Did you mean £1.429?", or let me type pence. At least warn when the litres come out as 0.14.
4. Use UK date order on the charts (7/12 or "7 Dec"), and stop the labels overlapping or getting cut off. Give the price axis enough decimals (1.40, 1.45, 1.50).
5. Label the two fuel economy cards differently, for example "All time" and "Last 25 days".
6. After saving a partial fill, say how much it added, for example "£20.00 added to December's spending".

```json
[
  {"title": "Weekly and monthly projections overstate spend and distance by about 40%", "where": "Dashboard, Show spending (Weekly/Monthly)", "steps": [21, 27, 28], "severity": 3, "kind": "data", "suggestion": "The window 'last 25 days' includes the distance driven before its first fill-up (408.6 km from 25 Nov to 7 Dec), so 753 mi and 103.46 GBP that actually cover about 36 days are divided by 25 days. The result is 917 mi and 125.96 GBP a month, against a real history of about 630 mi and about 94 GBP a month. Measure the window from the fill-up before the first counted one, or leave out the first fill-up's distance and cost."},
  {"title": "History shows older entries in km although the person uses miles", "where": "History list", "steps": [32, 35], "severity": 3, "kind": "data", "suggestion": "Convert every 'driven' distance to the display distance unit (503 km becomes 312.6 mi). Today's entry shows '187 mi driven' and the 20 Dec entry right below it shows '503 km driven'."},
  {"title": "Settings shows Distance 'km' while Log and Dashboard use miles", "where": "Settings, Units and currency", "steps": [41], "severity": 3, "kind": "bug", "suggestion": "Make the Settings distance button reflect the unit the dashboard and the log form actually use, or check whether the setup applied the distance unit. The person cannot tell which unit is in force."},
  {"title": "Price typed in pence (142.9) accepted silently, giving 0.14 L", "where": "Log form, Price per L", "steps": [6, 7], "severity": 3, "kind": "usability", "suggestion": "UK pumps show pence per litre. When the GBP price per litre is above about 10, offer 'Did you mean 1.429 GBP/L?', or accept pence. Also flag a worked-out amount that is implausibly small (0.14 L for 20 GBP)."},
  {"title": "Chart dates use US month/day order and overlap or get cut off", "where": "Dashboard, Fuel economy per tank and Price per L charts", "steps": [24, 25], "severity": 2, "kind": "visual", "suggestion": "Use the phone's date order (en-GB 7/12 or '7 Dec'), show fewer labels so they do not run together ('9/149/29'), and do not truncate them ('12/2' for 20 Dec, '12/3' for 31 Dec)."},
  {"title": "Price chart axis shows the same value twice", "where": "Dashboard, Price per L (GBP) chart", "steps": [25], "severity": 2, "kind": "visual", "suggestion": "The axis reads 1.5, 1.5, 1.4. Use enough decimals for the range (1.40 / 1.45 / 1.50)."},
  {"title": "Two 'Fuel economy' cards with different values and no explanation", "where": "Dashboard", "steps": [21], "severity": 2, "kind": "wording", "suggestion": "Label them, for example 'Fuel economy, all time 46.1' and 'Fuel economy, last 25 days 44.7'."},
  {"title": "Partial-fill confirmation does not say the cost was counted", "where": "Log form, snackbar after save", "steps": [18, 19], "severity": 1, "kind": "wording", "suggestion": "Add the amount, for example 'Partial fill saved: 20.00 GBP added to December. Fuel economy is worked out at your next full tank.'"},
  {"title": "Save snackbar covers the Recent stations chips", "where": "Log form after save", "steps": [19], "severity": 1, "kind": "visual", "suggestion": "Keep the chips visible above the snackbar, or let the snackbar time out sooner."}
]
```
