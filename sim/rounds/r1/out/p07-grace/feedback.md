# Feedback: Grace (p07-grace), round 1

**Who I am:** Grace, 71, retired teacher in Ottawa. My phone's text is set very large (1.6). My daughter installed this app. I'm not confident with apps, and I read every word.

**What I set out to do:** Set the app up the first time (kilometres, litres, Canadian dollars, L/100 km), record today's fill-up at the Petro-Canada (odometer 87,452, 38.6 litres, $61.38), check that it was saved, and see whether everything fits on my screen with my big letters.

## What happened

**1. First launch: picking units (S1.1). Succeeded.**
The first screen said "Welcome to Gas Tracker. Pick the units you use. You can change them later in Settings." (step 0, screen-1). km, L and CAD were already right, which was a relief. I tapped the fuel economy button to see what the choices meant (step 7). A small menu came up with "L/100 km, km/L, mpg (US), mpg (UK)" (screen-3), but there were no words to explain them, and the menu's letters were much smaller than the rest of my screen. I kept L/100 km (step 10) and pressed "Save and start" (step 14). The welcome box went away and the form moved up (screen-6).

**2. Recording today's fill-up (S1.2). Succeeded, with one worry.**
- Odometer 87452 went in fine (step 17, screen-7). The date already said "Thu, Dec 31, 2026", which is today.
- Fuel amount 38.6 went in fine (step 20).
- I typed "$61.38" out of habit (step 21). The box showed "$61.38" (screen-8). It gave no warning, but the "Price per L" box stayed empty, so I couldn't tell whether the app had taken my number. I typed it again without the sign (step 24), and then the price box filled in "1.59 CAD/L" with "worked out from the amount and total" under it (screen-9). That is correct: 61.38 ÷ 38.6 = 1.59. I would never have known the dollar sign was the problem if I hadn't tried again.
- I left "Filled the tank" on and the "I forgot to log a fill-up before this one" box unticked (steps 26 to 28, screen-10). Both had a full sentence under them explaining what they do. I liked that.
- I typed "Petro-Canada" as the station (step 29) and pressed "Save fill-up" (step 33). The button was big and nothing was cut off (screen-11).

**3. Seeing that it was saved (S1.9). Succeeded.**
A dark box at the bottom said "First fill-up saved. Fuel economy shows up after your next full tank." (step 33, screen-12). That's clear. The form emptied, and "Petro-Canada" came up under "Recent stations", which will save me typing next time. After that the odometer box said "last logged: 87,452 km" (screen-20), which also told me it had worked.

**4. Checking the numbers. Succeeded; the numbers are right.**
- History (step 44, screen-16): "Thu, Dec 31, 2026 · 38.6 L · 61.38 CAD · 1.59 CAD/L · Odometer 87,452 km · Petro-Canada". All of it matches my receipt. The month heading said "December 2026, 61.38 CAD spent".
- Dashboard (step 40, screen-14): "Spent this month 61.38 CAD" and "Average price 1.59 CAD/L" are both right. Fuel economy showed a dash, with the line "Fuel economy shows up after two full tanks with odometer readings." That is fair for a first fill-up.

**5. Large text, nothing cut off (S6.1). Partly succeeded.**
Most of the app reads very well at my size: the form, the switches, the History card, Settings and the buttons. But:
- The tab names along the top are broken in the middle of the word on every screen: "Dashb / oard", "Histor / y", "Settin / gs" (all screenshots, e.g. screen-1 and screen-14). Only "Log" fits. As a teacher, I find that hard to read, and it made me unsure I was reading the words right.
- The fuel economy menu (screen-3) and the calendar's "Select date", "Cancel" and "OK" (step 36, screen-13) are in small print and don't grow with my text setting.
- In History the price unit breaks across lines as "1.59 CAD/" and then "L" (screen-16).

I could still reach every control. I didn't open Backup (my daughter does that), so I can't speak to it.

## Where I got stuck or confused

- Typing "$61.38" (step 21): the box accepted it without a word, and "Price per L" stayed blank. I couldn't tell whether it had counted my money.
- The tabs "Dashb oard", "Histor y", "Settin gs": the words are chopped.
- "L/100 km, km/L, mpg (US), mpg (UK)" with no explanation. I wanted to know which one my car's little screen uses.
- On the Dashboard the words "Fuel economy" appear twice (top, and again lower down in the spending part), both with just "-". Lower down, "Distance in view -" and "Cost per km -" are only dashes too. The dashes don't tell me anything.
- "Based on last 1 days · 1 fill-up" (screen-14) and "1 fill-ups · 61.38 CAD" (screen-16): "1 days" and "1 fill-ups" are bad grammar, and they make me trust the app a little less.
- The chart says "No distance data" (screen-15). Which distance? I gave the odometer.
- At the bottom of Settings: "Exchange rates come from frankfurter.dev". I don't know what that is, and I don't need it for my car.
- Small point: we write money as "$61.38" in Canada. The app writes "61.38 CAD" everywhere.

