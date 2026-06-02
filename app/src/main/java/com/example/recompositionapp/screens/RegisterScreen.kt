package com.example.recompositionapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.recompositionapp.data.RegisterRepository

@Composable
fun RegisterScreen(
    navController: NavHostController
) {

    var nombre by remember {
        mutableStateOf("")
    }

    var correo by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var mensaje by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Registro de Usuario",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = {
                nombre = it
            },
            label = {
                Text("Nombre")
            }
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedTextField(
            value = correo,
            onValueChange = {
                correo = it
            },
            label = {
                Text("Correo")
            }
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = {
                Text("Contraseña")
            }
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Button(
            onClick = {

                val registrado =
                    RegisterRepository.register(
                        nombre,
                        correo,
                        password
                    )

                if (registrado) {

                    mensaje =
                        "✅ Usuario registrado correctamente"

                    navController.navigate("login")

                } else {

                    mensaje =
                        "❌ Error al registrar"
                }
            }
        ) {
            Text("Registrarse")
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = mensaje
        )

        TextButton(
            onClick = {
                navController.navigate("login")
            }
        ) {
            Text("Ya tengo cuenta")
        }
    }
}