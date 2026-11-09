package com.claudia.androidfirebase.navigation

import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import com.google.firebase.analytics.FirebaseAnalytics

/**
 * Registra el evento estándar SCREEN_VIEW de Firebase Analytics.
 * Se usa DisposableEffect con `name` como clave para que el evento se envíe
 * una sola vez al entrar a la pantalla y no en cada recomposición.
 */
@Composable
fun TrackScreen(name: String, analytics: FirebaseAnalytics) {
    DisposableEffect(name) {
        // El nombre de la pantalla se verá en Analytics como parámetro screen_name
        analytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, Bundle().apply {
            putString(FirebaseAnalytics.Param.SCREEN_NAME, name)
        })
        onDispose { }
    }
}
