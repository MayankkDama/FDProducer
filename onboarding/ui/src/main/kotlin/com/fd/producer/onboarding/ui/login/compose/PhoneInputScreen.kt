package com.fd.producer.onboarding.ui.login.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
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
import com.fd.producer.onboarding.ui.login.viewmodel.LoginUiState
import com.fd.producer.onboarding.ui.login.viewmodel.LoginViewModel
import com.fd.producer.common.ui.R as CommonUiR

@Composable
internal fun PhoneInputScreen(
    viewModel: LoginViewModel,
    onUserSignedIn: () -> Unit,
    onNavigateToOtp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    val sessionState = viewModel.sessionState.collectAsStateWithLifecycle()
    val requestOtpState = viewModel.requestOtpState.collectAsStateWithLifecycle()
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    var dialogMessageRes by rememberSaveable { mutableIntStateOf(0) }

    LaunchedEffect(sessionState.value) {
        val state = sessionState.value
        if (state is UiState.Success && state.data == true) {
            onUserSignedIn()
        }
    }

    LaunchedEffect(requestOtpState.value) {
        if (requestOtpState.value is UiState.Failure) {
            dialogMessageRes = (requestOtpState.value as UiState.Failure).messagesResource
                ?: CommonUiR.string.generic_error_message
        }
    }

    LaunchedEffect(requestOtpState.value) {
        if (requestOtpState.value is UiState.Success) {
            focusManager.clearFocus(force = true)
            keyboardController?.hide()
            onNavigateToOtp()
            viewModel.handleEvent(LoginViewModel.Events.OnResetRequestOtpState)
        }
    }

    when (val state = sessionState.value) {
        is UiState.Loading -> Unit
        is UiState.Success -> {
            if (state.data != true) {
                PhoneInputContent(
                    modifier = modifier,
                    uiState = uiState.value,
                    isLoading = requestOtpState.value is UiState.Loading,
                    onPhoneChanged = {
                        viewModel.handleEvent(LoginViewModel.Events.OnPhoneChanged(it))
                    },
                    onNextClicked = {
                        focusManager.clearFocus(force = true)
                        keyboardController?.hide()
                        viewModel.handleEvent(LoginViewModel.Events.OnRequestOtp)
                    },
                )
            }
        }

        is UiState.Failure,
        is UiState.Idle,
        is UiState.NoInternet,
        -> {
            PhoneInputContent(
                modifier = modifier,
                uiState = uiState.value,
                isLoading = requestOtpState.value is UiState.Loading,
                onPhoneChanged = {
                    viewModel.handleEvent(LoginViewModel.Events.OnPhoneChanged(it))
                },
                onNextClicked = {
                    focusManager.clearFocus(force = true)
                    keyboardController?.hide()
                    viewModel.handleEvent(LoginViewModel.Events.OnRequestOtp)
                },
            )
        }
    }

    PhoneRequestStateHandler(
        isLoading = requestOtpState.value is UiState.Loading,
        dialogMessageRes = dialogMessageRes,
        onResetRequestState = {
            dialogMessageRes = 0
            viewModel.handleEvent(LoginViewModel.Events.OnResetRequestOtpState)
        },
    )
}

@Composable
private fun PhoneRequestStateHandler(
    isLoading: Boolean,
    dialogMessageRes: Int,
    onResetRequestState: () -> Unit,
) {
    when {
        isLoading -> AppLoader()
        dialogMessageRes != 0 -> {
            AppAlertPrimary(
                title = stringResource(CommonUiR.string.something_went_wrong),
                message = stringResource(dialogMessageRes),
                confirmButtonText = stringResource(CommonUiR.string.ok_text),
                confirmButtonClick = onResetRequestState,
            )
        }
    }
}

@Composable
internal fun PhoneInputContent(
    uiState: LoginUiState,
    onPhoneChanged: (String) -> Unit,
    onNextClicked: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag(PhoneInputTestIds.SCREEN_SCAFFOLD),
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
                .testTag(PhoneInputTestIds.SCREEN_CONTENT),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_64_dp))

            AuthBrandHeader(
                supportingText = stringResource(R.string.login_supporting_text),
            )

            HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_36_dp))

            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(PhoneInputTestIds.PHONE_FIELD),
                value = uiState.phoneNumber,
                onValueChange = onPhoneChanged,
                singleLine = true,
                placeholder = {
                    Text(
                        text = stringResource(R.string.login_phone_placeholder),
                        color = AuthLayoutTokens.PhonePlaceholderColor,
                    )
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone,
                    imeAction = ImeAction.Done,
                ),
                keyboardActions = KeyboardActions(
                    onDone = { onNextClicked() },
                ),
                textStyle = MaterialTheme.typography.titleMedium.copy(
                    color = AuthLayoutTokens.PhoneInputTextColor,
                    fontWeight = FontWeight.Medium,
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    disabledContainerColor = Color.White,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    disabledBorderColor = Color.Transparent,
                    errorContainerColor = Color.White,
                    errorBorderColor = Color.Transparent,
                ),
                isError = uiState.phoneError != null,
                enabled = isLoading.not(),
                supportingText = {
                    val phoneError = uiState.phoneError
                    if (phoneError != null) {
                        Text(
                            text = phoneError,
                            color = Color.White,
                        )
                    }
                },
            )

            HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_26_dp))

            PrimaryActionButton(
                text = stringResource(R.string.login_next),
                modifier = Modifier
                    .fillMaxWidth(AuthLayoutTokens.CTA_WIDTH_FRACTION)
                    .testTag(PhoneInputTestIds.NEXT_BUTTON),
                onClick = onNextClicked,
                enabled = isLoading.not(),
            )

            HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_48_dp))
        }
    }
}

internal object PhoneInputTestIds {
    const val SCREEN_SCAFFOLD = "phoneInputScreenScaffold"
    const val SCREEN_CONTENT = "phoneInputScreenContent"
    const val PHONE_FIELD = "phoneInputField"
    const val NEXT_BUTTON = "phoneInputNextButton"
    const val LOADING = "phoneInputLoading"
}

@Preview(showBackground = true)
@Composable
private fun PhoneInputContentPreview() {
    FieldDirectTheme {
        PhoneInputContent(
            uiState = LoginUiState(),
            onPhoneChanged = {},
            onNextClicked = {},
        )
    }
}
