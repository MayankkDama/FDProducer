package com.fd.producer.common.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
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
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
        ),
        content = {
            Row(
                modifier = Modifier
                    .background(color = MaterialTheme.colorScheme.primaryContainer)
                    .testTag(CommonUiScreenIds.LOADER_DIALOG_ID),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    modifier = Modifier
                        .padding(
                            vertical = dimensionResource(id = R.dimen.dimen_30_dp),
                            horizontal = dimensionResource(id = R.dimen.dimen_10_dp),
                        )
                        .testTag(CommonUiScreenIds.LOADER_TEXT_ID),
                    text = stringResource(content),
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                Spacer(
                    modifier = Modifier.width(dimensionResource(id = R.dimen.dimen_20_dp)),
                )
                CircularProgressIndicator(
                    modifier = Modifier
                        .padding(
                            vertical = dimensionResource(id = R.dimen.dimen_30_dp),
                            horizontal = dimensionResource(id = R.dimen.dimen_10_dp),
                        )
                        .testTag(CommonUiScreenIds.LOADER_PROGRESS_INDICATOR_ID),
                    color = MaterialTheme.colorScheme.secondary,
                )
            }
        },
        onDismissRequest = {},
        modifier = modifier.padding(all = dimensionResource(id = R.dimen.dimen_20_dp)),
    )
}

@Preview(name = "Light Mode", uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AppLoaderPreview() {
    FieldDirectTheme {
        AppLoader()
    }
}
