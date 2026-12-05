package com.example.app_monitor_de_salud.model

data class Reporte(
    val userId: Int = 1,
    val id: Int = 0,
    val title: String,
    val body: String
)