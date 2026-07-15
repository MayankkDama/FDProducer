package com.fd.producer.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.fd.producer.app.ui.FieldDirectApp
import com.fd.producer.common.ui.theme.FieldDirectTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main activity that hosts the Compose UI.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_FieldDirect)
        super.onCreate(savedInstanceState)
        setContent {
            FieldDirectTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    FieldDirectApp()
                }
            }
        }
    }
}
