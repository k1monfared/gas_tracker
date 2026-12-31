# Feedback: p06-tom (round 2)

**Who I am:** Tom, 45, from Vancouver. Home currency CAD, car in km and litres, about 40 fill-ups logged over the past year. I'm on a road trip through Washington and Oregon, paying in USD per US gallon.

**What I set out to do:** the same as last time, step for step.
- Log a US fill-up in gallons and USD and see it counted in CAD (S5.1).
- Log a second US fill-up the same day (Oregon).
- See my trip costs in my own units and in CAD (S2.4).
- Switch home currency to USD to see the trip in US dollars, then back to CAD, and check the totals come back the same (S5.3).
- The no-signal case (S5.2). I had signal again, so I still couldn't really test it.

## What happened

**1. First US fill-up, Chevron, Centralia (S5.1): succeeded.** Step 3: odometer 109310, and the app filled in "615" km since my last Costco fill at 108,695. Correct. Steps 5 and 7: the "L" chip opened a menu with "L" and "gal (US)" (screen-2), and I picked gal (US). Steps 8 and 9: 10.6 gal at 3.899. It worked out "41.33" (screen-4), and 10.6 × 3.899 = 41.33, correct. Steps 10 and 12: the "CAD" chip switched to USD, and the price field now says "USD/gal". Station, octane and note went in through "More details". Step 20 saved: "Fill-up saved. This tank: 6.5 L/100 km." (screen-6). My math: 10.6 US gal = 40.13 L, and 40.13 / 615 km = 6.5 L/100 km. It agrees.

History (step 23, screen-7): "40.13 L · 41.33 USD · 1.03 USD/L ≈ 56.62 CAD (1 USD = 1.37 CAD)". 41.33 × 1.37 = 56.62, and 3.899 / 3.785 = 1.03 USD/L, so the numbers are right. December "133.77 CAD spent" = 77.15 + 56.62, and "41 fill-ups · 3,042.49 CAD". Good. The rate is now shown, which I asked for last time. But the card now shows litres and USD per litre instead of the 10.6 gal and 3.899 USD/gal on my receipt. More on that below.

**2. Trip costs on the dashboard in my units (S2.4): succeeded.** Step 26 (screen-8): "Spent this month: 133.77 CAD", "Average price: 1.614 CAD/L", "Last full tank: 6.5 L/100 km". This time everything is in litres and CAD, the way I think. Picking gallons for one fill-up didn't touch my settings. Settings still says "Fuel amount: L" at step 46 (screen-14). The lower charts (step 29, screen-9) are "Fuel economy per tank (L/100 km)" and "Price per L (CAD)". The latest price point is "1.411 CAD/L", and 1.03 USD/L × 1.37 = 1.411. Correct. The cost-per-km block checks out too: 210.58 / 1,580 = 0.133 CAD/km.

**3. Second US fill-up, Shell, Oregon: saved, but the fuel economy is wrong.** Step 31: the form remembered gal (US) and USD (screen-10). Steps 34 to 36: odometer 109792 (it filled in "482" km, correct), 11.9 gal, total 50.57. It worked out "4.25" USD/gal, and 50.57 / 11.9 = 4.25. Correct. No duplicate warning came up for a second fill-up on the same day, which is right, because these were two real fills. Step 41: **it saved this time**: "Fill-up saved. This tank: 7.8 L/100 km." (screen-12). History (step 43, screen-13): "42 fill-ups · 3,111.77 CAD", December "203.05 CAD spent", and the card "45.05 L · 50.57 USD · 1.123 USD/L ≈ 69.28 CAD". Checking the money: 50.57 × 1.37 = 69.28, 133.77 + 69.28 = 203.05, and 3,042.49 + 69.28 = 3,111.77. All correct.

**But the 7.8 is wrong.** I filled the tank at both stops ("Filled the tank" was on both times). The Shell tank is 45.05 L over 482 km, which is 9.3 L/100 km, not 7.8. And the Chevron card has lost its "6.5 L/100 km". It now reads just "Chevron · Octane 87" (screen-13, compare screen-7). 7.8 is what you get if you lump both stops together: (40.13 + 45.05) / (615 + 482) = 85.18 / 1,097 = 7.8. So after the second fill-up the app seems to treat the Chevron fill as if it wasn't a full tank, or merges the two same-day fills. The dashboard follows suit with "Last full tank: 7.8 L/100 km" (step 55, screen-16). I'd have believed 7.8 if I hadn't done the math.

**4. Switch home currency to USD and back (S5.3): succeeded.** Steps 48 and 49: Settings > Home currency CAD > USD. Dashboard (step 50, screen-15): "Spent this month: 148.21 USD", "Average price: 1.177 USD/L", "Monthly spend: 171.40 USD", "0.098 USD/km". All consistent with 1.37: 203.05 / 1.37 = 148.21, 1.612 / 1.37 = 1.177, 234.82 / 1.37 = 171.40. Steps 53 and 54: back to CAD. Step 55 (screen-16): 203.05 CAD, 1.612 CAD/L, 234.82 CAD, 1,749 km, 8.6 L/100 km, 0.134 CAD/km. They match the USD numbers times 1.37, and the 203.05 matches History. Distance and economy didn't move. Good. I also spotted a "Show costs in" chip at the top of the Dashboard. I could have used that instead of changing my home currency, which is nicer.

