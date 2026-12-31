# Feedback: p06-tom (round 3)

**Who I am:** Tom, 45, from Vancouver. Home currency CAD, car in km and litres, about 40 fill-ups logged over the past year. I'm on a road trip through Washington and Oregon, paying in USD per US gallon.

**What I set out to do:** the same as the last two times, step for step.
- Log a US fill-up in gallons and USD and see it counted in CAD (S5.1).
- Log a second US fill-up the same day (Oregon), both full tanks.
- See my trip costs in my own units and in CAD (S2.4).
- Switch home currency to USD to see the trip in US dollars, then back to CAD, and check the totals come back the same (S5.3).
- The no-signal case (S5.2). I had bars again, so I still couldn't really test it.

## What happened

**1. First US fill-up, Chevron, Centralia (S5.1): succeeded.** Step 3: odometer 109310, and the app filled in "615" km since my last Costco fill at 108,695. Correct. Steps 5 and 7: the "L" chip opened a menu with "L" and "gal (US)" (screen-2), and I picked gal (US). Steps 8 and 9: 10.6 gal at 3.899, and it worked out a total of "41.33" (10.6 × 3.899 = 41.33, correct). Before I switched currency the price field said "CAD/gal" (step 9), and after I tapped the "CAD" chip and picked USD it said "USD/gal" (step 12, screen-4). That's clear. Station, octane and note went in through "More details". Step 20: "Fill-up saved. This tank: 6.5 L/100 km." (screen-6). My math: 10.6 US gal = 40.13 L, and 40.13 / 615 km = 6.5. Agrees.

History (step 23, screen-7): "40.13 L · 41.33 USD · 1.03 USD/L" and "≈ 56.62 CAD (1 USD = 1.37 CAD)". 41.33 × 1.37 = 56.62, and 41.33 / 40.13 = 1.03. December "133.77 CAD spent" = 77.15 + 56.62. "41 fill-ups · 3,042.49 CAD". All correct. The card still shows litres and USD per litre, not the 10.6 gal and 3.899 USD/gal on my receipt.

**2. Trip costs on the dashboard in my units (S2.4): succeeded.** Step 26 (screen-8): "Spent this month: 133.77 CAD", "Last full tank: 6.5 L/100 km, Thu, Dec 31, 2026", "Average price: 1.614 CAD/L". Everything is in litres and CAD. Settings still says "Fuel amount: L" (step 46, screen-14), so the gallons stayed on that one fill-up. Lower charts (step 29, screen-9): "Fuel economy per tank (L/100 km)" latest 6.5, and "Price per L (CAD)" latest "1.411 CAD/L" (1.03 USD/L × 1.37 = 1.411, correct). Cost per km: 210.58 / 1,580 = 0.133 CAD/km, correct. The last chart label now reads "31 Dec" in full.

One thing I can't square: "Average price: 1.614 CAD/L" sits right next to "Spent this month", but this month I paid 133.77 CAD for 90.66 L, which is 1.476 CAD/L. 1.614 must be an all-time average. The economy tile next door says "all time"; this one doesn't say what period it covers.

**3. Second US fill-up, Shell, Oregon: succeeded.** Step 31: the form remembered gal (US) and USD (screen-10), with the chips showing it. Steps 34 to 36: odometer 109792 (it filled in "482" km, correct), 11.9 gal, total 50.57, and it worked out "4.25" USD/gal (50.57 / 11.9 = 4.25, correct). No duplicate warning for a second fill on the same day, which is right. Step 41: "Fill-up saved. This tank: 9.3 L/100 km." (screen-12). That's what I expected: 11.9 gal = 45.05 L, and 45.05 / 482 = 9.3.

History (step 43, screen-13): Shell card "45.05 L · 50.57 USD · 1.123 USD/L", "≈ 69.28 CAD (1 USD = 1.37 CAD)", "482 km driven", "9.3 L/100 km". And the Chevron card **still** shows "6.5 L/100 km". Money: 50.57 × 1.37 = 69.28, December 133.77 + 69.28 = 203.05, and 3,042.49 + 69.28 = 3,111.77 for "42 fill-ups". All correct.

**4. Switch home currency to USD and back (S5.3): succeeded.** Steps 48 and 49: Settings > Home currency CAD > USD. Dashboard (step 50, screen-15): "Spent this month: 148.21 USD", "Average price: 1.177 USD/L", "Monthly spend: 171.40 USD", "Cost per km: 0.098 USD/km", chart top "246". All consistent with 1.37: 203.05 / 1.37 = 148.21, 1.612 / 1.37 = 1.177, 234.82 / 1.37 = 171.40, 337 / 1.37 = 246. Steps 53 and 54: back to CAD. Step 55 (screen-16): 203.05 CAD (matches History), 1.612 CAD/L, 234.82 CAD, 1,749 km, 8.6 L/100 km, 0.134 CAD/km (234.82 / 1,749 = 0.134). "Last full tank: 9.3 L/100 km". Distance and economy didn't move. Clean round trip.

**5. No signal (S5.2): not tested.** I had signal. Settings still only says "Rates for fill-ups in other currencies are downloaded once and kept on this phone." The card shows the rate but not its date.

**6. Back on the Log screen (step 58, screen-17).** This changed a bit. The currency chip is back to "CAD", but the fuel chip still says "gal (US)" and the price field says "Price per gal". So the form is now half home settings, half road trip: gallons and Canadian dollars. Next week at Costco I'd type 50 litres into a gallon field without noticing.

No step failed because of a wrong label guess. "gal" matched "gal (US)", "Price per" matched "Price per gal", and everything else was where I looked.

## Round 2 issues: fixed or not

