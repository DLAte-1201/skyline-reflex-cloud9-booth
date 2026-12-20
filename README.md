# Skyline Reflex — Cloud9 Booth Challenge

A 45-second, booth-ready reaction mini game built for **Category 3 (Fan Experience & Booth Mini Game)** of the Cloud9 x JetBrains Sky's The Limit Hackathon 2026.

**Play it:** https://dlate-1201.github.io/skyline-reflex-cloud9-booth/

## The booth problem

Fan booths need an experience that a visitor understands in seconds, finishes before the queue stalls, and wants to retry immediately. Skyline Reflex is one self-contained web page: no install, no account, no backend, and no personal data leaves the device.

## How to play

1. Enter an optional booth name and start a 45-second run.
2. Tap cloud orbs (+100) and rare gold orbs (+250) as fast as you can.
3. Avoid red storm tiles (−150, combo reset) and empty sky (−25, combo reset).
4. Faster taps earn a speed bonus; consecutive clean hits build a combo bonus.
5. Orbs spawn faster and shrink slightly as time runs down, so the last 10 seconds feel like a final team fight without copying any game assets.
6. The result screen shows score, clean hits, best combo, average reaction time, and accuracy. The top eight runs stay on a local booth leaderboard.

## Booth-ready details

- **Queue-friendly:** one run is 45 seconds, with instant replay and a leaderboard reset for staff.
- **Big-screen friendly:** fullscreen button, large targets, high-contrast HUD.
- **Input friendly:** mouse, touch, and keyboard-focusable orb buttons.
- **Shape + color coding:** clouds are round, gold is starred, storms are rotated red tiles with a lightning mark, so play does not rely on color alone.
- **Sound optional:** short WebAudio beeps with an on/off toggle; no audio files.
- **Offline tolerant:** a single `index.html` with no external assets, fonts, or network calls. Scores use `localStorage` only.
- **Original assets:** all visuals are CSS shapes and text symbols. No Riot Games or League of Legends assets, logos, or champion IP are used.

## Scoring model

```text
cloud = 100, gold = 250, storm = -150
speed bonus = max(0, floor((900 - reactionMs) / 10)) for clean hits
combo bonus = min(combo, 10) * 5 for clean hits
empty-sky tap = -25 and combo reset
```

## JetBrains tooling

The scoring model was prototyped in **JetBrains Kotlin Playground** (`play.kotlinlang.org`) before being ported to JavaScript. The exact prototype is in [`prototype/ScoringPrototype.kt`](prototype/ScoringPrototype.kt); running it prints each sample hit and verifies the expected total:

```text
cloud 420ms combo=1 gained=153 score=153
cloud 350ms combo=2 gained=165 score=318
gold 610ms combo=3 gained=294 score=612
storm 300ms combo=0 gained=-150 score=462
cloud 280ms combo=1 gained=167 score=629
Skyline Reflex scoring prototype OK: 629
```

This caught the combo-reset behavior for storm tiles before the browser version was wired to pointer events.

## Run locally

Open `index.html` in any modern browser, or serve the folder:

```bash
python3 -m http.server 8000
# then visit http://localhost:8000
```

## Tech

- HTML, CSS, and vanilla JavaScript in one file (`index.html`)
- Kotlin scoring prototype (`prototype/ScoringPrototype.kt`)
- GitHub Pages for the public demo

## AI disclosure

AI assistance was used during the hackathon submission period to draft code and copy. The game concept, scoring checks, and final submission were reviewed and tested in the browser; the Kotlin prototype above is the verification artifact for the scoring rules.

## License

MIT — see [`LICENSE`](LICENSE).
