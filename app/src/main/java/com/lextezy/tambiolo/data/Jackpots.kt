package com.lextezy.tambiolo.data

/** Amounts (in millions of pesos) a user can pick for a game's jackpot alert. */
fun jackpotChoices(max: Int): List<Int> = when (max) {
    58, 55 -> listOf(100, 200, 300, 500)
    49, 45 -> listOf(50, 100, 200, 300)
    else -> listOf(20, 30, 50, 100)
}

/** Outside this range the amount is a typing mistake in the source, never a real jackpot. */
private val REAL_JACKPOT = 1_000_000.0..1_500_000_000.0

/** A game's most recent draw that has a believable jackpot amount. */
fun latestJackpot(draws: List<Draw>, max: Int): Draw? =
    draws.filter { it.max == max && it.jackpot != null && it.jackpot in REAL_JACKPOT }.maxByOrNull { it.date }

fun reached(draw: Draw?, millions: Int): Boolean = (draw?.jackpot ?: 0.0) >= millions * 1_000_000.0

/** [announce]: draws to notify about now. [above]: games to remember as already announced. */
class JackpotCheck(val announce: List<Draw>, val above: Set<Int>)

/**
 * [limits] maps a game (its highest ball) to the user's amount in millions.
 * A game is announced once when its jackpot reaches the amount, and again only
 * after it has dropped below (someone won) and climbed back up.
 */
fun checkJackpots(
    draws: List<Draw>,
    limits: Map<Int, Int>,
    alreadyAbove: Set<Int>,
    today: java.time.LocalDate,
): JackpotCheck {
    val announce = ArrayList<Draw>()
    val above = HashSet<Int>()
    for ((max, millions) in limits) {
        val latest = latestJackpot(draws, max)
        if (latest == null) {
            if (max in alreadyAbove) above += max
            continue
        }
        if (!reached(latest, millions)) continue
        above += max
        if (max !in alreadyAbove && !latest.localDate.isBefore(today.minusDays(ALERT_WINDOW_DAYS))) announce += latest
    }
    return JackpotCheck(announce.sortedByDescending { it.jackpot }, above)
}
