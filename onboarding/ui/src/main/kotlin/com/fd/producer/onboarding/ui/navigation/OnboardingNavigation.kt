package com.fd.producer.onboarding.ui.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.fd.producer.onboarding.ui.login.compose.OtpScreen
import com.fd.producer.onboarding.ui.login.compose.PhoneInputScreen
import com.fd.producer.onboarding.ui.login.viewmodel.LoginViewModel

/**
 * Builds the onboarding feature navigation graph.
 * Shares [loginViewModel] across phone and OTP screens for continuous auth state.
 *
 * @param navController NavController for navigation between screens
 * @param loginViewModel Shared login ViewModel owned by the activity / app root
 * @param onUserSignedIn Callback invoked when authentication succeeds
 */
fun NavGraphBuilder.onboardingGraph(
    navController: NavHostController,
    loginViewModel: LoginViewModel,
    onUserSignedIn: () -> Unit,
) {
    navigation(
        route = OnboardingRoutes.OnboardingFeature.route,
        startDestination = OnboardingRoutes.PhoneInput.route,
    ) {
        composable(OnboardingRoutes.PhoneInput.route) {
            PhoneInputScreen(
                viewModel = loginViewModel,
                onUserSignedIn = onUserSignedIn,
                onNavigateToOtp = {
                    navController.navigate(OnboardingRoutes.Otp.route)
                },
            )
        }

        composable(OnboardingRoutes.Otp.route) {
            OtpScreen(
                viewModel = loginViewModel,
                onUserSignedIn = onUserSignedIn,
                onBackClicked = {
                    navController.popBackStack()
                },
            )
        }
    }
}

/**
 * Navigation routes for the onboarding feature.
 */
sealed class OnboardingRoutes(val route: String) {

    data object OnboardingFeature :
        OnboardingRoutes(route = "onboardingFeature")

    data object PhoneInput :
        OnboardingRoutes(route = "phoneInput")

    data object Otp :
        OnboardingRoutes(route = "otp")
}
