package com.claudia.androidfirebase.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.claudia.androidfirebase.ui.theme.AndroidfirebaseTheme

// Contenedor base: aplica el tema y un fondo a pantalla completa.
@Composable
fun Screen(content: @Composable () -> Unit) {
    AndroidfirebaseTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            content()
        }
    }
}
