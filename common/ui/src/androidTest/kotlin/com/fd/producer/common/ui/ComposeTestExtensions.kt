package com.fd.producer.common.ui

import com.fd.producer.common.ui.theme.FieldDirectTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.ComposeContentTestRule

internal fun ComposeContentTestRule.setThemedContent(content: @Composable () -> Unit) {
    setContent {
        FieldDirectTheme {
            content()
        }
    }
}
