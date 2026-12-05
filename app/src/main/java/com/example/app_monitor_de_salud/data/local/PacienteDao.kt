package com.example.app_monitor_de_salud.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.app_monitor_de_salud.model.Paciente
import kotlinx.coroutines.flow.Flow

@Dao
interface PacienteDao {
    @Query("SELECT * FROM pacientes ORDER BY id DESC")
    fun obtenerTodos(): Flow<List<Paciente>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(paciente: Paciente)

    @Delete
    suspend fun eliminar(paciente: Paciente)
}
