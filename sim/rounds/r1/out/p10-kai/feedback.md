# Feedback: Kai (p10-kai), round 1

**Who I am:** Kai, 29, delivery driver in Melbourne. I use AUD, km, litres and L/100 km, and my phone is always in dark mode. I can't read my odometer, so I reset the trip meter at every fill-up and type in the trip distance. I've got about a year of history in the app.

**What I set out to do:**
1. Log a full tank using only the trip distance: 318.4 km, 29.61 L, $57.43 at BP.
2. Log a midday top-up that wasn't a full tank: 142 km, 15 L, $29.10 at Ampol.
3. See my spend for this month, for a typical month and for the past year. I need that for tax time.
4. Check the dashboard and charts are readable in dark mode, at night in the car.

## What happened

### Full tank with trip distance only: succeeded at first, then the number changed
- Steps 3–5: I typed 318.4 into "Distance since last fill-up" and left Odometer empty, then 29.61 L and 57.43 total. Price per L filled in as 1.94 AUD/L. That's right: 57.43 / 29.61 = 1.9395.
- Step 8: tapping the "BP" chip under Recent stations put BP in the station field. Handy.
- Step 11: "Fill-up saved. This tank: 9.3 L/100 km." Right: 29.61 / 318.4 × 100 = 9.30.
- Step 14: History showed "29.61 L · 57.43 AUD · 1.94 AUD/L | 318.4 km driven | 9.3 L/100 km · BP". December spent was 392.73 AUD, which is correct (72.93 + 93.35 + 77.67 + 91.35 + 57.43). Trip-only logging works.

### Partial top-up: partly succeeded, but it changed my full tank's number
- Steps 19–23: 142 km, 15 L, 29.10 total. Price worked out to 1.94. I switched off "Filled the tank" and tapped "Ampol". All easy.
- Step 26: "Partial fill saved. Fuel economy is worked out at your next full tank." Clear.
- Step 28: History marks it "Partial fill · Ampol". Good, no crazy L/100 km on it. But it sits *below* the BP fill, as if it happened earlier, even though I logged it after. And the BP full tank I had just saved changed from **9.3** to **9.7 L/100 km**. That's (29.61 + 15) / (318.4 + 142) = 9.69. So the app now thinks my top-up came *before* the BP fill and folded it into that tank. In real life the top-up came after. The BP tank really was 9.3, and the 15 L should wait for my next full tank, which is what the message in step 26 promised.
- The dashboard's "Last full tank: 9.7 L/100 km, Thu, 31 Dec 2026" and the last point of the "Fuel economy per tank" chart both show that wrong 9.7. There's no time-of-day field, so I have no way to say which of two fill-ups on the same day came first.

### Spending for this month, a typical month, and the year: partly succeeded
- "Spent this month 421.83 AUD": correct. The five December fills plus today's two add up to that.
- History header "32 fill-ups · 2,468.60 AUD": correct (the 30 old ones plus my two).
- Monthly view (step 31): "Based on last 20 days · 4 fill-ups", "Monthly spend 530.98 AUD … Projected from your recent fill-ups", "Monthly distance 3,186 km". The arithmetic matches. If I take the fill-ups from 12 Dec onwards (93.35 + 77.67 + 91.35 + 57.43 + 29.10 = 348.90 over 20 days), I get about 531 a month. But that's five fill-ups, not "4". And it's my busiest stretch of the year, starting on a fill-up that paid for the km before the window. My real typical month is about **206 AUD** (2,468.60 over 12 months; most months are 138–244 on the chart). So "Monthly spend 530.98" is 2.5× what I normally spend. It's the number I'd grab for a budget, and it's wrong for that.
- Weekly view (step 34): 122.12 AUD and 733 km, which is just the monthly figure ÷ 4.35. Same problem.
- Yearly view (step 36): "Past year spend 2,468.60 AUD" and "Past year distance 15,798 km" are both exactly right; I added them up. "Cost per km 0.156" is right too. But the header says "Based on last year · 4 fill-ups", and there are 32. Next to the real total there's "Yearly average spend 2,495.95 AUD … Projected". Two nearly identical yearly numbers side by side; I'm not sure which one to give my accountant.
- For tax I need the Australian financial year (1 July to 30 June). There's no way to pick a date range, so I'd have to add it up by hand from History.
- "Average price 1.959 AUD/L" and the overall "Fuel economy 8.0 L/100 km" match my own sums (1.959 and 7.98).

