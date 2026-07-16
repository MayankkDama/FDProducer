package com.fd.producer.common.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.DialogProperties
import com.fd.producer.common.ui.R
import com.fd.producer.common.ui.theme.FieldDirectTheme

/**
 * Blocking loader dialog with message and spinner.
 *
 * Non-dismissible (back press / outside click) and intended for short, critical loading states.
 */
@Composable
fun AppLoader(
    modifier: Modifier = Modifier,
    content: Int = R.string.please_wait,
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
                        horizontal = dimensionResource(id = R.dimen.dimen_32_dp),
                        vertical = dimensionResource(id = R.dimen.dimen_24_dp),
                    )
                    .testTag(CommonUiScreenIds.LOADER_DIALOG_ID),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .size(dimensionResource(id = R.dimen.dimen_40_dp))
                        .testTag(CommonUiScreenIds.LOADER_PROGRESS_INDICATOR_ID),
                    color = MaterialTheme.colorScheme.primary,
                    strokeWidth = dimensionResource(id = R.dimen.dimen_2_dp),
                )

                Spacer(
                    modifier = Modifier.size(dimensionResource(id = R.dimen.dimen_16_dp)),
                )

                Text(
                    modifier = Modifier
                        .testTag(CommonUiScreenIds.LOADER_TEXT_ID),
                    text = stringResource(content),
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.titleMedium,
                )
            }
        }
    }
}

@Preview(name = "Light Mode", uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AppLoaderPreview() {
    FieldDirectTheme {
        AppLoader()
    }
}
