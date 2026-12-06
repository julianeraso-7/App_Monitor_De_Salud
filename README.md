# APP Monitor de Salud

Aplicación Android nativa desarrollada en **Kotlin** con **Jetpack Compose** y arquitectura **MVVM**, diseñada para el monitoreo físico en tiempo real mediante sensores, la gestión local de pacientes y el envío/consulta de reportes clínicos a través de una API REST.

## Características principales

La aplicación utiliza navegación inferior de **Material 3** (`Scaffold` + `NavigationBar` + `NavHost`) dividida en tres módulos:

1. **Monitoreo Físico (Acelerómetro):**
    - Lectura en tiempo real de los ejes `X`, `Y` y `Z` con `SensorManager`.
    - Cálculo de magnitud total y clasificación automática de actividad (*En reposo*, *Movimiento moderado*, *Movimiento intenso*).
    - Gestión segura del ciclo de vida con `DisposableEffect` y `LifecycleEventObserver` para liberar el sensor al cambiar de pestaña o minimizar la aplicación.

2. **Gestión Local de Pacientes (Room Database):**
    - Persistencia local en SQLite mediante `@Entity`, `@Dao` y `@Database` en patrón Singleton.
    - Formulario validado para registrar pacientes (nombre, edad y observaciones).
    - Listado reactivo con `Flow` y `StateFlow` en `LazyColumn`, con soporte para eliminación inmediata de registros.

3. **Reportes en Red (Retrofit + Corrutinas):**
    - Consumo de API REST (`https://jsonplaceholder.typicode.com/`) mediante peticiones `@GET` y `@POST` asíncronas con `viewModelScope`.
    - Manejo explícito de estados de interfaz con `sealed interface` (`Cargando`, `Exito`, `Error`) y opción de reintento.

## Arquitectura del proyecto (MVVM)

```text
com.example.app_monitor_de_salud
├── data
│   ├── local          # PacienteDao.kt, AppDatabase.kt (Room)
│   └── remote         # ApiService.kt, RetrofitClient.kt (Retrofit)
├── model              # SensorData.kt, Paciente.kt, Reporte.kt
├── view               # MainScreen.kt, SensorScreen.kt, PacientesScreen.kt, ReportesScreen.kt
├── viewmodel          # SensorViewModel.kt, PacienteViewModel.kt, ReportesViewModel.kt
└── MainActivity.kt    # Punto de entrada con Material 3 Theme
```

## Tecnologías y librerías

| Categoría | Tecnología / Versión |
| :--- | :--- |
| Lenguaje | Kotlin `2.2.10` |
| Interfaz | Jetpack Compose + Material 3 + Material Icons Extended |
| Navegación | Navigation Compose `2.8.9` |
| Persistencia Local | Room `2.7.1` + KSP `2.2.10-2.0.2` |
| Red | Retrofit `2.11.0` + Gson Converter |
| Concurrencia | Kotlin Coroutines + StateFlow / Flow |
| SDK | `minSdk 26` / `targetSdk 37` |

## Instalación y ejecución

1. Clona el repositorio:
   ```bash
   git clone [https://github.com/julianeraso-7/APP_Monitor_De_Salud.git](https://github.com/julianeraso-7/APP_Monitor_De_Salud.git)
   ```
2. Ábrelo en **Android Studio** y espera a que finalice la sincronización de Gradle.
3. Ejecuta la configuración `app` en un emulador o dispositivo físico con Android 8.0 (API 26) o superior.
    - *Nota para pruebas en emulador:* puedes simular el movimiento del acelerómetro desde *Extended Controls (`...`) → Virtual sensors*.

## Autor

* **Julián Eraso** — Proyecto Integrador de Desarrollo Móvil