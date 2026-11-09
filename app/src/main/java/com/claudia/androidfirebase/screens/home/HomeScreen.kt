package com.claudia.androidfirebase.screens.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.claudia.androidfirebase.navigation.TrackScreen
import com.google.firebase.analytics.FirebaseAnalytics

@Composable
fun HomeScreen(analytics: FirebaseAnalytics) {
    // Analytics: registra screen_view al entrar a Home
    TrackScreen("Ingreso a Home Screen", analytics)

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Inicio")
    }
}