### Dark mode: mostly succeeded
- Steps 2–60, screens 1–20: everything is light text on near-black. The fields, toggle, chips, Save button, history cards and the red "Delete" are all easy to read. The cost-per-month chart (screens 9 and 13) has a clear light line, readable axis numbers (421.8 / 279.7 / 137.6) and month names Jan to Dec. Its shape matches my monthly totals, with the Dec spike at 421.83 and lows around Jun/Nov at 138.
- The two charts below it are hard to use, though for layout reasons more than colour. On "Fuel economy per tank" and "Price per L" (screens 13–16) the date labels run into each other and get cut off: "9/1 9/16 9/25 10/1 10/2 11/5 11/1 12/1 12/1 12/2 12/3 12/3". Several dates show as "12/1", which could be 1 Dec or 12 Dec, and the last two are both "12/3". They're also month/day, American style. In Australia 9/1 means 9 January.
- On "Price per L (AUD)" the y-axis reads "2.0, 2.0, 1.9". Two labels say the same thing, so I can't read prices off it. My prices range from 1.901 to 2.049, so the axis needs more decimals.
- The selected Weekly/Monthly/Yearly chip is only a slightly lighter grey than the others (screens 9–12). I can see it, but only just.

## Where I got stuck or confused

- Step 28: my full tank went from "9.3 L/100 km" to "9.7 L/100 km" after I logged a partial top-up later the same day. The partial shows *under* it, as if it came first.
- Step 31: "Based on last 20 days · 4 fill-ups" and "Monthly spend 530.98 AUD". It's not my typical month, and it's 5 fill-ups, not 4.
- Step 36: "Based on last year · 4 fill-ups". 32, surely. Also "Yearly average spend 2,495.95" next to "Past year spend 2,468.60": which is the real one?
- Steps 41–49: chart dates "10/1 10/2 11/5 11/1 12/1 12/1 12/2 12/3 12/3", cut off, overlapping and in US order. Price axis "2.0 / 2.0 / 1.9".
- Small thing: Odometer is the first field, and I never use it. I skip past it every time.

## What I liked

- Trip-only logging just works. I type the km since my last fill and the app does the rest, no odometer needed.
- Fill in any two of litres, price and total, and it works out the third.
- The Recent stations chips (BP, Ampol, 7-Eleven) save typing at the pump.
- "Partial fill saved. Fuel economy is worked out at your next full tank." is clear, and History marks it "Partial fill".
- Dark mode really is dark everywhere, and the text is crisp.
- "Past year spend" and "Past year distance" are exact, which is what I need at tax time.

## What I'd change (most important first)

