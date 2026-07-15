package com.fd.producer.common.ui

import com.fd.producer.common.ui.components.AppAlertPrimary
import com.fd.producer.common.ui.components.AppAlertSecondary
import com.fd.producer.common.ui.components.CommonUiScreenIds
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test
import kotlin.test.assertTrue

class AppAlertTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // ==================== SECTION 1: PRIMARY ALERT DISPLAY TESTS ====================

    @Test
    fun appAlertPrimary_displaysTitle() {
        composeTestRule.setThemedContent {
            AppAlertPrimary(
                title = "Test Title",
                confirmButtonText = "OK",
                confirmButtonClick = {},
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_DIALOG_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_TITLE_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Test Title")
            .assertIsDisplayed()
    }

    @Test
    fun appAlertPrimary_displaysTitleAndMessage() {
        composeTestRule.setThemedContent {
            AppAlertPrimary(
                title = "Test Title",
                message = "Test Message",
                confirmButtonText = "OK",
                confirmButtonClick = {},
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_TITLE_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_MESSAGE_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Test Title")
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Test Message")
            .assertIsDisplayed()
    }

    @Test
    fun appAlertPrimary_displaysOnlyTitleWhenMessageIsNull() {
        composeTestRule.setThemedContent {
            AppAlertPrimary(
                title = "Test Title",
                message = null,
                confirmButtonText = "OK",
                confirmButtonClick = {},
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_TITLE_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_MESSAGE_ID)
            .assertDoesNotExist()
    }

    // ==================== SECTION 2: PRIMARY ALERT BUTTON TESTS ====================

    @Test
    fun appAlertPrimary_displaysConfirmButton() {
        composeTestRule.setThemedContent {
            AppAlertPrimary(
                title = "Test Title",
                confirmButtonText = "Confirm",
                confirmButtonClick = {},
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_CONFIRM_BUTTON_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Confirm")
            .assertIsDisplayed()
    }

    @Test
    fun appAlertPrimary_confirmButtonIsClickable() {
        var confirmClicked = false
        composeTestRule.setThemedContent {
            AppAlertPrimary(
                title = "Test Title",
                confirmButtonText = "Confirm",
                confirmButtonClick = { confirmClicked = true },
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_CONFIRM_BUTTON_ID)
            .assertIsDisplayed()
            .performClick()

        assertTrue(confirmClicked)
    }

    @Test
    fun appAlertPrimary_displaysDismissButton() {
        composeTestRule.setThemedContent {
            AppAlertPrimary(
                title = "Test Title",
                confirmButtonText = "Confirm",
                confirmButtonClick = {},
                dismissButtonText = "Cancel",
                dismissButtonClick = {},
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_DISMISS_BUTTON_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Cancel")
            .assertIsDisplayed()
    }

    @Test
    fun appAlertPrimary_dismissButtonIsClickable() {
        var dismissClicked = false
        composeTestRule.setThemedContent {
            AppAlertPrimary(
                title = "Test Title",
                confirmButtonText = "Confirm",
                confirmButtonClick = {},
                dismissButtonText = "Cancel",
                dismissButtonClick = { dismissClicked = true },
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_DISMISS_BUTTON_ID)
            .assertIsDisplayed()
            .performClick()

        assertTrue(dismissClicked)
    }

    @Test
    fun appAlertPrimary_hidesDismissButtonWhenNotProvided() {
        composeTestRule.setThemedContent {
            AppAlertPrimary(
                title = "Test Title",
                confirmButtonText = "OK",
                confirmButtonClick = {},
                dismissButtonText = null,
                dismissButtonClick = null,
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_DISMISS_BUTTON_ID)
            .assertDoesNotExist()
    }

    // ==================== SECTION 3: SECONDARY ALERT TESTS ====================

    @Test
    fun appAlertSecondary_displaysTitle() {
        composeTestRule.setThemedContent {
            AppAlertSecondary(
                title = "Test Title",
                confirmButtonText = "OK",
                confirmButtonClick = {},
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_DIALOG_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_TITLE_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Test Title")
            .assertIsDisplayed()
    }

    @Test
    fun appAlertSecondary_displaysTitleAndMessage() {
        composeTestRule.setThemedContent {
            AppAlertSecondary(
                title = "Test Title",
                message = "Test Message",
                confirmButtonText = "OK",
                confirmButtonClick = {},
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_TITLE_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_MESSAGE_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Test Title")
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Test Message")
            .assertIsDisplayed()
    }

    // ==================== SECTION 4: EDGE CASES ====================

    @Test
    fun appAlertPrimary_handlesEmptyTitle() {
        composeTestRule.setThemedContent {
            AppAlertPrimary(
                title = "",
                confirmButtonText = "OK",
                confirmButtonClick = {},
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_DIALOG_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_TITLE_ID)
            .assertIsNotDisplayed()
    }

    @Test
    fun appAlertPrimary_handlesLongMessage() {
        val longMessage =
            "This is a very long message that should be displayed properly in the alert dialog"
        composeTestRule.setThemedContent {
            AppAlertPrimary(
                title = "Test Title",
                message = longMessage,
                confirmButtonText = "OK",
                confirmButtonClick = {},
            )
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.ALERT_MESSAGE_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(longMessage)
            .assertIsDisplayed()
    }
}
