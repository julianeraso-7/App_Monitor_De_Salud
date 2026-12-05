package com.example.app_monitor_de_salud.data.remote

import com.example.app_monitor_de_salud.model.Reporte
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("posts")
    suspend fun obtenerReportes(): List<Reporte>

    @POST("posts")
    suspend fun crearReporte(@Body reporte: Reporte): Reporte
}