# Feedback: p06-tom (round 1)

**Who I am:** Tom, 45, from Vancouver. Home currency CAD, car in km and litres, about 40 fill-ups logged over the past year. Right now I'm on a road trip through Washington and Oregon, paying in USD per US gallon.

**What I set out to do:**
- Log a US fill-up in gallons and USD and see it counted in CAD (S5.1).
- Log a second US fill-up the same day (Oregon).
- See my trip costs in my own units and in CAD (S2.4).
- Switch home currency to USD to see the trip in US dollars, then back to CAD, and check that the totals come back the same (S5.3).
- Check the no-signal case (S5.2). I had signal today, so I could not really test it.

## What happened

**1. First US fill-up, Chevron, Centralia (S5.1): succeeded.** Step 3 odometer 109310. The app filled in "615" km since my last Costco fill at 108,695 km. Correct. Steps 5 and 7: the "L" chip opened a small L / gal menu and I picked gal (screen-2). Steps 8 and 9: 10.6 gal at 3.899. The app worked out "41.33" total (screen-3), and 10.6 × 3.899 = 41.33, correct. Steps 10 and 12: the "CAD" chip next to Total paid opened a currency list and I picked USD. The field now reads "USD/gal" (screen-4). Station, octane and note went in via "More details" (screen-5). Step 20 saved: "Fill-up saved. This tank: 6.5 L/100 km." (screen-6). My own math: 10.6 US gal = 40.1 L, and 40.1 / 615 km = 6.5 L/100 km. It agrees, so it is using US gallons.

In History (step 23, screen-7) the card reads "10.6 gal · 41.33 USD · 3.899 USD/gal ≈ 56.62 CAD". That's exactly what I wanted: what I paid and what it is in my money. 56.62 / 41.33 = 1.37, a believable rate. The totals add up: December "133.77 CAD spent" = 77.15 + 56.62, and "41 fill-ups · 3,042.49 CAD" = 2,985.87 + 56.62.

**2. Trip costs on the dashboard in my units (S2.4): partly succeeded.** The money is right: "Spent this month: 133.77 CAD" (step 26, screen-8), and the 21-day block is consistent (1,722 km × 0.113 CAD/km ≈ 194 CAD = "193.89 CAD"). The fuel economy numbers are right (8.8 overall, 6.5 last tank, 7.6 for the last 21 days = 90.65 L / 1,188 km). The cost-per-month chart matches my history (January 337.43, November 244.18). **But the app quietly changed my whole app to gallons.** Picking "gal" for one US fill-up also changed Settings > Fuel amount to "gal" (screen-15). Now the dashboard says "Average price: 6.11 CAD/gal", and the chart is "Price per gal (CAD)" (screen-8, screen-9). The number is right (1.614 CAD/L × 3.785 = 6.11), but I'm Canadian and I think in litres. I never asked to change that setting, and I only found out because I opened Settings for something else.

**3. Second US fill-up, Shell, Oregon: failed, and I lost the entry.** Step 31: the form remembered gal and USD, which is what I wanted on the trip (screen-10). Steps 34 to 37: odometer 109792 (it filled "482" km, correct), 11.9 gal, total 50.57. The app worked out "4.25" USD/gal (50.57 / 11.9 = 4.25, correct; screen-11). Step 41: I tapped "Save fill-up" and **it did not save**. The test log shows the app failed with "mixed currencies in dataset: [CAD, USD]". On screen nothing changed and there was no message at all (screen-12, screen-13). History afterwards still says "41 fill-ups · 3,042.49 CAD" (step 43, screen-14). The Oregon fill-up isn't there. On a real phone I'd expect the app to crash or just do nothing, and I'd have no idea whether my fill-up was recorded. The first USD fill-up (where I typed the price per gallon) worked. The second (where I typed the total) did not. I can't tell from outside whether that difference matters, but it's the only one I can see.

**4. Switch home currency to USD and back (S5.3): succeeded.** Steps 46 to 49: Settings > Home currency CAD > USD. The dashboard (step 50, screen-16) shows "Spent this month: 97.64 USD", "Average price: 4.46 USD/gal" and "Monthly spend: 141.53 USD". That's all consistent with the same 1.37 rate: 77.15 / 1.37 + 41.33 = 97.64, and 6.11 / 1.37 = 4.46. Steps 52 to 55: back to CAD. Every number came back exactly as before: 133.77, 6.11, 193.89, 1,722, 7.6, 0.113 (screen-17 vs screen-8). Good.

