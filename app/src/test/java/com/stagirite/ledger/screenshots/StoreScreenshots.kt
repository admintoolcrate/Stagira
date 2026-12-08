package com.stagirite.ledger.screenshots

import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import com.stagirite.ledger.ui.Tone
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import com.stagirite.ledger.ui.AccentRule
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.activity.ComponentActivity
import android.graphics.Canvas
import android.os.Looper
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.robolectric.Shadows.shadowOf
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stagirite.ledger.data.Goal
import com.stagirite.ledger.data.GoalKind
import com.stagirite.ledger.data.SortOrder
import com.stagirite.ledger.ui.GoalDetailScreen
import com.stagirite.ledger.ui.GoalListScreen
import com.stagirite.ledger.ui.HomeNav
import com.stagirite.ledger.ui.LedgerTheme
import com.stagirite.ledger.ui.LedgerType
import com.stagirite.ledger.ui.OverviewDashboard
import com.stagirite.ledger.ui.PrivacyUi
import com.stagirite.ledger.ui.WeeklyReviewScreen
import com.stagirite.ledger.ui.YearReviewPage
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File
import java.time.DayOfWeek
import java.time.LocalDate

/**
 * Google Play screenshots, drawn from the app's real screens with made-up goals:
 * each one a phone-sized screen, scaled into a frame under a caption, at 1080×1920.
 *
 *     ./gradlew testDebugUnitTest --tests '*StoreScreenshots*' -Pscreenshots=true
 *
 * The images land in app/build/store-screenshots. Skipped in ordinary test runs.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w360dp-h640dp-xxhdpi")
class StoreScreenshots {
    @get:Rule
    val compose = createAndroidComposeRule<ComponentActivity>()

    @Before
    fun onlyWhenAsked() = assumeTrue(System.getProperty("screenshots") == "true")

    private val today = Samples.today
    private val drink = Samples.drink
    private val goals = Samples.goals
    private val privacy = Samples.privacy

    @Test
    fun s1_goals() = shoot("1-goals", "Count the days you keep.") {
        GoalListScreen(
            goals, today, SnackbarHostState(), privacy, emptyList(), SortOrder.Added,
            onSort = {}, onOpen = {}, onAdd = {}, onQuickSlip = { _, _ -> }, onQuickUrge = {},
            onArchive = { _, _ -> }, onTitleLongPress = {}, onSettings = {}, onWeekly = {},
            bottomBar = { HomeNav(false) {} },
        )
    }

    @Test
    fun s2_goal() = shoot("2-goal", "Every day you hold to it adds to the count.") {
        GoalDetailScreen(
            drink, drink.title, today, privacy,
            onBack = {}, onEdit = {}, onSlip = {}, onRemoveSlip = {}, onMoveStart = {}, onArchive = {}, onDelete = {},
        )
    }

    @Test
    fun s3_overview() = shoot("3-overview", "How it\u2019s all going, at a glance.") {
        OverviewDashboard(
            goals, today, onOpen = {}, onWeekly = {}, onSettings = {},
            bottomBar = { HomeNav(true) {} },
            showBackupPrompt = false, onSetUpBackup = {}, onDismissBackup = {},
        )
    }

    @Test
    fun s4_week() = shoot("4-week", "A weekly review, without the guilt.") {
        WeeklyReviewScreen(goals, today, onOpen = {}, onBack = {})
    }

    @Test
    fun s5_year() = shoot("5-year", "Your year, in one card.") {
        YearReviewPage(goals, today, onDismiss = {})
    }

    @Test
    fun s6_dark() = shoot("6-dark", "No ads, no account, nothing to sell.", dark = true) {
        GoalListScreen(
            goals, today, SnackbarHostState(), privacy, emptyList(), SortOrder.LongestRun,
            onSort = {}, onOpen = {}, onAdd = {}, onQuickSlip = { _, _ -> }, onQuickUrge = {},
            onArchive = { _, _ -> }, onTitleLongPress = {}, onSettings = {}, onWeekly = {},
            bottomBar = { HomeNav(false) {} },
        )
    }

    @Test
    fun s7_day_and_night() = shoot("7-day-and-night", "Wine by day, gold at night.", framed = false) { DayAndNight() }

    private fun shoot(name: String, caption: String, dark: Boolean = false, framed: Boolean = true, screen: @Composable () -> Unit) {
        // Some screens keep a clock or an animation running, so they're never "idle": drive the
        // clock by hand and let entrance animations finish before taking the picture.
        compose.mainClock.autoAdvance = false
        compose.setContent {
            LedgerTheme(dark) { Frame(caption, framed, screen) }
        }
        compose.mainClock.advanceTimeBy(3_000)
        shadowOf(Looper.getMainLooper()).idle()
        // Drawn straight from the window: Compose's own capture waits for a screen frame,
        // which never comes under Robolectric.
        val view = compose.activity.window.decorView
        val bitmap = Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
        view.draw(Canvas(bitmap))
        val dir = File("build/store-screenshots").apply { mkdirs() }
        File(dir, "$name.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }
}

/**
 * The family look: the app's own page (white, or true black), the caption in EB Garamond in
 * ink, one colour, with the accent line under it, then the screen in a thin frame.
 */
@Composable
private fun Frame(caption: String, framed: Boolean, screen: @Composable () -> Unit) {
    val c = MaterialTheme.colorScheme
    Column(
        Modifier.fillMaxSize().background(c.background).padding(top = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
    ) {
        Text(
            caption,
            style = LedgerType.name.copy(fontSize = 28.sp, lineHeight = 33.sp),
            color = c.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 28.dp),
        )
        Spacer(Modifier.height(14.dp))
        AccentRule(Modifier.width(48.dp), strong = true)
        Spacer(Modifier.height(22.dp))
        if (!framed) {
            screen()
            return@Column
        }
        // The screen itself at a real phone size (360 × 760 dp), shown at 70%.
        // A two-line caption leaves less room: keep the phone's top under the caption and let
        // its foot run off the page, rather than squeezing it and cutting off its top.
        Box(
            Modifier
                .wrapContentHeight(Alignment.Top, unbounded = true)
                .size(252.dp, 532.dp)
                .clip(RoundedCornerShape(30.dp))
                .border(1.dp, c.outline, RoundedCornerShape(30.dp)),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                Modifier
                    .requiredSize(360.dp, 760.dp)
                    .graphicsLayer { scaleX = 0.7f; scaleY = 0.7f },
            ) { screen() }
        }
    }
}

/** The same goal's page by day and at night, side by side: the only two looks the app has. */
@Composable
private fun DayAndNight() {
    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
        listOf(false, true).forEach { dark ->
            Box(
                Modifier
                    .size(160.dp, 338.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(22.dp)),
            ) {
                Box(Modifier.requiredSize(360.dp, 760.dp).graphicsLayer { scaleX = 160f / 360f; scaleY = 160f / 360f }) {
                    LedgerTheme(dark, Tone.Stagira, dark) {
                        GoalDetailScreen(
                            Samples.drink, Samples.drink.title, Samples.today, Samples.privacy,
                            onBack = {}, onEdit = {}, onSlip = {}, onRemoveSlip = {}, onMoveStart = {}, onArchive = {}, onDelete = {},
                        )
                    }
                }
            }
        }
    }
}
