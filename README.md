# Skyline Reflex: Cloud9 booth challenge

A 30-second reaction game for an event booth, for one player or two side by side.
Entry for Cloud9 x JetBrains "Sky's The Limit" 2026, Category 3 (Event Mini Game).

**Play it:** https://dlate-1201.github.io/skyline-reflex-cloud9-booth/

## The booth problem
A visitor has to understand it from a few metres away, finish before the queue
stalls, and want another go. Skyline Reflex is one web page: no install, no
account, no server, and nothing leaves the device.

## How to play
1. Tap **Tap to play**, or **2 players** to race side by side on one screen.
2. Pop clouds (+100), grab gold stars (+250), leave the red storm alone (-150, combo reset).
3. Faster taps add a speed bonus, clean streaks add a combo bonus, a tap on empty sky costs 25.
4. The sky gets busier as the clock runs down.
5. A top-five score enters three initials on screen. The page then returns to the attract screen by itself.

## Running a booth
- Open `index.html` once; it needs no network after that, including from a downloaded file.
- A round left untouched for 10 seconds goes back to the attract screen.
- Staff: hold the top-left corner for 3 seconds on the attract or result screen to clear the leaderboard.
- Keyboard: Space or 1 starts one player, 2 starts two. Two-player mode needs a multi-touch screen for both to tap at once.
- Targets differ by shape as well as colour: round cloud, round star, spiked storm.

## Scoring
```text
cloud = 100, gold = 250, storm = -150
speed bonus = max(0, floor((900 - reactionMs) / 10))   clean hits
combo bonus = min(combo, 10) * 5                        clean hits
empty-sky tap = -25 and combo reset
```

## JetBrains tooling
IntelliJ IDEA 2026.3.2, free features, no account, driven from its command line.

- `prototype/ScoringPrototype.kt` holds the scoring rules in Kotlin. It was
  compiled with the Kotlin compiler bundled in IDEA and run on the IDE's runtime.
- `tests/parity.mjs` compares the game's JavaScript with the Kotlin output over
  104,052 cases: 0 differences.
- IDEA's offline inspection (`inspect.bat`, Default profile) covered the project.
  It reported nothing in the Kotlin file. It led to two small clean-ups in the
  page style and the test.

Junie and JetBrains AI were not used.

## Run the checks
    kotlinc prototype/ScoringPrototype.kt -include-runtime -d scoring.jar
    java -jar scoring.jar
    java -jar scoring.jar table | node tests/parity.mjs

## AI use
The game, its code and these texts were written by AI coding agents working for
ReSeorch.AI. No Riot Games or League of Legends assets, names or data are used.
All visuals are drawn by the page itself. Not affiliated with or endorsed by
Cloud9, JetBrains or Riot Games.

## License
MIT, see [`LICENSE`](LICENSE).
