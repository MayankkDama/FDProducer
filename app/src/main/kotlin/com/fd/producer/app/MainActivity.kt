package com.fd.producer.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.fd.producer.app.ui.FieldDirectApp
import com.fd.producer.common.ui.state.UiState
import com.fd.producer.common.ui.theme.FieldDirectTheme
import com.fd.producer.onboarding.ui.login.viewmodel.LoginViewModel
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main activity that hosts the Compose UI.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val loginViewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_FieldDirect)
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT,
            ),
            navigationBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT,
            ),
        )
        splashScreen.setKeepOnScreenCondition {
            loginViewModel.sessionState.value is UiState.Loading
        }
        setContent {
            FieldDirectTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    FieldDirectApp(
                        loginViewModel = loginViewModel,
                    )
                }
            }
        }
    }
}
