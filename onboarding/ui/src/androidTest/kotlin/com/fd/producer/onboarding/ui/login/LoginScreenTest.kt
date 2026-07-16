package com.fd.producer.onboarding.ui.login

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import com.fd.producer.common.ui.theme.FieldDirectTheme
import com.fd.producer.onboarding.ui.login.compose.OtpTestIds
import com.fd.producer.onboarding.ui.login.compose.PhoneInputTestIds
import com.fd.producer.onboarding.ui.login.viewmodel.LoginUiState
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun phoneInputScreen_displaysFormControls() {
        composeTestRule.setContent {
            FieldDirectTheme {
                com.fd.producer.onboarding.ui.login.compose.PhoneInputContent(
                    uiState = LoginUiState(),
                    onPhoneChanged = {},
                    onNextClicked = {},
                )
            }
        }

        composeTestRule
            .onNodeWithTag(PhoneInputTestIds.SCREEN_SCAFFOLD)
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithTag(PhoneInputTestIds.PHONE_FIELD)
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithTag(PhoneInputTestIds.NEXT_BUTTON)
            .assertIsDisplayed()
    }

    @Test
    fun otpScreen_displaysVerificationControls() {
        composeTestRule.setContent {
            FieldDirectTheme {
                com.fd.producer.onboarding.ui.login.compose.OtpContent(
                    uiState = LoginUiState(
                        phoneNumber = "9999999999",
                        resendCountdownSeconds = 60,
                    ),
                    onOtpChanged = {},
                    onVerifyClicked = {},
                    onResendClicked = {},
                    onBackClicked = {},
                )
            }
        }

        composeTestRule
            .onNodeWithTag(OtpTestIds.SCREEN_SCAFFOLD)
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithTag("${OtpTestIds.DIGIT_PREFIX}0")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithTag(OtpTestIds.VERIFY_BUTTON)
            .assertIsDisplayed()
    }
}
