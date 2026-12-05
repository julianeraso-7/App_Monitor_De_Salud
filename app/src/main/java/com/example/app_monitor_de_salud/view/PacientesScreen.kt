package com.example.app_monitor_de_salud.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.app_monitor_de_salud.model.Paciente
import com.example.app_monitor_de_salud.viewmodel.PacienteViewModel

@Composable
fun PacientesScreen(
    viewModel: PacienteViewModel,
    modifier: Modifier = Modifier
) {
    val pacientes by viewModel.pacientes.collectAsState()

    var nombre by remember { mutableStateOf("") }
    var edadTexto by remember { mutableStateOf("") }
    var observaciones by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.PersonAdd,
                contentDescription = "Pacientes",
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Gestión Local de Pacientes",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = {
                        nombre = it
                        mensajeError = null
                    },
                    label = { Text("Nombre completo") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = edadTexto,
                    onValueChange = { input ->
                        if (input.all { it.isDigit() } && input.length <= 3) {
                            edadTexto = input
                            mensajeError = null
                        }
                    },
                    label = { Text("Edad") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = observaciones,
                    onValueChange = { observaciones = it },
                    label = { Text("Observaciones / Diagnóstico") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                if (mensajeError != null) {
                    Text(
                        text = mensajeError!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Button(
                    onClick = {
                        val edad = edadTexto.toIntOrNull()
                        when {
                            nombre.isBlank() -> mensajeError = "Ingresa el nombre del paciente."
                            edad == null || edad <= 0 -> mensajeError = "Ingresa una edad válida."
                            else -> {
                                viewModel.agregarPaciente(
                                    nombre = nombre,
                                    edad = edad,
                                    observaciones = observaciones.ifBlank { "Sin observaciones" }
                                )
                                nombre = ""
                                edadTexto = ""
                                observaciones = ""
                                mensajeError = null
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Guardar Paciente")
                }
            }
        }

        Text(
            text = "Pacientes registrados (${pacientes.size})",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        if (pacientes.isEmpty()) {
            Text(
                text = "Aún no hay pacientes guardados en la base de datos local.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(items = pacientes, key = { it.id }) { paciente ->
                    PacienteCard(
                        paciente = paciente,
                        onEliminar = { viewModel.eliminarPaciente(paciente) }
                    )
                }
            }
        }
    }
}

@Composable
private fun PacienteCard(
    paciente: Paciente,
    onEliminar: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = paciente.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Edad: ${paciente.edad} años",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = paciente.observaciones,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onEliminar) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar paciente",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}