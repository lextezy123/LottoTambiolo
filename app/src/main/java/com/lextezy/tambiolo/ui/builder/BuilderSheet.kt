package com.lextezy.tambiolo.ui.builder

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lextezy.tambiolo.data.BuildStyle
import com.lextezy.tambiolo.data.Combo
import com.lextezy.tambiolo.data.Draw
import com.lextezy.tambiolo.data.MAX_FIXED
import com.lextezy.tambiolo.data.buildCombos
import com.lextezy.tambiolo.data.gameFor
import com.lextezy.tambiolo.data.timesTogether
import com.lextezy.tambiolo.ui.components.BallRow
import com.lextezy.tambiolo.ui.components.DrumIcon
import com.lextezy.tambiolo.ui.components.FinePrint
import com.lextezy.tambiolo.ui.components.GameChips
import com.lextezy.tambiolo.ui.components.NumberGrid
import com.lextezy.tambiolo.ui.i18n.S
import com.lextezy.tambiolo.ui.theme.Tambiolo
import java.security.SecureRandom

/** What the builder opens with: a game and any numbers the user already picked. */
class BuilderStart(val max: Int, val numbers: List<Int>)

/** Hot and cold numbers are part of Plus on the Stats tab, so they are here too. */
private val PLUS_STYLES = setOf(BuildStyle.HOT, BuildStyle.COLD)

/** "Build around my numbers": pick 1 to 5 numbers, get combos that contain them. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuilderSheet(
    start: BuilderStart,
    draws: List<Draw>,
    hasPlus: Boolean,
    onGetPlus: () -> Unit,
    onSave: (Combo) -> Unit,
    onSimulate: (Combo) -> Unit,
    onDismiss: () -> Unit,
) {
    val scroll = rememberScrollState()
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = Tambiolo.colors.bg,
    ) {
        Column(
            Modifier.fillMaxWidth().verticalScroll(scroll).padding(horizontal = 20.dp).navigationBarsPadding().padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            BuilderContent(start, draws, hasPlus, onGetPlus, onSave, onSimulate, showResults = {
                // Two frames: the results are laid out first, then the end of the sheet exists to scroll to.
                withFrameNanos { }
                withFrameNanos { }
                scroll.animateScrollTo(scroll.maxValue)
            })
        }
    }
}

@Composable
fun ColumnScope.BuilderContent(
    start: BuilderStart,
    draws: List<Draw>,
    hasPlus: Boolean,
    onGetPlus: () -> Unit,
    onSave: (Combo) -> Unit,
    onSimulate: (Combo) -> Unit,
    initial: List<List<Int>> = emptyList(),
    showResults: suspend () -> Unit = {},
) {
    val c = Tambiolo.colors
    val s = S.str
    val context = LocalContext.current
    val random = remember { SecureRandom() }
    var max by remember { mutableIntStateOf(start.max) }
    var mine by remember { mutableStateOf(start.numbers.take(MAX_FIXED).sorted()) }
    var pickedStyle by remember { mutableStateOf(BuildStyle.TOGETHER) }
    // If Plus ends while the sheet is open, a Plus style must not stay on.
    val style = if (pickedStyle in PLUS_STYLES && !hasPlus) BuildStyle.TOGETHER else pickedStyle
    var combos by remember { mutableStateOf(initial) }
    var saved by remember { mutableStateOf(setOf<List<Int>>()) }

    LaunchedEffect(combos) { if (combos.isNotEmpty()) showResults() }

    Text(s.builderTitle, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = c.ink)
    Text(s.builderIntro, fontSize = 14.sp, color = c.muted, lineHeight = 20.sp)

    GameChips(selectedMax = max) { m ->
        max = m
        mine = mine.filter { it <= m }
        combos = emptyList()
    }

    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(s.yourNumbers, fontWeight = FontWeight.Bold, color = c.ink, modifier = Modifier.weight(1f))
        Text("${mine.size} / $MAX_FIXED", fontSize = 13.sp, color = c.muted)
    }
    NumberGrid(max = max, picks = mine.toSet()) { n ->
        mine = when {
            n in mine -> mine - n
            mine.size < MAX_FIXED -> (mine + n).sorted()
            else -> mine
        }
        combos = emptyList()
    }

    Text(s.builderFillWith, fontWeight = FontWeight.Bold, color = c.ink)
    BuildStyle.entries.chunked(2).forEach { pair ->
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            pair.forEach { b ->
                val on = b == style
                val locked = b in PLUS_STYLES && !hasPlus
                Row(
                    Modifier.weight(1f).height(44.dp)
                        .background(if (on) c.selectedBg else c.card, RoundedCornerShape(22.dp))
                        .border(1.5.dp, if (on) c.selectedBg else c.line, RoundedCornerShape(22.dp))
                        .clickable { if (locked) onGetPlus() else { pickedStyle = b; combos = emptyList() } },
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (locked) {
                        Icon(Icons.Filled.Lock, contentDescription = s.plusName, tint = c.muted, modifier = Modifier.size(13.dp))
                        Spacer(Modifier.width(4.dp))
                    }
                    Text(
                        s.buildStyle(b), fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1,
                        color = if (on) c.selectedInk else if (locked) c.muted else c.ink,
                    )
                }
            }
        }
    }
    Text(s.buildStyleNote(style), fontSize = 13.sp, color = c.muted, lineHeight = 18.sp)

    Button(
        onClick = { combos = buildCombos(draws, max, mine.toSet(), style, random) },
        enabled = mine.isNotEmpty(),
        modifier = Modifier.fillMaxWidth().height(52.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = c.selectedBg, contentColor = c.selectedInk),
    ) {
        Text(
            if (mine.isEmpty()) s.builderPickFirst else if (combos.isEmpty()) s.builderGo else s.builderAgain,
            fontWeight = FontWeight.Bold,
        )
    }

    if (combos.isNotEmpty()) {
        val together = remember(draws, max, mine) { timesTogether(draws, max, mine.toSet()) }
        if (together.draws > 0) {
            Text(
                s.builderHistory(mine.joinToString(", "), mine.size, together.times, together.draws, gameFor(max).code),
                fontSize = 13.sp, color = c.muted, lineHeight = 18.sp,
            )
        }
        combos.forEach { numbers ->
            val combo = Combo(0L, s.builtName(mine.joinToString(", ")).take(30), max, numbers)
            Column(
                Modifier.fillMaxWidth().background(c.card, RoundedCornerShape(18.dp)).padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                BallRow(numbers, maxBall = 44.dp, highlight = mine.toSet())
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { onSimulate(combo) },
                        modifier = Modifier.weight(1f).height(44.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = c.navPill, contentColor = c.navPillInk),
                    ) {
                        DrumIcon(c.navPillInk)
                        Spacer(Modifier.width(6.dp))
                        Text(s.simulate, fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = {
                            onSave(combo.copy(id = System.currentTimeMillis()))
                            saved = saved + listOf(numbers)
                            Toast.makeText(context, s.comboSaved, Toast.LENGTH_SHORT).show()
                        },
                        enabled = numbers !in saved,
                        modifier = Modifier.weight(1f).height(44.dp),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Text(if (numbers in saved) s.savedDone else s.save, fontWeight = FontWeight.SemiBold, color = if (numbers in saved) c.muted else c.ink)
                    }
                }
            }
        }
    }
    FinePrint(s.savedNote)
}
