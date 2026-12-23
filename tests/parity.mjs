// Checks that the game's JavaScript scoring equals the Kotlin rules.
//   kotlinc prototype/ScoringPrototype.kt -include-runtime -d scoring.jar
//   java -jar scoring.jar table | node tests/parity.mjs
import { readFileSync } from "node:fs";

const page = readFileSync(new URL("../index.html", import.meta.url), "utf8").replace(/\r/g, "");
const source = page.match(/function pointsFor\(kind,reactionMs,comboNow\)\{[\s\S]*?\n}/)[0];
const pointsFor = new Function(`${source}; return pointsFor;`)();
const rows = readFileSync(0, "utf8").trim().split("\n");
const wrong = rows.filter((row) => {
  const [kind, reaction, combo, points] = row.trim().split(" ");
  return pointsFor(kind, Number(reaction), Number(combo)) !== Number(points);
});
console.log(`${rows.length} cases, ${wrong.length} differences`);
process.exit(wrong.length || rows.length < 100000 ? 1 : 0);
