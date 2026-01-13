# MiguelApp - Aplicación Android

Aplicación Android para gestión de citas y pacientes.

## Características

- **Autenticación**: Sistema de login seguro con almacenamiento encriptado
- **Gestión de Citas**: Crear, ver y eliminar citas médicas
- **Gestión de Pacientes**: Administrar información de pacientes
- **Estadísticas**: Visualización de datos y métricas
- **Material Design 3**: UI moderna con Jetpack Compose

## Tecnologías Utilizadas

- **Kotlin**: Lenguaje de programación principal
- **Jetpack Compose**: Framework UI moderno
- **Retrofit**: Cliente HTTP para comunicación con API
- **OkHttp**: Cliente HTTP con interceptores
- **Coroutines**: Programación asíncrona
- **ViewModel & StateFlow**: Arquitectura MVVM
- **Navigation Component**: Navegación entre pantallas
- **Encrypted SharedPreferences**: Almacenamiento seguro
- **Material Design 3**: Componentes UI

## Requisitos

- Android Studio Hedgehog (2023.1.1) o superior
- JDK 17
- Android SDK 34
- Gradle 8.2

## Instalación

1. Clona o descomprime el proyecto
2. Abre el proyecto en Android Studio
3. Espera a que Gradle sincronice las dependencias
4. Conecta un dispositivo Android o inicia un emulador
5. Ejecuta la aplicación

## Estructura del Proyecto

```
app/src/main/java/com/miguelapp/android/
├── core/
│   └── security/           # AuthState, KeychainStorage
├── data/
│   ├── model/             # Modelos de datos
│   ├── network/           # API clients (Retrofit)
│   └── repository/        # Repositorios
├── presentation/
│   ├── auth/              # Pantallas de autenticación
│   ├── appointment/       # Pantallas de citas
│   ├── patient/           # Pantallas de pacientes
│   └── ui/theme/          # Tema de la aplicación
└── MainActivity.kt
```

## API Backend

La aplicación se conecta al backend en:
`https://gpt-backend.miguel-arara5.workers.dev/`

### Endpoints disponibles:
- `POST /login` - Autenticación
- `GET /appointments` - Obtener todas las citas
- `POST /appointments` - Crear nueva cita

## Configuración

Para cambiar la URL del backend, modifica la constante `BASE_URL` en:
`data/network/RetrofitClient.kt`

## Credenciales de Prueba

Configura las credenciales de prueba según tu backend.

## Build

Para compilar el APK:
```bash
./gradlew assembleDebug
```

Para compilar el APK de release:
```bash
./gradlew assembleRelease
```

## Testing

Para ejecutar tests:
```bash
./gradlew test
```

## Licencia

© 2026 Miguel Vicente Arará Luján
