package com.claudia.androidfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.claudia.androidfirebase.navigation.AppNavigation
import com.claudia.androidfirebase.screens.Screen
import com.google.firebase.analytics.FirebaseAnalytics

class MainActivity : ComponentActivity() {
    // Instancia de Firebase Analytics, compartida con toda la navegación
    private lateinit var analytics: FirebaseAnalytics

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        analytics = FirebaseAnalytics.getInstance(this)
        setContent {
            Screen {
                AppNavigation(analytics)
            }
        }
    }
}
