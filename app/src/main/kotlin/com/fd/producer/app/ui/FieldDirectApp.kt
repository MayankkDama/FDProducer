package com.fd.producer.app.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.fd.producer.home.ui.navigation.HomeFeatureRoutes
import com.fd.producer.home.ui.navigation.homeGraph

/**
 * Root composable that sets up the navigation host.
 */
@Composable
fun FieldDirectApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HomeFeatureRoutes.HomeFeature.route,
    ) {
        homeGraph()
    }
}
