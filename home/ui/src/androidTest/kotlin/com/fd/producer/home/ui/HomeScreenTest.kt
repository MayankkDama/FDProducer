package com.fd.producer.home.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import com.fd.producer.common.ui.theme.FieldDirectTheme
import com.fd.producer.home.ui.compose.HomeScreen
import com.fd.producer.home.ui.compose.HomeScreenIds
import org.junit.Rule
import org.junit.Test

class HomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun homeScreen_displaysContent() {
        composeTestRule.setContent {
            FieldDirectTheme {
                HomeScreen()
            }
        }

        composeTestRule
            .onNodeWithTag(HomeScreenIds.HOME_SCREEN_SCAFFOLD)
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithTag(HomeScreenIds.HOME_SCREEN_CONTENT)
            .assertIsDisplayed()
    }
}
