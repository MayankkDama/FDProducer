package com.fd.producer.common.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.DialogProperties
import com.fd.producer.common.ui.R
import com.fd.producer.common.ui.theme.FAFont
import com.fd.producer.common.ui.theme.FieldDirectTheme
import com.fd.producer.common.ui.theme.Typography

/** Alert dialog with title, message, confirm and optional dismiss buttons. */
@Composable
fun AppAlertPrimary(
    modifier: Modifier = Modifier,
    title: String,
    message: String? = null,
    confirmButtonText: String,
    confirmButtonClick: () -> Unit,
    dismissButtonText: String? = null,
    dismissButtonClick: (() -> Unit)? = null,
    confirmButtonColor: Color = MaterialTheme.colorScheme.primary,
    dismissButtonColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
) {
    BasicAlertDialog(
        onDismissRequest = {},
        modifier = modifier.padding(all = dimensionResource(id = R.dimen.dimen_20_dp)),
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
        ),
    ) {
        Surface(
            shape = RoundedCornerShape(dimensionResource(id = R.dimen.dimen_24_dp)),
            color = MaterialTheme.colorScheme.background,
            border = BorderStroke(
                width = dimensionResource(id = R.dimen.dimen_1_dp),
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.18f),
            ),
            tonalElevation = dimensionResource(id = R.dimen.dimen_2_dp),
            shadowElevation = dimensionResource(id = R.dimen.dimen_10_dp),
        ) {
            Column(
                modifier = Modifier
                    .padding(
                        horizontal = dimensionResource(id = R.dimen.dimen_24_dp),
                        vertical = dimensionResource(id = R.dimen.dimen_24_dp),
                    )
                    .testTag(CommonUiScreenIds.ALERT_DIALOG_ID),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                AppAlertTitle(title = title)

                AppAlertMessage(message = message)

                HeightSpacer(size = dimensionResource(id = R.dimen.dimen_24_dp))

                AppAlertPrimaryActionsRow(
                    confirmButtonText = confirmButtonText,
                    confirmButtonClick = confirmButtonClick,
                    dismissButtonText = dismissButtonText,
                    dismissButtonClick = dismissButtonClick,
                    confirmButtonColor = confirmButtonColor,
                    dismissButtonColor = dismissButtonColor,
                )
            }
        }
    }
}

@Composable
private fun AppAlertTitle(title: String) {
    Text(
        modifier = Modifier.testTag(CommonUiScreenIds.ALERT_TITLE_ID),
        text = title,
        style = Typography.bodyMedium.copy(
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            lineHeight = FAFont.sp_24,
            fontWeight = FontWeight.SemiBold,
        ),
    )
}

@Composable
private fun AppAlertMessage(message: String?) {
    message?.let {
        HeightSpacer(size = dimensionResource(id = R.dimen.dimen_20_dp))
        Text(
            modifier = Modifier.testTag(CommonUiScreenIds.ALERT_MESSAGE_ID),
            text = message,
            style = Typography.bodySmall.copy(
                color = MaterialTheme.colorScheme.surfaceVariant,
                fontSize = FAFont.sp_16,
                textAlign = TextAlign.Center,
            ),
        )
    }
}

@Composable
private fun AppAlertPrimaryActionsRow(
    confirmButtonText: String,
    confirmButtonClick: () -> Unit,
    dismissButtonText: String? = null,
    dismissButtonClick: (() -> Unit)? = null,
    confirmButtonColor: Color = MaterialTheme.colorScheme.primary,
    dismissButtonColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
) {
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        dismissButtonText?.let {
            dismissButtonClick?.let {
                OutlinedButton(
                    modifier = Modifier
                        .testTag(CommonUiScreenIds.ALERT_DISMISS_BUTTON_ID)
                        .clip(
                            shape = RoundedCornerShape(dimensionResource(id = R.dimen.dimen_40_dp)),
                        ),
                    onClick = dismissButtonClick,
                    border = BorderStroke(
                        width = dimensionResource(id = R.dimen.dimen_1_dp),
                        color = dismissButtonColor,
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                    ),
                    contentPadding = PaddingValues(
                        horizontal = dimensionResource(id = R.dimen.dimen_40_dp),
                        vertical = dimensionResource(id = R.dimen.dimen_16_dp),
                    ),
                ) {
                    Text(
                        text = dismissButtonText,
                        style = Typography.bodySmall.copy(
                            color = dismissButtonColor,
                            fontWeight = FontWeight.SemiBold,
                        ),
                    )
                }

                WidthSpacer(size = dimensionResource(id = R.dimen.dimen_10_dp))
            }
        }

        Button(
            modifier = Modifier
                .testTag(CommonUiScreenIds.ALERT_CONFIRM_BUTTON_ID)
                .clip(
                    shape = RoundedCornerShape(dimensionResource(id = R.dimen.dimen_40_dp)),
                ),
            onClick = confirmButtonClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = confirmButtonColor,
            ),
            contentPadding = PaddingValues(
                horizontal = dimensionResource(id = R.dimen.dimen_40_dp),
                vertical = dimensionResource(id = R.dimen.dimen_16_dp),
            ),
        ) {
            Text(
                text = confirmButtonText,
                style = Typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.SemiBold,
                ),
            )
        }
    }
}

/** Alert dialog variant using secondary colors. */
@Composable
fun AppAlertSecondary(
    modifier: Modifier = Modifier,
    title: String,
    message: String? = null,
    confirmButtonText: String,
    confirmButtonClick: () -> Unit,
    dismissButtonText: String? = null,
    dismissButtonClick: (() -> Unit)? = null,
    confirmButtonColor: Color = MaterialTheme.colorScheme.secondary,
    dismissButtonColor: Color = MaterialTheme.colorScheme.secondary,
) {
    AppAlertPrimary(
        modifier = modifier,
        title = title,
        message = message,
        confirmButtonText = confirmButtonText,
        confirmButtonClick = confirmButtonClick,
        dismissButtonText = dismissButtonText,
        dismissButtonClick = dismissButtonClick,
        confirmButtonColor = confirmButtonColor,
        dismissButtonColor = dismissButtonColor,
    )
}

@Preview(name = "Light Mode", uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AppAlertPrimaryPreviewTitleMessageTwoButton() {
    FieldDirectTheme {
        AppAlertPrimary(
            title = "This is the title in Alert Dialog with two buttons",
            message = "This is the message in Alert Dialog with two buttons",
            confirmButtonText = "Close",
            confirmButtonClick = {},
            dismissButtonText = "No",
            dismissButtonClick = {},
        )
    }
}

@Preview(name = "Light Mode", uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AppAlertSecondaryPreviewTitleMessageTwoButton() {
    FieldDirectTheme {
        AppAlertSecondary(
            title = "This is the title in Alert Dialog with two buttons",
            message = "This is the message in Alert Dialog with two buttons",
            confirmButtonText = "Close",
            confirmButtonClick = {},
            dismissButtonText = "No",
            dismissButtonClick = {},
        )
    }
}

@Preview(name = "Light Mode", uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AppAlertPrimaryPreviewSingleButton() {
    FieldDirectTheme {
        AppAlertPrimary(
            title = "This is the title in Alert Dialog with single button",
            confirmButtonText = "Yes",
            confirmButtonClick = {},
        )
    }
}
