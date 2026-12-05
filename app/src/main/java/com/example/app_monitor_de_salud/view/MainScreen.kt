package com.example.app_monitor_de_salud.view

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.app_monitor_de_salud.viewmodel.PacienteViewModel
import com.example.app_monitor_de_salud.viewmodel.ReportesViewModel
import com.example.app_monitor_de_salud.viewmodel.SensorViewModel

private enum class Destino(
    val ruta: String,
    val titulo: String,
    val icono: ImageVector
) {
    SENSOR("sensor", "Sensor", Icons.Default.Sensors),
    PACIENTES("pacientes", "Pacientes", Icons.Default.People),
    REPORTES("reportes", "Reportes", Icons.Default.CloudUpload)
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = backStackEntry?.destination?.route

    val sensorViewModel: SensorViewModel = viewModel()
    val pacienteViewModel: PacienteViewModel = viewModel()
    val reportesViewModel: ReportesViewModel = viewModel()

    Scaffold(
        bottomBar = {
            NavigationBar {
                Destino.entries.forEach { destino ->
                    NavigationBarItem(
                        selected = rutaActual == destino.ruta,
                        onClick = {
                            navController.navigate(destino.ruta) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = destino.icono,
                                contentDescription = destino.titulo
                            )
                        },
                        label = { Text(destino.titulo) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Destino.SENSOR.ruta,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Destino.SENSOR.ruta) {
                SensorScreen(viewModel = sensorViewModel)
            }
            composable(Destino.PACIENTES.ruta) {
                PacientesScreen(viewModel = pacienteViewModel)
            }
            composable(Destino.REPORTES.ruta) {
                ReportesScreen(viewModel = reportesViewModel)
            }
        }
    }
}