package com.stagirite.ledger.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.runtime.setValue
import kotlin.math.roundToInt
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Slider
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stagirite.ledger.data.Goal
import com.stagirite.ledger.data.GoalKind
import com.stagirite.ledger.data.SortOrder
import com.stagirite.ledger.data.ThemeMode
import com.stagirite.ledger.widget.LedgerWidget
import kotlinx.coroutines.launch
import java.time.LocalDate

/**
 * Settings → Appearance, on a page of its own: a live preview of the app at the top, then the
 * two choices every ToolCrate app has (docs/family-look.md): Light or Dark, and how see-through
 * the widgets are. Every choice applies at once, and the preview shows it.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppearanceScreen(
    mode: ThemeMode,
    tone: Tone,
    widgetTransparency: Int,
    coverAtStart: Boolean,
    goals: List<Goal>,
    onMode: (ThemeMode) -> Unit,
    onCoverAtStart: (Boolean) -> Unit,
    onWidgetTransparency: (Int) -> Unit,
    onBack: () -> Unit,
) {
    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = { Text("Appearance", style = LedgerType.title) },
                    navigationIcon = {
                        IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
                    },
                    colors = plainTopBarColors(),
                )
                TitleRule()
            }
        },
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Space.l),
        ) {
            val systemDark = isSystemInDarkTheme()
            val dark = when (mode) {
                ThemeMode.System -> systemDark
                ThemeMode.Light -> false
                ThemeMode.Dark -> true
            }
            Preview(goals, tone, dark, false)

            Spacer(Modifier.height(Space.xl))
            SectionHeading("Theme")
            // Until you choose, Stagira follows the phone: show whichever it is drawing.
            val shown = if (dark) ThemeMode.Dark else ThemeMode.Light
            val modes = listOf(ThemeMode.Light, ThemeMode.Dark)
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                modes.forEachIndexed { i, m ->
                    SegmentedButton(
                        selected = shown == m,
                        onClick = { onMode(m) },
                        shape = SegmentedButtonDefaults.itemShape(i, modes.size),
                        icon = {},
                        colors = ledgerSegmentColors(),
                    ) { Text(m.label) }
                }
            }
            Spacer(Modifier.height(Space.s))
            Text(
                if (shown == ThemeMode.Dark) "True black, with gold." else "White, with wine and gold.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(Modifier.height(Space.xl))
            SectionHeading("Cover")
            SwitchRow("Cover on opening", "Open on Stagira's cover for a moment. Tap it to go straight in.", coverAtStart, onCoverAtStart)

            Spacer(Modifier.height(Space.xl))
            SectionHeading("Widget transparency")
            WidgetTransparency(widgetTransparency, dark, onWidgetTransparency)
            Spacer(Modifier.height(Space.xxl))
        }
    }
}

/**
 * The app itself, small: the Goals list and a goal's page side by side, drawn with the
 * chosen colour and mode. Only a picture: touches pass it by.
 */
@Composable
private fun Preview(goals: List<Goal>, tone: Tone, dark: Boolean, black: Boolean) {
    val today = remember { LocalDate.now() }
    val shown = remember(goals) { goals.ifEmpty { demoGoals(today) }.take(4) }
    val privacy = remember { PrivacyUi(hasPin = false, unlocked = false, requestPin = {}, open = { null }) }
    Row(
        Modifier
            .fillMaxWidth()
            .padding(top = Space.s)
            .clearAndSetSemantics { contentDescription = "Preview of the app in ${tone.label}" },
        horizontalArrangement = Arrangement.spacedBy(Space.m, Alignment.CenterHorizontally),
    ) {
        MockPhone(tone, dark, black) {
            GoalListScreen(
                shown, today, remember { SnackbarHostState() }, privacy, emptyList(), SortOrder.Added,
                onSort = {}, onOpen = {}, onAdd = {}, onQuickSlip = { _, _ -> }, onQuickUrge = {},
                onArchive = { _, _ -> }, onTitleLongPress = {}, onSettings = {}, onWeekly = {},
                bottomBar = { HomeNav(false) {} },
            )
        }
        MockPhone(tone, dark, black) {
            GoalDetailScreen(
                shown.first(), shown.first().title, today, privacy,
                onBack = {}, onEdit = {}, onSlip = {}, onRemoveSlip = {}, onMoveStart = {}, onArchive = {}, onDelete = {},
            )
        }
    }
}

