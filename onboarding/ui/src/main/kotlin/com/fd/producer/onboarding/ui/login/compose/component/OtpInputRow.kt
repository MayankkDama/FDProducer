package com.fd.producer.onboarding.ui.login.compose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.fd.producer.common.ui.theme.FieldDirectTheme
import com.fd.producer.onboarding.ui.login.util.PhoneNumberUtils
import com.fd.producer.common.ui.R as CommonUiR

@Composable
fun OtpInputRow(
    otpDigits: List<String>,
    isError: Boolean,
    enabled: Boolean,
    onOtpChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
    testTagPrefix: String = "otpDigit",
) {
    val otpValue = remember(otpDigits) { otpDigits.joinToString(separator = "") }
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    val interactionSource = remember { MutableInteractionSource() }
    var hasFocus by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
            ) {
                focusRequester.requestFocus()
                keyboardController?.show()
            },
    ) {
        BasicTextField(
            value = otpValue,
            onValueChange = { onOtpChanged(PhoneNumberUtils.sanitizeOtp(it)) },
            enabled = enabled,
            singleLine = true,
            textStyle = MaterialTheme.typography.bodySmall.copy(color = Color.Transparent),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword,
                imeAction = ImeAction.Done,
            ),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            modifier = Modifier
                .focusRequester(focusRequester)
                .onFocusChanged { hasFocus = it.isFocused }
                .testTag("${testTagPrefix}HiddenField")
                .clearAndSetSemantics { },
            decorationBox = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(
                        dimensionResource(CommonUiR.dimen.dimen_12_dp),
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    otpDigits.forEachIndexed { index, digit ->
                        OtpDigitBox(
                            value = digit,
                            isError = isError,
                            isFocused = hasFocus && index == otpValue.length.coerceAtMost(otpDigits.lastIndex),
                            testTag = "$testTagPrefix$index",
                        )
                    }
                }
            },
        )
    }

    LaunchedEffect(enabled) {
        if (enabled) {
            focusRequester.requestFocus()
        }
    }
}

@Composable
private fun OtpDigitBox(
    value: String,
    isError: Boolean,
    isFocused: Boolean,
    testTag: String,
    modifier: Modifier = Modifier,
) {
    val borderColor = when {
        isError -> MaterialTheme.colorScheme.error
        isFocused -> MaterialTheme.colorScheme.secondaryContainer
        else -> MaterialTheme.colorScheme.outline
    }

    Box(
        modifier = modifier
            .size(
                width = dimensionResource(CommonUiR.dimen.dimen_56_dp),
                height = dimensionResource(CommonUiR.dimen.dimen_64_dp),
            )
            .border(
                width = if (isFocused) {
                    dimensionResource(CommonUiR.dimen.dimen_2_dp)
                } else {
                    dimensionResource(CommonUiR.dimen.dimen_1_dp)
                },
                color = borderColor,
                shape = RoundedCornerShape(dimensionResource(CommonUiR.dimen.dimen_12_dp)),
            )
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(dimensionResource(CommonUiR.dimen.dimen_12_dp)),
            )
            .defaultMinSize(
                minWidth = dimensionResource(CommonUiR.dimen.dimen_56_dp),
                minHeight = dimensionResource(CommonUiR.dimen.dimen_64_dp),
            )
            .testTag(testTag),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge.copy(
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold,
            ),
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OtpInputRowPreview() {
    FieldDirectTheme {
        OtpInputRow(
            otpDigits = listOf("1", "2", "", ""),
            isError = false,
            enabled = true,
            onOtpChanged = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OtpInputRowErrorPreview() {
    FieldDirectTheme {
        OtpInputRow(
            otpDigits = listOf("1", "2", "3", "4"),
            isError = true,
            enabled = true,
            onOtpChanged = {},
        )
    }
}
