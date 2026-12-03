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

- Alan Palacio Serna ([@alanpalacio0512](https://github.com/alanpalacio0512))
- Sebastian Pelaez Chica ([@SebasPelC](https://github.com/SebasPelC))
- Nicolás Cardona Ramirez ([@NICOX42](https://github.com/NICOX42))

Pendiente incluir los códigos estudiantiles, las capturas del teléfono de las tres pestañas y publicar el repositorio.

## Verificación del acelerómetro

Revisión asignada a Alan Palacio Serna. Nico confirmó que la app muestra X, Y y Z en el teléfono. Para repetir la prueba, abre Sensores, apoya el celular boca arriba y luego inclínalo hacia un costado y hacia delante. Comprueba que las lecturas cambien al moverlo y vuelve a abrir la pestaña para verificar que se reanudan.

## Verificación de reportes

Revisión asignada a Sebastian Pelaez Chica. Con conexión, consulta los reportes y envía uno con un título y un detalle ficticios. El envío es simulado por JSONPlaceholder. Tras el éxito, el formulario se limpia y el envío se guarda en el historial local, que persiste al cerrar la app. La consulta muestra hasta cinco ejemplos de la API. Como prueba pendiente, desactiva la conexión, vuelve a consultar y verifica que la pantalla muestre un error. Reactiva la conexión y comprueba que la consulta se pueda repetir.

## Verificación de ingresos

Nico probó en el teléfono el formulario, la búsqueda por placa y la persistencia de los registros después de cerrar la app. Para repetir la prueba, registra un ingreso con una placa ficticia, cierra la aplicación, vuelve a abrirla y busca la misma placa en Ingresos.
