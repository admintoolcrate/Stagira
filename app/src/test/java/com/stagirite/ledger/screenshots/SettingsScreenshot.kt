package com.stagirite.ledger.screenshots

import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Looper
import androidx.fragment.app.FragmentActivity
import android.content.ComponentName
import androidx.activity.compose.setContent
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import com.stagirite.ledger.LedgerApplication
import com.stagirite.ledger.ui.LedgerTheme
import com.stagirite.ledger.ui.PrivateTitlesUi
import com.stagirite.ledger.ui.SettingsScreen
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File

/**
 * The whole Settings page, drawn very tall so every section shows, for checking it against the
 * family's order (docs/family-look.md, "Settings"). Into app/build/review-screenshots.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w360dp-h4600dp-xhdpi")
class SettingsScreenshot {
    @Before
    fun onlyWhenAsked() = assumeTrue(System.getProperty("screenshots") == "true")

    @Test fun r5_settings() {
        val app = ApplicationProvider.getApplicationContext<LedgerApplication>()
        val titles = PrivateTitlesUi(hasPin = false, unlocked = false, onSetUp = {}, onChange = {}, onForget = {})
        // The page asks for a FragmentActivity (the lock prompt); the test app doesn't declare one.
        shadowOf(app.packageManager).addActivityIfNotPresent(ComponentName(app, FragmentActivity::class.java))
        lateinit var bitmap: Bitmap
        ActivityScenario.launch(FragmentActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                activity.setContent {
                    LedgerTheme(false) {
                        SettingsScreen(app.store, app.settings, app.sync, app.lock, titles, onShowGuide = {}, onBack = {})
                    }
                }
            }
            shadowOf(Looper.getMainLooper()).idleFor(java.time.Duration.ofSeconds(3))
            scenario.onActivity { activity ->
                val view = activity.window.decorView
                bitmap = Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
                view.draw(Canvas(bitmap))
            }
        }
        val dir = File("build/review-screenshots").apply { mkdirs() }
        File(dir, "r5-settings.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }
}
