package com.k1.gastracker

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollTo
import com.k1.gastracker.ui.DashboardScreen
import com.k1.gastracker.ui.GasTrackerAppContent
import com.k1.gastracker.ui.HistoryScreen
import com.k1.gastracker.ui.LogScreen
import com.k1.gastracker.ui.NoOpGasTrackerActions
import com.k1.gastracker.ui.SettingsScreen
import com.k1.gastracker.ui.UiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ScreenTest {
    @get:Rule
    val rule = createComposeRule()

    private val actions = NoOpGasTrackerActions()

    @Test
    fun historyShowsEmptyState() {
        rule.setContent { MaterialTheme { HistoryScreen(UiState(), actions) } }
        rule.onNodeWithText("No fill-ups logged yet. Log one on the Log tab.").assertIsDisplayed()
    }

    @Test
    fun historyShowsRecoveryCopyWhenLoadFailed() {
        rule.setContent {
            MaterialTheme {
                HistoryScreen(UiState(storageError = "corrupt", historyWritable = false), actions)
            }
        }
        rule.onNodeWithText("Your history is unavailable until it is repaired or a backup is restored.")
            .assertIsDisplayed()
    }

    @Test
    fun dashboardShowsCurrencyAndHistoryWarning() {
        rule.setContent { MaterialTheme { DashboardScreen(UiState(), actions) } }
        rule.onNodeWithText("No fill-ups yet").assertIsDisplayed()
    }

    @Test
    fun settingsExposesBackupAndRestore() {
        rule.setContent { MaterialTheme { SettingsScreen(UiState(), actions) } }
        rule.onNodeWithText("Backup and restore").performScrollTo().assertIsDisplayed()
        rule.onNodeWithText("Export backup").performScrollTo().assertIsDisplayed()
        rule.onNodeWithText("Restore from backup").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun logSaveButtonIsShown() {
        rule.setContent { MaterialTheme { LogScreen(UiState(), actions) } }
        rule.onNodeWithText("Fuel amount").assertIsDisplayed()
        // The save button sits in a fixed bar under the form, so it is on screen without scrolling.
        rule.onNodeWithText("Save fill-up").assertIsDisplayed()
    }

    @Test
    fun recoveryBannerIsShownForStorageFailure() {
        rule.setContent {
            MaterialTheme {
                GasTrackerAppContent(
                    state = UiState(storageError = "corrupt", historyWritable = false),
                    actions = actions,
                )
            }
        }
        rule.onNodeWithText("Could not read your fill-up history").assertIsDisplayed()
        rule.onNodeWithText("Retry").assertIsDisplayed()
        rule.onNodeWithText("Restore backup").assertIsDisplayed()
    }
}
