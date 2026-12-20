// Scoring prototype for Skyline Reflex.
// Prototyped and run in JetBrains Kotlin Playground (play.kotlinlang.org)
// during the hackathon submission period; output verified the 629-point check below.

data class Hit(val kind: String, val reactionMs: Int)

fun pointsFor(hit: Hit, combo: Int): Int {
    val base = when (hit.kind) {
        "gold" -> 250
        "cloud" -> 100
        "storm" -> -150
        else -> 0
    }
    val speedBonus = if (base > 0) maxOf(0, (900 - hit.reactionMs) / 10) else 0
    val comboBonus = if (base > 0) minOf(combo, 10) * 5 else 0
    return base + speedBonus + comboBonus
}

fun main() {
    val hits = listOf(Hit("cloud", 420), Hit("cloud", 350), Hit("gold", 610), Hit("storm", 300), Hit("cloud", 280))
    var combo = 0
    var score = 0
    for (hit in hits) {
        combo = if (hit.kind == "storm") 0 else combo + 1
        val gained = pointsFor(hit, combo)
        score += gained
        println("${hit.kind} ${hit.reactionMs}ms combo=$combo gained=$gained score=$score")
    }
    check(score == 629) { "Unexpected prototype score: $score" }
    println("Skyline Reflex scoring prototype OK: $score")
}