**5. No signal (S5.2): not tested.** I had signal. Settings still only says "Rates for fill-ups in other currencies are downloaded once and kept on this phone." The history card shows the rate but not its date.

**6. Back home (step 58, screen-17).** The form still says "gal (US)" and "USD", with only the small chips to show it. Same as last time.

No step failed because of a wrong label guess. "gal" matched "gal (US)", and everything else was where I expected.

## Round 1 issues: fixed or not

1. **Saving a second USD fill-up failed silently and the entry was lost: fixed.** Step 41 saved with "Fill-up saved. This tank: 7.8 L/100 km.", and step 43 shows 42 fill-ups with the Shell entry and correct money. (The economy figure is a new problem, listed below.)
2. **Choosing gal on one fill-up changed the app-wide Fuel amount setting: fixed.** Settings still shows "Fuel amount: L" (step 46, screen-14), and the dashboard shows "1.614 CAD/L" and "Price per L (CAD)" (steps 26 and 29).
3. **Chart date labels cut off: mostly fixed.** The labels are now "30 Jun", "22 Aug", "21 Oct", which are readable dates (screen-9, step 30). But the last one is still clipped at the right edge: "31 D".
4. **"gal" didn't say US or imperial: fixed.** The menu and chip say "gal (US)" (steps 5 and 7, screen-2, screen-4).
5. **Log form stays on gal/USD after going back to CAD, with only small chips: not fixed.** Step 58, screen-17: "gal (US)" and "USD", with no note or one-tap way back to L and CAD.
6. **No visible exchange rate or rate date; no way to tell what happens offline: partly fixed.** The rate is now on the card, "(1 USD = 1.37 CAD)" (steps 23 and 43). There's still no date for the rate, and I couldn't tell anything about offline behaviour from this run.

## Where I got stuck or confused

- Step 41: "This tank: 7.8 L/100 km." I expected about 9.3. And afterwards my Chevron fill-up no longer shows "6.5 L/100 km" in History (step 43).
- History now shows my US fill-ups as "40.13 L · 41.33 USD · 1.03 USD/L". My receipt says 10.6 gal at 3.899. To check the entry against the receipt I have to convert back in my head.
- "31 D" at the right end of both lower charts (screen-9).
- After going back to CAD the form still says "gal (US)" and "USD" (screen-17). Next week at Costco I'll probably type litres into it.

## What I liked

- The second fill-up saved, and every dollar figure on every screen added up to the cent.
- My dashboard stayed in litres and CAD even though I logged in gallons and USD. That's exactly what I asked for.
- "gal (US)" leaves no doubt.
- The card shows "≈ 56.62 CAD (1 USD = 1.37 CAD)", so I can see both the money and the rate.
- The "Show costs in" chip on the dashboard, and that switching currency there and back is clean.
- No pointless duplicate warning for two real fill-ups on one day.

## What I'd change (most important first)

1. Fix fuel economy when there are two full fill-ups on the same day. Each tank should get its own figure (6.5 and about 9.3), not one blended 7.8, and the first one shouldn't lose its number.
2. On the history card, show what I entered (10.6 gal (US), 3.899 USD/gal) next to or instead of the converted litres, so I can check it against the receipt.
3. Make it obvious when the form is in different units or currency from Settings, and give me a one-tap way back to L and CAD.
4. Add the date to the rate ("1 USD = 1.37 CAD, Dec 31"), and say which entries are still waiting for a rate when I'm offline.
5. Stop the last chart label from being clipped.

```json
[
  {"title": "Two full fill-ups on the same day get one blended economy figure (7.8 instead of about 9.3), and the first one loses its 6.5", "where": "Save message, History cards, Dashboard 'Last full tank'", "steps": [41, 43, 55], "severity": 3, "kind": "data", "suggestion": "Work out economy per full tank by odometer order even when the dates are the same: Chevron 40.13 L / 615 km = 6.5, Shell 45.05 L / 482 km = 9.3."},
  {"title": "History card for a gallon fill-up shows converted litres and USD/L, not the gallons and price per gallon I typed", "where": "History card for USD/gal fill-ups", "steps": [23, 43], "severity": 2, "kind": "usability", "suggestion": "Show the entered amount and price ('10.6 gal (US) · 3.899 USD/gal'), with the litre figures as a secondary line, or keep both."},
  {"title": "Log form stays on gal (US) and USD after home currency is back to CAD, with only small chips to show it", "where": "Log screen", "steps": [31, 58, 59], "severity": 2, "kind": "usability", "suggestion": "Show a clear note when the form's unit or currency differs from Settings, with a one-tap 'back to L and CAD'."},
  {"title": "Exchange rate shown without its date; nothing says what happens offline", "where": "History card for USD fill-ups, Settings > Exchange rates", "steps": [23, 43, 47], "severity": 2, "kind": "missing", "suggestion": "Add the rate's date ('1 USD = 1.37 CAD, Dec 31') and mark entries still waiting for a rate when there's no signal."},
  {"title": "Last x-axis date label clipped at the right edge ('31 D')", "where": "Dashboard, Fuel economy per tank and Price per L charts", "steps": [29, 30], "severity": 1, "kind": "visual", "suggestion": "Keep the last label inside the chart (right-align it or inset the axis)."}
]
```
