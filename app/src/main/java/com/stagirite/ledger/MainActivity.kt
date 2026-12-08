package com.stagirite.ledger

import androidx.activity.result.contract.ActivityResultContracts
import kotlinx.coroutines.launch
import androidx.lifecycle.lifecycleScope
import com.stagirite.ledger.backup.AutoBackup
import kotlin.concurrent.thread
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.stagirite.ledger.reminders.Reminder
import androidx.fragment.app.FragmentActivity
import com.stagirite.ledger.data.ThemeMode
import com.stagirite.ledger.ui.LedgerApp
import com.stagirite.ledger.ui.LedgerTheme
import com.stagirite.ledger.ui.Tone
import com.stagirite.ledger.ui.LocalUiPrefs
import com.stagirite.ledger.ui.LockScreen
import com.stagirite.ledger.ui.UiPrefs
import com.stagirite.ledger.ui.CoverGate
import com.stagirite.ledger.ui.StagiraCover
import com.stagirite.ledger.ui.isLauncherStart
import androidx.compose.material3.MaterialTheme
import com.stagirite.ledger.widget.EXTRA_OPEN_GOAL
import com.stagirite.ledger.feedback.CrashLog
import com.stagirite.ledger.ui.CrashScreen
import androidx.compose.runtime.withFrameNanos

// A FragmentActivity because the fingerprint prompt needs one.
class MainActivity : FragmentActivity() {
    private val app get() = application as LedgerApplication

    /** Opened on the crash page: nothing else of the app is touched. */
    private var safe = false

    /** Play's update screen; a "not now" there is fine, and asked again tomorrow at most. */
    private val updateFlow = registerForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) {}

    /** Set when opened from the weekly-review notification. */
    private var openWeekly by mutableStateOf(false)

    /** Set when a goal is tapped on the home-screen widget. */
    private var openGoal by mutableStateOf<String?>(null)

    /** Set from a launcher shortcut or the reminder: open Quick log or a new goal. */
    private var quick by mutableStateOf<String?>(null)

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (intent.getBooleanExtra(Reminder.EXTRA_OPEN_WEEKLY, false)) openWeekly = true
        intent.getStringExtra(EXTRA_OPEN_GOAL)?.let { openGoal = it }
        intent.getStringExtra(Reminder.EXTRA_QUICK)?.let { quick = it }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null && intent.getBooleanExtra(Reminder.EXTRA_OPEN_WEEKLY, false)) openWeekly = true
        if (savedInstanceState == null) openGoal = intent.getStringExtra(EXTRA_OPEN_GOAL)
        if (savedInstanceState == null) quick = intent.getStringExtra(Reminder.EXTRA_QUICK)
        // If the last launch crashed before drawing anything, show what went wrong instead of crashing again.
        val startup = app.startupError ?: CrashLog.startupCrash(this)
        if (startup != null) {
            safe = true
            setContent {
                CrashScreen(
                    startup,
                    canRetry = app.startupError == null,
                    onRetry = {
                        CrashLog.clear(this)
                        CrashLog.opened(this)
                        recreate()
                    },
                )
            }
            return
        }
        CrashLog.opening(this)
        val launched = isLauncherStart(intent, savedInstanceState)
        setContent {
            // Two frames drawn means the app opened: a later crash is an ordinary one.
            LaunchedEffect(Unit) {
                withFrameNanos {}
                withFrameNanos {}
                CrashLog.opened(this@MainActivity)
            }
            val settings = app.settings
            val lock = app.lock
            val tone = Tone.of(settings.palette)
            val black = false
            val dark = when (settings.theme) {
                ThemeMode.System -> isSystemInDarkTheme()
                ThemeMode.Light -> false
                ThemeMode.Dark -> true
            }
            DisposableEffect(dark) {
                val style = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT) { dark }
                enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
                onDispose {}
            }
            LaunchedEffect(settings.secureWindow) {
                if (settings.secureWindow) {
                    window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
                } else {
                    window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
                }
            }
            val prefs = UiPrefs(
                quotes = settings.quotes,
                celebrations = settings.celebrations,
                haptics = settings.haptics,
                homeSummary = settings.homeSummary,
                homeExtras = settings.homeExtras,
            )
            CompositionLocalProvider(LocalUiPrefs provides prefs) {
                LedgerTheme(dark, tone, black) {
                  CoverGate(StagiraCover, launched, settings.coverAtStart, MaterialTheme.colorScheme.background) {
                    if (lock.locked) {
                        LockScreen(onUnlock = { unlock() })
                    } else {
                        LedgerApp(
                            app.store, settings, app.sync, lock, app.privateTitles,
                            openWeekly = openWeekly,
                            onWeeklyOpened = { openWeekly = false },
                            openGoal = openGoal,
                            onGoalOpened = { openGoal = null },
                            quick = quick,
                            onQuickHandled = { quick = null },
                        )
                    }
                  }
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        if (safe) return
        app.lock.onForeground()
        if (app.lock.locked) unlock()
        app.sync.requestSync()
        // Test copies from GitHub: is there a newer beta? (At most twice a day; never in Play builds.)
        lifecycleScope.launch { app.beta.check() }
        // Copies from Google Play: offer a newer version as a background download.
        app.play.checkForUpdate(updateFlow) { app.lock.expectReturn() }
    }

    override fun onStop() {
        super.onStop()
        if (safe) return
        // Rotating the screen also stops the activity; that isn't leaving the app.
        if (!isChangingConfigurations) {
            app.lock.onBackground()
            // Private titles are hidden again whenever the app is left.
            app.privateTitles.lock()
            // Refresh the automatic backup, off the main thread (the file may live with a cloud provider).
            thread(name = "backup") { AutoBackup.runIfNeeded(applicationContext, app.store, app.settings) }
        }
        app.sync.requestSync()
    }

    private fun unlock() {
        app.lock.prompt(this, "Unlock the ledger") { app.lock.unlock() }
    }
}
