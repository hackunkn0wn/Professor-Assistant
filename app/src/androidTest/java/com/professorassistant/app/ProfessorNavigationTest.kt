package com.professorassistant.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import org.junit.Rule
import org.junit.Test

class ProfessorNavigationTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun dashboardQuickAccessOpensAutomation() {
        openDashboard()

        composeRule.onNodeWithText("Automation").performClick()
        composeRule.onNodeWithText("Your routines, in time.").assertIsDisplayed()
        composeRule.onNodeWithText("No automations yet").assertIsDisplayed()
    }

    @Test
    fun featureExplorerFiltersFeaturesAndExplainsComingSoon() {
        openDashboard()

        composeRule.onNodeWithText("Explore").performClick()
        composeRule.onNodeWithText("70 features · Tap any row for details").assertIsDisplayed()
        composeRule.onNodeWithText("Core Assistant").performScrollTo().performClick()
        composeRule.onNodeWithText("10 features · Tap any row for details").assertIsDisplayed()
        composeRule.onNodeWithText("Voice Assistant").performClick()
        composeRule.onNodeWithText("This feature is not active in this build. No action will be run.").assertIsDisplayed()
    }

    @Test
    fun settingsCanSelectDarkTheme() {
        openDashboard()

        composeRule.onNodeWithContentDescription("Open settings").performClick()
        composeRule.onNodeWithText("Make it yours.").assertIsDisplayed()
        composeRule.onNodeWithContentDescription("Dark theme preference").performClick()
        composeRule.onNodeWithContentDescription("Dark theme preference").assertIsSelected()
    }

    private fun openDashboard() {
        composeRule.waitUntil(timeoutMillis = 10_000) {
            composeRule.onAllNodesWithText("Your dashboard").fetchSemanticsNodes().isNotEmpty() ||
                composeRule.onAllNodesWithText("Continue to Professor").fetchSemanticsNodes().isNotEmpty()
        }
        if (composeRule.onAllNodesWithText("Continue to Professor").fetchSemanticsNodes().isNotEmpty()) {
            composeRule.onNodeWithText("Continue to Professor").performClick()
        }
        composeRule.waitUntil(timeoutMillis = 10_000) {
            composeRule.onAllNodesWithText("Your dashboard").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithContentDescription("Open settings").assertIsDisplayed()
    }
}
