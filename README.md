# Moto Taller NSA

Hicimos una app Android para registrar las motos que llegan a un taller. Fue nuestro proyecto final de Desarrollo de Aplicaciones Móviles. La desarrollamos en Kotlin con Jetpack Compose y Material 3, y organizamos el código con MVVM.

## Pantallas

- **Ingresos.** Cada registro guarda la placa, el propietario, el motivo del servicio y, de forma opcional, el teléfono y una foto. Los datos quedan guardados en Room. Desde la misma pantalla se pueden buscar por placa y eliminar.
- **Sensores.** La app muestra los tres ejes del acelerómetro y la luz ambiental en lux. También usamos el sensor de luz en el formulario de ingreso. Por debajo de 50 lx aparece el aviso «Poca luz».
- **Reportes.** Usamos Retrofit para consultar hasta cinco ejemplos de JSONPlaceholder y simular el envío de reportes. Los envíos aceptados se guardan en un historial local.

## Capturas de la app

| Ingresos | Sensores | Reportes |
| --- | --- | --- |
| ![Formulario de ingreso y lectura de luz](docs/capturas/ingresos-original.jpg) | ![Acelerómetro y luz ambiental](docs/capturas/sensores-luz-ambiental.jpg) | ![Formulario e historial de reportes](docs/capturas/reportes-historial.jpg) |
| ![Ingreso guardado con foto](docs/capturas/ingreso-con-foto-original.jpg) | ![Lectura con poca luz](docs/capturas/sensores-poca-luz.jpg) | ![Ejemplos consultados en la API](docs/capturas/reportes-api.jpg) |

## Arquitectura

```mermaid
flowchart LR
    A["Vistas Compose"] --> B["ViewModels"]
    B --> C["DAO de Room"]
    B --> D["API Retrofit"]
    E["SensorManager"] --> A
```

## Integrantes

- Alan Palacio Serna ([@alanpalacio0512](https://github.com/alanpalacio0512))
- Sebastian Pelaez Chica ([@SebasPelC](https://github.com/SebasPelC))
- Nicolás Cardona Ramirez ([@NICOX42](https://github.com/NICOX42))
## Pruebas en el celular

Probamos el registro y la búsqueda por placa, y comprobamos que el ingreso seguía disponible después de cerrar y volver a abrir la app. Las capturas muestran un ingreso guardado con foto, las lecturas de los sensores con dos niveles de luz y la pantalla de reportes con el historial y los ejemplos de la API.

El proyecto se abre en Android Studio con el SDK 37 y funciona desde Android 7.0 (API 24).
