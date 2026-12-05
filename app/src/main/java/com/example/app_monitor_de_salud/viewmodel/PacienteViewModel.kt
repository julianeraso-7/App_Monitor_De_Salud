package com.example.app_monitor_de_salud.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_monitor_de_salud.data.local.AppDatabase
import com.example.app_monitor_de_salud.model.Paciente
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PacienteViewModel(application: Application) : AndroidViewModel(application) {

    private val pacienteDao = AppDatabase.getDatabase(application).pacienteDao()

    val pacientes: StateFlow<List<Paciente>> = pacienteDao.obtenerTodos()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun agregarPaciente(nombre: String, edad: Int, observaciones: String) {
        viewModelScope.launch {
            pacienteDao.insertar(
                Paciente(
                    nombre = nombre.trim(),
                    edad = edad,
                    observaciones = observaciones.trim()
                )
            )
        }
    }

    fun eliminarPaciente(paciente: Paciente) {
        viewModelScope.launch {
            pacienteDao.eliminar(paciente)
        }
    }
}
