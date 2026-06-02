package com.example.recompositionapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recompositionapp.data.UserRepository

@Composable
fun ProfileScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = null,
            modifier = Modifier.size(120.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        val user = UserRepository.getUser()

        Text(
            text = user?.nombre ?: "Usuario no registrado"
        )

        Text(
            text = user?.correo ?: "Sin correo"
        )

        Spacer(modifier = Modifier.height(8.dp))

        AssistChip(
            onClick = {},
            label = {
                Text("Cliente Premium")
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Mis Pedidos",
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("• Pedido #1001")
                Text("• Pedido #1002")
                Text("• Pedido #1003")
            }
        }
    }
}