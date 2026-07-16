package com.fd.producer.common.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.fd.producer.common.ui.R
import com.fd.producer.common.ui.theme.FieldDirectTheme

@Composable
fun PrimaryActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    containerColor: Color = MaterialTheme.colorScheme.secondaryContainer,
    contentColor: Color = Color.White,
) {
    Button(
        modifier = modifier,
        onClick = onClick,
        enabled = enabled,
        contentPadding = PaddingValues(
            vertical = dimensionResource(R.dimen.dimen_14_dp),
        ),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor.copy(alpha = 0.6f),
            disabledContentColor = contentColor,
        ),
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(dimensionResource(R.dimen.dimen_22_dp)),
                color = contentColor,
                strokeWidth = dimensionResource(R.dimen.dimen_2_dp),
            )
        } else {
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PrimaryActionButtonPreview() {
    FieldDirectTheme {
        PrimaryActionButton(
            text = "Next",
            onClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PrimaryActionButtonLoadingPreview() {
    FieldDirectTheme {
        PrimaryActionButton(
            text = "Verify",
            onClick = {},
            isLoading = true,
        )
    }
}
