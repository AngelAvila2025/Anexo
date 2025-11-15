package mx.edu.utez.anexo.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import mx.edu.utez.anexo.ui.components.SimpleTextField
import androidx.compose.material3.Button

@Composable
fun LoginScreen(nav: NavController) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("CARRAZOS", color = Color.White)
        Spacer(Modifier.height(12.dp))
        SimpleTextField("Usuario", username) { username = it }
        Spacer(Modifier.height(8.dp))
        SimpleTextField("Contraseña", password) { password = it }
        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            if (username == "admin" && password == "123") {
                error = ""
                nav.navigate("list") {
                    popUpTo("login") { inclusive = true }
                }
            } else {
                error = "Usuario o contraseña incorrectos"
            }
        }) {
            Text("Iniciar sesión")
        }
        if (error.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            Text(error, color = Color.Red)
        }
    }
}
