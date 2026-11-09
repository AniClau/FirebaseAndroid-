package com.claudia.androidfirebase.navigation

// Rutas de la app: cada pantalla tiene un identificador único.
sealed class AppScreens(val route: String) {
    object Login : AppScreens("login_screen")
    object Home : AppScreens("home_screen")
}