@Composable
private fun MockPhone(tone: Tone, dark: Boolean, black: Boolean, screen: @Composable () -> Unit) {
    val shape = RoundedCornerShape(22.dp)
    Box(
        Modifier
            .size(150.dp, 316.dp)
            .clip(shape)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, shape),
    ) {
        Box(Modifier.requiredSize(360.dp, 760.dp).graphicsLayer { scaleX = 150f / 360f; scaleY = 150f / 360f }) {
            LedgerTheme(dark, tone, black) { screen() }
        }
        // Swallows every touch, so the preview can't be scrolled or tapped.
        Box(
            Modifier.matchParentSize().pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) awaitPointerEvent(PointerEventPass.Initial).changes.forEach { it.consume() }
                }
            },
        )
    }
}

/**
 * How see-through the widgets' background is, 0 to 100 percent in steps of 10, with a small
 * preview over a stand-in for the wallpaper. Placed widgets redraw when you let go.
 */
@Composable
private fun WidgetTransparency(percent: Int, dark: Boolean, onChange: (Int) -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val colors = MaterialTheme.colorScheme
    var value by remember(percent) { mutableFloatStateOf(percent.toFloat()) }
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Slider(
            value = value,
            onValueChange = { value = it },
            onValueChangeFinished = {
                onChange(value.roundToInt())
                scope.launch { runCatching { LedgerWidget.refresh(context) } }
            },
            valueRange = 0f..100f,
            steps = 9,
            colors = SliderDefaults.colors(
                thumbColor = colors.primary,
                activeTrackColor = colors.primary,
                inactiveTrackColor = colors.outlineVariant,
            ),
            modifier = Modifier.weight(1f).semantics { contentDescription = "Widget transparency" },
        )
        Spacer(Modifier.width(Space.m))
        Text("${value.roundToInt()} %", style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant)
    }
    Spacer(Modifier.height(Space.s))
    // A plain stand-in for the wallpaper, so the see-through background shows.
    val wallpaper = if (dark) Color(0xFF3A3F46) else Color(0xFFB4B9C0)
    Box(
        Modifier.fillMaxWidth().height(96.dp).clip(RoundedCornerShape(24.dp))
            .background(wallpaper).padding(14.dp),
    ) {
        Row(
            Modifier.fillMaxSize().clip(RoundedCornerShape(18.dp))
                .background(colors.background.copy(alpha = 1f - value / 100f)).padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text("Drink less", style = MaterialTheme.typography.titleSmall, color = colors.onBackground)
                Spacer(Modifier.height(6.dp))
                Box(Modifier.fillMaxWidth(0.8f).height(2.dp).background(colors.outlineVariant)) {
                    Box(Modifier.fillMaxWidth(0.85f).height(2.dp).background(colors.primary))
                }
            }
            Text("64", style = LedgerType.title.copy(fontSize = 34.sp), color = colors.onBackground)
        }
    }
}

/** A few made-up goals for the preview, before any of your own exist. */
private fun demoGoals(today: LocalDate): List<Goal> {
    fun ago(n: Long) = today.minusDays(n)
    return listOf(
        Goal("demo-1", "Drink less", ago(120), slips = listOf(ago(64)), icon = "🍷", kind = GoalKind.Vice),
        Goal("demo-2", "No phone in bed", ago(21), icon = "📵", kind = GoalKind.Vice),
        Goal("demo-3", "Read before bed", ago(60), slips = listOf(ago(12)), icon = "📖", kind = GoalKind.Virtue),
    )
}
