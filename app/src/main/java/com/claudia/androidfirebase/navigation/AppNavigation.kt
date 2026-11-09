package com.claudia.androidfirebase.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.claudia.androidfirebase.screens.home.HomeScreen
import com.claudia.androidfirebase.screens.login.LoginScreen
import com.google.firebase.analytics.FirebaseAnalytics

// Grafo de navegación; la instancia de analytics se pasa a cada pantalla.
@Composable
fun AppNavigation(analytics: FirebaseAnalytics) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppScreens.Login.route
    ) {
        composable(AppScreens.Login.route) {
            LoginScreen(
                analytics = analytics,
                onLoginClick = {
                    navController.navigate(AppScreens.Home.route) {
                        // Quita Login de la pila para que "atrás" no regrese al login
                        popUpTo(AppScreens.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(AppScreens.Home.route) {
            HomeScreen(analytics = analytics)
        }
    }
}
