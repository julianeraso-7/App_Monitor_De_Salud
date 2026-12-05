package com.example.app_monitor_de_salud.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_monitor_de_salud.data.remote.RetrofitClient
import com.example.app_monitor_de_salud.model.Reporte
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ReportesUiState {
    data object Cargando : ReportesUiState
    data class Exito(
        val reportes: List<Reporte>,
        val mensajeEnvio: String? = null
    ) : ReportesUiState
    data class Error(val mensaje: String) : ReportesUiState
}

class ReportesViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<ReportesUiState>(ReportesUiState.Cargando)
    val uiState: StateFlow<ReportesUiState> = _uiState.asStateFlow()

    private val _enviando = MutableStateFlow(false)
    val enviando: StateFlow<Boolean> = _enviando.asStateFlow()

    init {
        cargarReportes()
    }

    fun cargarReportes() {
        viewModelScope.launch {
            _uiState.value = ReportesUiState.Cargando
            try {
                val lista = RetrofitClient.apiService.obtenerReportes()
                _uiState.value = ReportesUiState.Exito(reportes = lista.take(20))
            } catch (e: Exception) {
                _uiState.value = ReportesUiState.Error(
                    mensaje = "No se pudieron cargar los reportes: ${e.localizedMessage ?: "Error de red"}"
                )
            }
        }
    }

    fun enviarReporte(titulo: String, descripcion: String) {
        viewModelScope.launch {
            val listaActual = (_uiState.value as? ReportesUiState.Exito)?.reportes ?: emptyList()
            _enviando.value = true
            try {
                val nuevo = Reporte(
                    userId = 1,
                    title = titulo.trim(),
                    body = descripcion.trim()
                )
                val respuesta = RetrofitClient.apiService.crearReporte(nuevo)
                _uiState.value = ReportesUiState.Exito(
                    reportes = listOf(respuesta) + listaActual,
                    mensajeEnvio = "Reporte #${respuesta.id} enviado correctamente (POST 201)"
                )
            } catch (e: Exception) {
                _uiState.value = ReportesUiState.Error(
                    mensaje = "Error al enviar el reporte: ${e.localizedMessage ?: "Error de red"}"
                )
            } finally {
                _enviando.value = false
            }
        }
    }
}