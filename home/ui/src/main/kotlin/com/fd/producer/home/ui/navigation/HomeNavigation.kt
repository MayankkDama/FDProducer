package com.fd.producer.home.ui.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.fd.producer.home.ui.compose.HomeScreen

/**
 * Home feature navigation graph.
 */
fun NavGraphBuilder.homeGraph() {
    navigation(
        route = HomeFeatureRoutes.HomeFeature.route,
        startDestination = HomeFeatureRoutes.HomeScreen.route,
    ) {
        composable(
            route = HomeFeatureRoutes.HomeScreen.route,
        ) {
            HomeScreen()
        }
    }
}

/**
 * Routes for the home feature.
 */
sealed class HomeFeatureRoutes(val route: String) {
    data object HomeFeature : HomeFeatureRoutes(route = "homeFeature")
    data object HomeScreen : HomeFeatureRoutes(route = "homeScreen")
}
