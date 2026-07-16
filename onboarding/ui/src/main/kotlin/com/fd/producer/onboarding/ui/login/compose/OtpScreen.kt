package com.fd.producer.onboarding.ui.login.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fd.producer.common.ui.components.AppAlertPrimary
import com.fd.producer.common.ui.components.AppLoader
import com.fd.producer.common.ui.components.HeightSpacer
import com.fd.producer.common.ui.components.PrimaryActionButton
import com.fd.producer.common.ui.state.UiState
import com.fd.producer.common.ui.theme.FieldDirectTheme
import com.fd.producer.onboarding.ui.R
import com.fd.producer.onboarding.ui.login.compose.component.AuthBrandHeader
import com.fd.producer.onboarding.ui.login.compose.component.AuthLayoutTokens
import com.fd.producer.onboarding.ui.login.compose.component.OtpInputRow
import com.fd.producer.onboarding.ui.login.util.PhoneNumberUtils
import com.fd.producer.onboarding.ui.login.viewmodel.LoginUiState
import com.fd.producer.onboarding.ui.login.viewmodel.LoginViewModel
import com.fd.producer.common.ui.R as CommonUiR

@Composable
internal fun OtpScreen(
    viewModel: LoginViewModel,
    onUserSignedIn: () -> Unit,
    onBackClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    val requestOtpState = viewModel.requestOtpState.collectAsStateWithLifecycle()
    val verifyOtpState = viewModel.verifyOtpState.collectAsStateWithLifecycle()
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    var dialogMessageRes by rememberSaveable { mutableIntStateOf(0) }
    var dialogSource by remember { mutableStateOf<DialogSource?>(null) }

    LaunchedEffect(requestOtpState.value, verifyOtpState.value) {
        when {
            verifyOtpState.value is UiState.Failure -> {
                dialogMessageRes = (verifyOtpState.value as UiState.Failure).messagesResource
                    ?: CommonUiR.string.generic_error_message
                dialogSource = DialogSource.Verify
            }

            requestOtpState.value is UiState.Failure -> {
                dialogMessageRes = (requestOtpState.value as UiState.Failure).messagesResource
                    ?: CommonUiR.string.generic_error_message
                dialogSource = DialogSource.Request
            }
        }
    }

    LaunchedEffect(verifyOtpState.value) {
        if (verifyOtpState.value is UiState.Success) {
            focusManager.clearFocus(force = true)
            keyboardController?.hide()
            onUserSignedIn()
            viewModel.handleEvent(LoginViewModel.Events.OnResetVerifyOtpState)
        }
    }

    OtpContent(
        modifier = modifier,
        uiState = uiState.value,
        isLoading = requestOtpState.value is UiState.Loading || verifyOtpState.value is UiState.Loading,
        onOtpChanged = {
            viewModel.handleEvent(LoginViewModel.Events.OnOtpChanged(it))
        },
        onVerifyClicked = {
            focusManager.clearFocus(force = true)
            keyboardController?.hide()
            viewModel.handleEvent(LoginViewModel.Events.OnVerifyOtp)
        },
        onResendClicked = {
            viewModel.handleEvent(LoginViewModel.Events.OnResendOtp)
        },
        onBackClicked = {
            focusManager.clearFocus(force = true)
            keyboardController?.hide()
            viewModel.handleEvent(LoginViewModel.Events.OnBackToPhone)
            onBackClicked()
        },
    )

    OtpOperationStateHandler(
        isLoading = requestOtpState.value is UiState.Loading || verifyOtpState.value is UiState.Loading,
        dialogMessageRes = dialogMessageRes,
        onDismissDialog = {
            when (dialogSource) {
                DialogSource.Request -> {
                    viewModel.handleEvent(LoginViewModel.Events.OnResetRequestOtpState)
                }

                DialogSource.Verify -> {
                    viewModel.handleEvent(LoginViewModel.Events.OnResetVerifyOtpState)
                }

                null -> Unit
            }
            dialogMessageRes = 0
            dialogSource = null
        },
    )
}