1. **Two full fill-ups on the same day got one blended economy figure (7.8), and the first lost its 6.5: fixed.** Step 41 says "This tank: 9.3 L/100 km.", step 43 shows Shell 9.3 and Chevron still 6.5 (screen-13), and the dashboard says "Last full tank: 9.3 L/100 km" (steps 50 and 55).
2. **History card for a gallon fill-up shows litres and USD/L, not what I typed: not fixed.** Steps 23 and 43: "40.13 L · 41.33 USD · 1.03 USD/L" and "45.05 L · 50.57 USD · 1.123 USD/L". No "10.6 gal" or "3.899 USD/gal" anywhere on the card.
3. **Log form stays on gal (US) and USD after going back to CAD, with only the small chips to show it: not fixed (changed).** Step 58, screen-17: the currency went back to "CAD", but the unit stayed "gal (US)". Still no note and no one-tap way back to L and CAD. A mixed gal + CAD form is arguably easier to get wrong than before.
4. **Exchange rate shown without its date; nothing says what happens offline: not fixed.** Steps 23 and 43 still show "(1 USD = 1.37 CAD)" with no date. Settings (step 46) has the same single sentence. Offline itself I can't tell, because I had signal.
5. **Last chart date label clipped ("31 D"): fixed.** Screen-9 shows "31 Dec" in full on both lower charts (step 30).

## Where I got stuck or confused

- "Average price: 1.612 CAD/L" next to "Spent this month: 203.05 CAD" (step 55). This month's fills work out to 203.05 / 135.71 L = 1.496 CAD/L. Nothing says the 1.612 is all-time.
- History still shows "40.13 L · 41.33 USD · 1.03 USD/L" for a receipt that says 10.6 gal at 3.899.
- "1.03 USD/L" has two decimals while the Shell card says "1.123 USD/L" and the CAD cards say "1.527 CAD/L". The old "1.57 CAD/L" on Nov 15 is the same. It looks like the trailing zero gets dropped. Small, but it caught my eye when I was checking the numbers.
- After switching back, the form says "gal (US)" and "CAD" (screen-17).
- "Based on since 5 Oct · 11 fill-ups" (screen-8, screen-16) reads oddly. "Based on fill-ups since 5 Oct" would be fine.
- The tab bar says "Dashboarc". The last letter is cut off on every screenshot.

## What I liked

- Each tank gets its own number now: 6.5 at Chevron, 9.3 at Shell, the same as on my calculator.
- Every money figure on every screen added up to the cent, in CAD and in USD, and the switch to USD and back was clean.
- My dashboard and Settings stayed in litres and CAD even though I logged in gallons and USD.
- The price field's suffix follows the chips ("CAD/gal" then "USD/gal"), so I can see what I'm typing in.
- "≈ 56.62 CAD (1 USD = 1.37 CAD)" on the card shows the money and the rate together.
- The chart dates are fully readable now.

## What I'd change (most important first)

1. Make it obvious when the Log form isn't on my usual units, and give me one tap back to L and CAD. Especially now that the currency resets but the gallons don't.
2. On the history card, show what I typed (10.6 gal (US), 3.899 USD/gal), with the litre figures as a second line if you like.
3. Say what period "Average price" covers, or make it this month to match the tile beside it.
4. Put the date on the rate ("1 USD = 1.37 CAD, Dec 31") and tell me which entries are waiting for a rate when I'm offline.
5. Small stuff: keep three decimals on per-litre prices, fix "Based on since", and fit "Dashboard" in the tab bar.

```json
[
  {"title": "Log form keeps gal (US) after home currency goes back to CAD, leaving a mixed gal + CAD form with only small chips to show it", "where": "Log screen", "steps": [31, 58, 59], "severity": 2, "kind": "usability", "suggestion": "Show a clear note when the form's unit or currency differs from Settings ('Using gal (US) for this fill-up'), with a one-tap 'Back to L and CAD'. Reset unit and currency together."},
  {"title": "History card for a gallon fill-up shows converted litres and USD/L, not the gallons and price per gallon I typed", "where": "History card for USD/gal fill-ups", "steps": [23, 43], "severity": 2, "kind": "usability", "suggestion": "Show the entered amount and price ('10.6 gal (US) · 3.899 USD/gal') as the main line, with litres as a secondary line."},
  {"title": "'Average price' tile doesn't say its period and doesn't match this month (1.612 shown, this month is 203.05 / 135.71 L = 1.496)", "where": "Dashboard, Average price tile", "steps": [26, 50, 55], "severity": 2, "kind": "wording", "suggestion": "Label it 'Average price, all time' like the economy tile, or show this month's average to match 'Spent this month'."},
  {"title": "Exchange rate shown without its date; nothing says what happens offline", "where": "History card for USD fill-ups, Settings > Exchange rates", "steps": [23, 43, 46], "severity": 2, "kind": "missing", "suggestion": "Add the rate's date ('1 USD = 1.37 CAD, Dec 31') and mark entries still waiting for a rate when there's no signal."},
  {"title": "Per-litre price drops its trailing zero ('1.03 USD/L', '1.57 CAD/L') while others show three decimals", "where": "History cards", "steps": [23, 43], "severity": 1, "kind": "visual", "suggestion": "Always show per-litre prices to three decimals (1.030, 1.570)."},
  {"title": "'Based on since 5 Oct' reads as a typo", "where": "Dashboard, Show spending section", "steps": [26, 50, 55], "severity": 1, "kind": "wording", "suggestion": "'Based on fill-ups since 5 Oct · 11 fill-ups' or 'Since 5 Oct · 11 fill-ups'."},
  {"title": "Tab label cut off as 'Dashboarc'", "where": "Tab bar, all screens", "steps": [13, 27, 47, 56], "severity": 1, "kind": "visual", "suggestion": "Let the tab labels fit (smaller text, or let the tabs size to their labels)."}
]
```