1. Keep same-day fill-ups in the order I logged them (or let me set a time), and never change an already-confirmed tank's L/100 km because a partial was logged after it. My BP tank is 9.3, not 9.7.
2. Make "Monthly spend" mean a typical month: an average over my history (about 206 AUD), or at least label the 20-day figure "Last 20 days, projected" and show the long-run average next to it. Fix the fill-up count ("4" when it's 5 or 32).
3. Fix the chart date labels: day/month for Australia (31/12, not 12/31), with no clipping or overlapping. Show fewer labels if they don't fit.
4. Give the Price per L axis enough decimals that the labels differ (1.90 / 1.98 / 2.06).
5. Let me pick a date range, or the financial year, for spend and distance, so I can do my tax claim without adding up History.
6. Drop or rename "Yearly average spend … projected" when there's already a real "Past year spend". Two nearly equal numbers is confusing.
7. Make the selected Weekly/Monthly/Yearly chip stand out more in dark mode.
8. Remember that I use the trip meter and put "Distance since last fill-up" first, or tuck Odometer away.

```json
[
  {"title": "Partial fill logged after a full tank on the same day is treated as earlier and changes that tank's economy", "where": "History and Dashboard (Last full tank, Fuel economy per tank chart)", "steps": [11, 14, 26, 28, 31, 41], "severity": 3, "kind": "data", "suggestion": "The BP full tank saved as 9.3 L/100 km (29.61 L / 318.4 km) became 9.7 after a later 15 L partial on the same date was folded into it ((29.61+15)/(318.4+142)). Keep same-date entries in entry order (or store a time), list the newest first, and carry a partial forward to the next full tank, as the saved message says."},
  {"title": "'Monthly spend' is a 20-day projection, far above a typical month", "where": "Dashboard, Monthly and Weekly spending", "steps": [31, 34, 39], "severity": 3, "kind": "data", "suggestion": "Shows 530.98 AUD a month, while the past-year average is about 206 AUD (2,468.60 over 12 months). Show the long-run monthly average as the main figure, or label this one clearly as 'last 20 days, projected' and show the typical month beside it. Don't count the spend of the fill-up that opens the window."},
  {"title": "Wrong fill-up count in the 'Based on' line", "where": "Dashboard, spending section header", "steps": [31, 36], "severity": 2, "kind": "bug", "suggestion": "Monthly says '4 fill-ups' when 5 are in the last 20 days. Yearly says 'Based on last year · 4 fill-ups' when the past year has 32. Show the number of fill-ups actually used for each view."},
  {"title": "Chart date labels are US month/day, clipped and overlapping", "where": "Dashboard, Fuel economy per tank and Price per L charts", "steps": [41, 44, 46, 48], "severity": 3, "kind": "visual", "suggestion": "Labels read '9/1 9/16 9/25 10/1 10/2 11/5 11/1 12/1 12/1 12/2 12/3 12/3', so 12/1 and 12/12 look the same, two labels read 12/3, and en-AU readers see 9/1 as 9 January. Use the locale's short date (31/12 or 31 Dec), thin out labels to those that fit, and never truncate them."},
  {"title": "Price-per-litre axis labels repeat ('2.0, 2.0, 1.9')", "where": "Dashboard, Price per L (AUD) chart", "steps": [41, 44], "severity": 2, "kind": "visual", "suggestion": "Prices range from 1.901 to 2.049 AUD/L. Use 2 or 3 decimals on this axis so every label is distinct and readable."},
  {"title": "No way to see spend for a chosen period such as the Australian financial year", "where": "Dashboard, spending section", "steps": [33, 36], "severity": 2, "kind": "missing", "suggestion": "Add a date-range or financial-year option (1 Jul to 30 Jun for en-AU) showing spend, distance and fill-up count, for tax claims."},
  {"title": "Projected yearly figure shown next to the real past-year total", "where": "Dashboard, Yearly view", "steps": [36], "severity": 2, "kind": "wording", "suggestion": "'Yearly average spend 2,495.95 (projected)' next to 'Past year spend 2,468.60' is confusing when a full year of data exists. Show the real total first and drop or demote the projection."},
  {"title": "Selected period chip barely stands out in dark mode", "where": "Dashboard, Weekly/Monthly/Yearly chips", "steps": [31, 34, 36, 39], "severity": 1, "kind": "accessibility", "suggestion": "Give the selected chip a stronger fill or a check mark, not just a slightly lighter grey."},
  {"title": "Odometer field comes first for a trip-meter user", "where": "Log screen", "steps": [3, 19, 59], "severity": 1, "kind": "usability", "suggestion": "When recent fill-ups were logged by trip distance only, put 'Distance since last fill-up' first or collapse Odometer."}
]
```
