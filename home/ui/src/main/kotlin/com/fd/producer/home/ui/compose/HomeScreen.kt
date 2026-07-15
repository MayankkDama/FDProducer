package com.fd.producer.home.ui.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.fd.producer.common.ui.theme.FieldDirectTheme
import com.fd.producer.home.ui.R

/**
 * Home screen placeholder.
 *
 * Replace this with your app's main content.
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.testTag(HomeScreenIds.HOME_SCREEN_SCAFFOLD),
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag(HomeScreenIds.HOME_SCREEN_CONTENT),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = stringResource(R.string.welcome_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = stringResource(R.string.welcome_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

object HomeScreenIds {
    const val HOME_SCREEN_SCAFFOLD = "homeScreenScaffold"
    const val HOME_SCREEN_CONTENT = "homeScreenContent"
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    FieldDirectTheme {
        HomeScreen()
    }
}