**5. No signal (S5.2): not tested.** I had signal. The only thing I can say is that Settings explains "Rates for fill-ups in other currencies are downloaded once and kept on this phone." That reassures me, but it doesn't show which rate was used or when.

**6. Back home (step 58, screen-18).** The form still says "gal" and "USD" even though my home currency is CAD again. The chips show it, so it's visible if I look. But next week at Costco in Burnaby I'll probably type litres and CAD into a gal/USD form without noticing.

No step failed because of a wrong label guess. "L", "gal", "CAD", "USD", "More details", "Octane" and "Note" were all where I expected.

## Where I got stuck or confused

- Step 41: Save did nothing on the second US fill-up. No error, no confirmation, no new entry in History.
- Settings showed "Fuel amount: gal" (screen-15), which I never set. It changed because I switched the unit on one fill-up. Now my averages are in "CAD/gal".
- "gal" doesn't say US or imperial. Older Canadians still sometimes think in imperial gallons. The 6.5 L/100 km result shows it's US gallons, but the chip should say so.
- The date labels under the "Fuel economy per tank" and "Price per gal" charts are cut off: "10/1 10/2 10/3 11/1 11/2 11/3 12/1 12/3" (screen-9). "12/3" is really Dec 31, and "10/1" is Oct 14. That's misleading.
- After switching home currency back to CAD, the log form still says "USD" (screen-18). Nothing tells me that the form currency is separate from home currency.

## What I liked

- The history card for the US fill-up, "41.33 USD · 3.899 USD/gal ≈ 56.62 CAD", is perfect. It shows both the money I paid and my home money.
- The unit and currency chips right on the fields are quick to find at a pump.
- Distance since the last fill-up and the missing third value (total or price) are worked out for me, and correctly.
- Switching home currency is clean and reversible. Every number came back identical.
- The save message gives me this tank's economy immediately.

## What I'd change (most important first)

1. Fix the save failure for a second foreign-currency fill-up. At the very least, never fail silently: tell me it wasn't saved and keep what I typed.
2. Picking gal or USD on one fill-up should not change my app-wide settings. Keep my dashboard in litres and CAD unless I change Settings myself.
3. Label gallons as "US gal" (and offer "imp gal" if supported).
4. Make it obvious when the log form is in a different unit or currency from my settings, e.g. a small banner "Logging in US gal and USD", or ask once when I'm back on home units.
5. Show the exchange rate and date used on a converted fill-up ("1 USD = 1.370 CAD, Dec 31") and, when offline, say which ones are still waiting.
6. Fix the cut-off chart date labels (show fewer labels, or rotate them).

```json
[
  {"title": "Saving a second USD fill-up fails silently: 'mixed currencies in dataset: [CAD, USD]'; entry lost", "where": "Log screen, Save fill-up (fill-up in USD, total entered, after an earlier USD fill-up)", "steps": [41, 42, 43], "severity": 4, "kind": "bug", "suggestion": "Allow any mix of currencies when saving and computing; if a save fails, show an error and keep the typed values in the form."},
  {"title": "Choosing gal on one fill-up silently changes the app-wide Fuel amount setting to gal", "where": "Log form unit chip -> Settings > Fuel amount; Dashboard average price and price chart", "steps": [7, 26, 29, 46], "severity": 3, "kind": "bug", "suggestion": "Treat the form's unit and currency chips as per-fill-up choices and leave the Settings units (and the dashboard units) unchanged."},
  {"title": "Chart date labels cut off ('12/3' for Dec 31, '10/1' for Oct 14)", "where": "Dashboard, Fuel economy per tank and Price per gal charts", "steps": [29, 30], "severity": 3, "kind": "visual", "suggestion": "Show fewer x-axis labels, shorten to month names, or rotate labels so dates are never truncated."},
  {"title": "'gal' does not say US or imperial gallons", "where": "Log form fuel unit menu, Settings > Fuel amount", "steps": [5, 7], "severity": 2, "kind": "wording", "suggestion": "Label it 'US gal' (and 'imp gal' if supported)."},
  {"title": "Log form stays on gal/USD after home currency is back to CAD, with only small chips to show it", "where": "Log screen", "steps": [31, 58, 59], "severity": 2, "kind": "usability", "suggestion": "Show a clear note when the form's unit or currency differs from Settings, with a one-tap 'back to L and CAD'."},
  {"title": "No visible exchange rate or rate date on converted fill-ups; no way to tell what happens offline", "where": "History card for USD fill-up, Settings > Exchange rates", "steps": [23, 47], "severity": 2, "kind": "missing", "suggestion": "Show the rate and its date on converted entries (e.g. in the edit view), and mark entries waiting for a rate when offline."}
]
```
