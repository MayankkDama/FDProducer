package com.fd.producer.common.ui

import com.fd.producer.common.ui.components.AppLoader
import com.fd.producer.common.ui.components.CommonUiScreenIds
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Rule
import org.junit.Test

class AppLoaderTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private fun getString(resourceId: Int): String {
        return InstrumentationRegistry.getInstrumentation().targetContext.getString(resourceId)
    }

    // ==================== SECTION 1: DISPLAY TESTS ====================

    @Test
    fun appLoader_displaysDialog() {
        composeTestRule.setThemedContent {
            AppLoader()
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.LOADER_DIALOG_ID)
            .assertIsDisplayed()
    }

    @Test
    fun appLoader_displaysDefaultText() {
        composeTestRule.setThemedContent {
            AppLoader()
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.LOADER_TEXT_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithTag(CommonUiScreenIds.LOADER_PROGRESS_INDICATOR_ID)
            .assertIsDisplayed()
    }

    @Test
    fun appLoader_displaysCustomText() {
        val customTextResId = com.fd.producer.common.ui.R.string.please_wait
        composeTestRule.setThemedContent {
            AppLoader(content = customTextResId)
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.LOADER_TEXT_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(getString(customTextResId))
            .assertIsDisplayed()
    }

    // ==================== SECTION 2: LAYOUT TESTS ====================

    @Test
    fun appLoader_displaysAllElements() {
        composeTestRule.setThemedContent {
            AppLoader()
        }

        composeTestRule.onNodeWithTag(CommonUiScreenIds.LOADER_DIALOG_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithTag(CommonUiScreenIds.LOADER_TEXT_ID)
            .assertIsDisplayed()
        composeTestRule.onNodeWithTag(CommonUiScreenIds.LOADER_PROGRESS_INDICATOR_ID)
            .assertIsDisplayed()
    }
}