@Composable
private fun OtpOperationStateHandler(
    isLoading: Boolean,
    dialogMessageRes: Int,
    onDismissDialog: () -> Unit,
) {
    when {
        isLoading -> {
            AppLoader()
        }

        dialogMessageRes != 0 -> {
            AppAlertPrimary(
                title = stringResource(CommonUiR.string.something_went_wrong),
                message = stringResource(dialogMessageRes),
                confirmButtonText = stringResource(CommonUiR.string.ok_text),
                confirmButtonClick = onDismissDialog,
            )
        }
    }
}

@Composable
internal fun OtpContent(
    uiState: LoginUiState,
    onOtpChanged: (String) -> Unit,
    onVerifyClicked: () -> Unit,
    onResendClicked: () -> Unit,
    onBackClicked: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag(OtpTestIds.SCREEN_SCAFFOLD),
    ) {
        Image(
            painter = painterResource(id = R.drawable.loginpage),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(
                    horizontal = dimensionResource(CommonUiR.dimen.dimen_32_dp),
                    vertical = dimensionResource(CommonUiR.dimen.dimen_28_dp),
                )
                .testTag(OtpTestIds.SCREEN_CONTENT),
        ) {
            IconButton(
                modifier = Modifier
                    .clip(CircleShape)
                    .testTag(OtpTestIds.BACK_BUTTON),
                onClick = onBackClicked,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color.White.copy(alpha = 0.2f),
                    contentColor = Color.White,
                ),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.login_back),
                )
            }

            HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_24_dp))
            HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_36_dp))

            AuthBrandHeader(
                supportingText = stringResource(
                    R.string.login_otp_supporting_text,
                    PhoneNumberUtils.maskPhoneNumber(uiState.phoneNumber),
                ),
            )

            HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_28_dp))

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                OtpInputRow(
                    otpDigits = uiState.otpDigits,
                    isError = uiState.otpError != null,
                    enabled = isLoading.not(),
                    onOtpChanged = onOtpChanged,
                    testTagPrefix = OtpTestIds.DIGIT_PREFIX,
                )
            }

            val otpError = uiState.otpError
            if (otpError != null) {
                HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_12_dp))
                Text(
                    text = otpError,
                    color = Color.White,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag(OtpTestIds.ERROR_MESSAGE),
                )
            }

            HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_28_dp))

            PrimaryActionButton(
                text = stringResource(R.string.login_verify),
                modifier = Modifier
                    .fillMaxWidth(AuthLayoutTokens.CTA_WIDTH_FRACTION)
                    .align(Alignment.CenterHorizontally)
                    .testTag(OtpTestIds.VERIFY_BUTTON),
                onClick = onVerifyClicked,
                enabled = isLoading.not() && uiState.isOtpComplete,
            )

            HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_16_dp))

            TextButton(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .testTag(OtpTestIds.RESEND_BUTTON),
                onClick = onResendClicked,
                enabled = uiState.canResendOtp && isLoading.not(),
                colors = ButtonDefaults.textButtonColors(
                    contentColor = Color.White,
                    disabledContentColor = Color.White.copy(
                        alpha = AuthLayoutTokens.DISABLED_CONTENT_ALPHA,
                    ),
                ),
            ) {
                Text(
                    text = if (uiState.canResendOtp) {
                        stringResource(R.string.login_resend)
                    } else {
                        stringResource(
                            R.string.login_resend_timer,
                            uiState.resendCountdownSeconds,
                        )
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                )
            }

            HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_48_dp))
        }
    }
}

internal object OtpTestIds {
    const val SCREEN_SCAFFOLD = "otpScreenScaffold"
    const val SCREEN_CONTENT = "otpScreenContent"
    const val BACK_BUTTON = "otpBackButton"
    const val VERIFY_BUTTON = "otpVerifyButton"
    const val RESEND_BUTTON = "otpResendButton"
    const val ERROR_MESSAGE = "otpErrorMessage"
    const val DIGIT_PREFIX = "otpDigit"
}

private enum class DialogSource {
    Request,
    Verify,
}

@Preview(showBackground = true)
@Composable
private fun OtpContentPreview() {
    FieldDirectTheme {
        OtpContent(
            uiState = LoginUiState(
                phoneNumber = "9999999999",
                otpDigits = listOf("1", "2", "", ""),
                resendCountdownSeconds = 45,
            ),
            onOtpChanged = {},
            onVerifyClicked = {},
            onResendClicked = {},
            onBackClicked = {},
        )
    }
}
