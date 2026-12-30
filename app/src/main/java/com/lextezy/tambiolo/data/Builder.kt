package com.lextezy.tambiolo.data

import java.time.LocalDate
import java.util.Random

/** How the missing numbers are chosen. */
enum class BuildStyle { RANDOM, TOGETHER, HOT, COLD }

/** The user can fix 1 to 5 numbers; the app fills in the rest. */
const val MAX_FIXED = 5

/** How many draws of a game had all of [mine] in them, out of how many. */
class TogetherCount(val times: Int, val draws: Int)

fun timesTogether(draws: List<Draw>, max: Int, mine: Set<Int>): TogetherCount {
    val game = draws.filter { it.max == max }
    return TogetherCount(game.count { it.numbers.containsAll(mine) }, game.size)
}

/** Numbers that came out most often in the same draws as any of [mine], best first. */
fun partners(draws: List<Draw>, max: Int, mine: Set<Int>): List<Int> {
    val score = IntArray(max + 1)
    draws.forEach { d ->
        if (d.max != max) return@forEach
        val shared = d.numbers.count { it in mine }
        if (shared > 0) d.numbers.forEach { if (it in 1..max && it !in mine) score[it] += shared }
    }
    return (1..max).filter { it !in mine && score[it] > 0 }.sortedWith(compareBy({ -score[it] }, { it }))
}

/**
 * Up to [count] different combos of 6 that all contain [mine].
 * Except for RANDOM, the first combo uses the strongest numbers for the style and the
 * others mix from a short list of strong ones. No style changes the odds of winning.
 */
fun buildCombos(
    draws: List<Draw>,
    max: Int,
    mine: Set<Int>,
    style: BuildStyle,
    random: Random,
    count: Int = 3,
    today: LocalDate = manilaNow().toLocalDate(),
): List<List<Int>> {
    val fixed = mine.filter { it in 1..max }.toSet()
    if (fixed.isEmpty() || fixed.size > MAX_FIXED) return emptyList()
    val need = 6 - fixed.size
    val everything = (1..max).filter { it !in fixed }
    val ranked = when (style) {
        BuildStyle.RANDOM -> emptyList()
        BuildStyle.TOGETHER -> partners(draws, max, fixed)
        BuildStyle.HOT -> hotToCold(draws, max, today).filter { it !in fixed }
        BuildStyle.COLD -> hotToCold(draws, max, today).reversed().filter { it !in fixed }
    }
    // Not enough history (e.g. results not loaded yet): fall back to random.
    val strong = if (ranked.size >= need) ranked.take(maxOf(10, need * 2)) else emptyList()
    val pool = strong.ifEmpty { everything }

    val combos = LinkedHashSet<List<Int>>()
    if (strong.isNotEmpty()) combos += (fixed + strong.take(need)).sorted()
    var tries = 0
    while (combos.size < count && tries++ < 200) {
        val left = pool.toMutableList()
        combos += (fixed + List(need) { left.removeAt(random.nextInt(left.size)) }).sorted()
    }
    return combos.toList()
}

private fun hotToCold(draws: List<Draw>, max: Int, today: LocalDate): List<Int> {
    val stats = numberStats(draws, max, StatsPeriod.YEAR, today)
    return if (stats.drawCount == 0) emptyList() else stats.ranked
}
