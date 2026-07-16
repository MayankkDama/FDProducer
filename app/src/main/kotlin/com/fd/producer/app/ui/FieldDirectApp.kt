package com.fd.producer.app.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.fd.producer.home.ui.navigation.HomeFeatureRoutes
import com.fd.producer.home.ui.navigation.homeGraph
import com.fd.producer.onboarding.ui.login.viewmodel.LoginViewModel
import com.fd.producer.onboarding.ui.navigation.OnboardingRoutes
import com.fd.producer.onboarding.ui.navigation.onboardingGraph

/**
 * Root composable that sets up the navigation host.
 */
@Composable
fun FieldDirectApp(
    loginViewModel: LoginViewModel,
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = OnboardingRoutes.OnboardingFeature.route,
    ) {
        onboardingGraph(
            navController = navController,
            loginViewModel = loginViewModel,
            onUserSignedIn = {
                navController.navigate(HomeFeatureRoutes.HomeFeature.route) {
                    popUpTo(navController.graph.id)
                    launchSingleTop = true
                }
            },
        )
        homeGraph()
    }
}
