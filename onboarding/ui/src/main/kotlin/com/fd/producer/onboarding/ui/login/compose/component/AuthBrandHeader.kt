package com.fd.producer.onboarding.ui.login.compose.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.fd.producer.common.ui.components.HeightSpacer
import com.fd.producer.common.ui.theme.FieldDirectTheme
import com.fd.producer.onboarding.ui.R
import com.fd.producer.common.ui.R as CommonUiR

@Composable
internal fun AuthBrandHeader(
    supportingText: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_app),
            contentDescription = stringResource(R.string.onboarding_title),
            modifier = Modifier.size(dimensionResource(CommonUiR.dimen.dimen_100_dp)),
            contentScale = ContentScale.Fit,
        )

        HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_20_dp))

        Image(
            painter = painterResource(id = R.drawable.fd_logo),
            contentDescription = stringResource(R.string.onboarding_title),
            modifier = Modifier.fillMaxWidth(AuthLayoutTokens.LOGO_WIDTH_FRACTION),
            contentScale = ContentScale.FillWidth,
        )

        HeightSpacer(size = dimensionResource(CommonUiR.dimen.dimen_28_dp))

        Text(
            text = supportingText,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            textAlign = TextAlign.Center,
        )
    }
}

@Preview(showBackground = true, backgroundColor = PREVIEW_BACKGROUND_COLOR)
@Composable
private fun AuthBrandHeaderPreview() {
    FieldDirectTheme {
        AuthBrandHeader(
            supportingText = stringResource(R.string.login_supporting_text),
        )
    }
}

private const val PREVIEW_BACKGROUND_COLOR = 0xFF1E4A2EL
