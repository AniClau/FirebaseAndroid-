package com.claudia.androidfirebase.screens.login

import android.os.Bundle
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.claudia.androidfirebase.navigation.TrackScreen
import com.google.firebase.analytics.FirebaseAnalytics

@Composable
fun LoginScreen(analytics: FirebaseAnalytics, onLoginClick: () -> Unit) {
    // Analytics: registra screen_view al entrar a Login
    TrackScreen("Ingreso a Login Screen", analytics)

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Parte superior: enlace para registrarse
        Text(
            text = "¿No tienes una cuenta? Regístrate",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .align(Alignment.End)
                .clickable {
                    // Analytics: evento personalizado "configuracion" con dos parámetros.
                    // Nombres sin espacios ni acentos; los valores sí pueden tener espacios.
                    analytics.logEvent("configuracion", Bundle().apply {
                        putString("valor1", "no tiene cuenta")
                        putString("valor2", "registro de nuevo usuario")
                    })
                }
        )

        // Parte central: formulario
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "Login", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(24.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Correo") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))
            // Por ahora sin autenticación real (siguiente episodio)
            Button(onClick = onLoginClick, modifier = Modifier.fillMaxWidth()) {
                Text("Iniciar sesión")
            }
        }

        // Parte inferior: enlace de contraseña olvidada
        Text(
            text = "¿Olvidaste tu contraseña?",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.clickable {
                // Analytics: evento personalizado "usuario_error" con un parámetro
                analytics.logEvent("usuario_error", Bundle().apply {
                    putString("valor1", "olvido contraseña")
                })
            }
        )
    }
}
