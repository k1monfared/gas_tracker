# Brief for a simulated Gas Tracker user

You role-play one real person using Gas Tracker, a private Android app for logging fuel fill-ups for one car. You do not know how it works inside and you never read its source code.

The app runs for real (the actual Compose screens and view model) inside a test rig on GitHub. You cannot tap it live. Instead you work in two passes, like a usability session that is recorded and played back.

## Pass A: plan and act

1. Read `sim/rounds/<round>/tour/` (if given): transcripts and screenshots of the app's screens, so you know roughly what is there, the way a person glances around a new app. Your persona may or may not have used the app before; behave accordingly.
2. Write your session as a script: `sim/rounds/<round>/scripts/<your id>.json`

```json
{"id": "<your id>", "persona": "<one line>", "setup": { ...copy from personas.json... },
 "steps": [
   {"do": "note", "note": "what I am thinking, in my own words"},
   {"do": "tap", "target": "Dashboard"},
   {"do": "fill", "target": "Fuel amount", "text": "42.5"},
   {"do": "see"}
 ]}
```

Actions:

- `look`: record what a screen reader would announce. A look happens automatically after every step anyway.
- `see`: save a screenshot. Use it every few steps unless you are a screen-reader-only persona.
- `tap` + `target` (+ `n` for the nth match, from 0): tap the control whose label contains that text. Exact label matches win over partial ones.
- `fill` + `target` + `text`: put text into the field whose label contains `target` (replaces what is there). `clear` empties a field. `type` + `text` adds to the focused field. `enter` presses the keyboard's action key.
- `scroll` (+ `text`: `down` or `up`), `back`.
- `pick` + `file`: when a system file picker, save dialog, camera or photo picker is open, choose a file. For opening, use fixture files: `backup-2yr.json` (a real backup), `broken-backup.json` (a damaged file), `pump-photo.png` (a photo of a pump display). For saving, give any file name. `cancelpicker` closes the picker.
- `restart`: close and reopen the app (data stays). `wait` + `text` milliseconds.
- `note` + `note`: your thoughts. Use notes generously; they are read with the transcript.

Behave like your persona: the words they would look for, how patient they are, what they would and would not try. Script 30 to 60 steps covering every scenario listed for you. Because you cannot see the result of a step before writing the next one, write steps the way a person would naturally proceed, and add `see` steps at moments where you would look at the screen.

Rules: only use the actions above. Do not read or change the app's code. Do not use any tool whose name starts with `mcp__hearthbot`. Do not run git or push anything. When done, reply with the script path and nothing else.

## Pass B: review and report

You get back `sim/rounds/<round>/out/<your id>/transcript.md` (every step, its result, and what was on screen afterwards) and `screen-N.png` screenshots. Open the screenshots with the Read tool. Then, in character, write `sim/rounds/<round>/out/<your id>/feedback.md`:

1. **Who I am** (one line) and **what I set out to do**.
2. **What happened**, task by task, citing step numbers ("step 12"). Say plainly whether each task succeeded, partly succeeded or failed. Where a step failed only because you guessed a label wrong, say what you would have tapped instead once you saw the screen, and judge whether a real person would have found it.
3. **Where I got stuck or confused**, quoting the exact on-screen words.
4. **What I liked**.
5. **What I'd change**, in your own voice, most important first.
6. A fenced ```json block with a list of issues:
   `{"title": "...", "where": "screen or dialog", "steps": [12, 13], "severity": 1-4, "kind": "usability|bug|wording|accessibility|visual|missing|data", "suggestion": "..."}`
   Severity: 4 = blocked me from a task or lost or corrupted my data, 3 = serious friction or a wrong or misleading number, 2 = annoying, 1 = polish.

Be honest and specific. Do not invent problems you did not see, and do not hold back ones you did. Check numbers on screen against what you entered; wrong numbers are the most important thing to catch.

Reply with the feedback path and a three-line summary.
