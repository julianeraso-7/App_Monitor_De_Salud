package com.example.app_monitor_de_salud.viewmodel

import androidx.lifecycle.ViewModel
import com.example.app_monitor_de_salud.model.SensorData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SensorViewModel : ViewModel() {
    private val _sensorData = MutableStateFlow(SensorData())
    val sensorData: StateFlow<SensorData> = _sensorData.asStateFlow()

    fun actualizarLectura(x: Float, y: Float, z: Float) {
        _sensorData.value = SensorData(x = x, y = y, z = z)
    }
}