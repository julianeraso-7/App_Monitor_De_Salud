package com.example.app_monitor_de_salud.model

import kotlin.math.sqrt

data class SensorData(
    val x: Float = 0f,
    val y: Float = 0f,
    val z: Float = 0f
) {
    val magnitud: Float
        get() = sqrt(x * x + y * y + z * z)

    val estadoActividad: String
        get() = when {
            magnitud < 10.5f -> "En reposo"
            magnitud < 14.0f -> "Movimiento moderado"
            else -> "Movimiento intenso"
        }
}