## What I liked

- Units were already set right for Canada. I only had to press "Save and start".
- Every switch and box has a full plain sentence explaining it. "Turn off if you did not fill up all the way" is exactly how I'd say it.
- The price per litre worked itself out, and it told me so: "worked out from the amount and total".
- The saved message was plain and stayed long enough for me to read it. Seeing "last logged: 87,452 km" afterwards was reassuring.
- The History card is big, clear and has everything from my receipt on it.
- The Save button is big and wasn't hidden.

## What I'd change (most important first)

1. Fix the tab names so they never break in the middle of a word. Use smaller tab text, icons with words under them, or let the words wrap whole.
2. Let me type a dollar sign (or a comma) in the money box, or tell me right away that it should be just numbers. Don't leave the price box quietly empty.
3. Make the fuel economy menu and the calendar buttons follow my large text, and add a short line saying what each fuel economy choice means ("L/100 km: litres used for every 100 km, lower is better").
4. On the Dashboard, replace the dashes with words ("Needs one more full tank") and don't say "Fuel economy" twice.
5. Fix "1 days" and "1 fill-ups".
6. Keep "CAD/L" together on one line in History.
7. Consider showing "$" for Canadian dollars when the phone is set to Canada.

```json
[
  {"title": "Tab labels break mid-word at large text", "where": "Top tab bar (all screens)", "steps": [0, 14, 40, 44, 47, 54], "severity": 3, "kind": "visual", "suggestion": "At font scale 1.6 the tabs read 'Dashb/oard', 'Histor/y', 'Settin/gs'. Prevent breaking inside words: allow whole-word wrapping, shrink tab text within limits, use icon plus label, or make tabs scrollable."},
  {"title": "Dollar sign in Total paid accepted silently but not understood", "where": "Log form, Total paid field", "steps": [21, 22, 24], "severity": 3, "kind": "usability", "suggestion": "Either strip a leading currency symbol (and thousands separators) when parsing, or show an inline error such as 'Type the amount without $'. The Price per L field stayed blank with no explanation."},
  {"title": "Fuel economy menu text does not scale with large font and has no explanation", "where": "Welcome card / Settings, fuel economy pop-up menu", "steps": [7, 8], "severity": 2, "kind": "accessibility", "suggestion": "Use the body text style that follows the system font scale for menu items, and add a one-line description per option (for example 'L/100 km: litres per 100 km, lower is better')."},
  {"title": "Date picker title and Cancel/OK stay small at large text", "where": "Select date dialog", "steps": [36, 37], "severity": 2, "kind": "accessibility", "suggestion": "Check the date picker at font scale 1.6+; make sure the headline, 'Select date' and the Cancel/OK buttons follow the font scale, or use a larger theme style for them."},
  {"title": "Dashboard shows bare dashes and repeats 'Fuel economy'", "where": "Dashboard, first-fill-up state", "steps": [40, 41], "severity": 2, "kind": "wording", "suggestion": "Replace '-' with a short reason ('Needs one more full tank', 'Needs two odometer readings'). Give the second Fuel economy tile in the spending section a distinct name, such as 'Fuel economy in this period', or hide it when empty."},
  {"title": "Plural grammar: '1 days', '1 fill-ups'", "where": "Dashboard spending summary; History header", "steps": [40, 44], "severity": 1, "kind": "wording", "suggestion": "Use plural resources: '1 day', '1 fill-up'."},
  {"title": "Price unit wraps as 'CAD/' + 'L' in History card", "where": "History entry card", "steps": [44, 45], "severity": 1, "kind": "visual", "suggestion": "Keep a value and its unit together with non-breaking characters, or move price per unit to its own line at large font scales."},
  {"title": "'No distance data' chart message is unclear after entering an odometer", "where": "Dashboard, Fuel economy per tank chart", "steps": [42, 43], "severity": 1, "kind": "wording", "suggestion": "Say what is needed, for example 'Shows up after your next full tank'."},
  {"title": "Money shown as '61.38 CAD' rather than '$61.38' for a Canadian user", "where": "Dashboard, History", "steps": [40, 44], "severity": 1, "kind": "wording", "suggestion": "When the home currency matches the phone's locale currency, consider formatting with the local symbol ($61.38), keeping the currency code only when several currencies appear."},
  {"title": "Technical 'frankfurter.dev' note in Settings", "where": "Settings, Backup and restore footer", "steps": [49, 50], "severity": 1, "kind": "wording", "suggestion": "Use plainer words ('exchange rates are downloaded from a free online service') or move the service name to an About section."}
]
```
