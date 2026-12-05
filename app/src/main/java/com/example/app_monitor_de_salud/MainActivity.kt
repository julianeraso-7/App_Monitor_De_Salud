package com.example.app_monitor_de_salud

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.app_monitor_de_salud.ui.theme.APP_Monitor_De_SaludTheme
import com.example.app_monitor_de_salud.view.MainScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APP_Monitor_De_SaludTheme {
                MainScreen()
            }
        }
    }
}