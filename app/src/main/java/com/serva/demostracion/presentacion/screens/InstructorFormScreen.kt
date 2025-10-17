package com.serva.demostracion.presentacion.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun InstructorFormScreen(
    onSave: (apellido: String, nombre: String, horas: Int, pagoHora: Double) -> Unit
) {
    var apellido by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var horas by remember { mutableStateOf("") }
    var pago by remember { mutableStateOf("") }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Registro de Instructor",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = apellido,
                onValueChange = { apellido = it },
                label = { Text("Apellido") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = horas,
                onValueChange = { horas = it.filter { ch -> ch.isDigit() } },
                label = { Text("Horas Dictadas") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = pago,
                onValueChange = {
                    // Solo permite números y punto decimal
                    pago = it.filter { ch -> ch.isDigit() || ch == '.' }
                },
                label = { Text("Pago por Hora (S/.)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val horasInt = horas.toIntOrNull() ?: 0
                    val pagoDouble = pago.toDoubleOrNull() ?: 0.0

                    if (apellido.isNotBlank() && nombre.isNotBlank() &&
                        horasInt > 0 && pagoDouble > 0.0
                    ) {
                        onSave(apellido, nombre, horasInt, pagoDouble)
                        apellido = ""
                        nombre = ""
                        horas = ""
                        pago = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Guardar Instructor")
            }
        }
    }
}
