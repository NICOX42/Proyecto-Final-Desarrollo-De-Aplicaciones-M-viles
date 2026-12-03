# MotoTaller

Proyecto final de Desarrollo de Aplicaciones Móviles. App Android en Kotlin, Jetpack Compose, Material 3 y MVVM.

## Abrir el proyecto

Abre la carpeta MotoTaller en Android Studio, selecciona el JDK incluido con Android Studio para Gradle y sincroniza. El proyecto usa el SDK 37 y requiere Android 7.0 (API 24) o superior para ejecutarse.

## Pantallas

- **Ingresos** — registra una moto con placa, propietario, teléfono opcional y motivo. Los ingresos se guardan en Room, se consultan por placa y se pueden eliminar.
- **Sensores** — muestra X, Y y Z del acelerómetro en m/s². Prueba girando el teléfono y cambiando de pestaña.
- **Reportes** — consulta y envía reportes de prueba con Retrofit. JSONPlaceholder simula el envío. Usa datos ficticios al enviar.

## Arquitectura

```mermaid
flowchart LR
    A["Vistas Compose"] --> B["ViewModels"]
    B --> C["DAO de Room"]
    B --> D["API Retrofit"]
    E["SensorManager"] --> A
```

## Entrega del equipo

Completar los nombres y códigos de los integrantes, añadir capturas de las tres pestañas y publicar el proyecto en el repositorio público con el historial de commits solicitado.
