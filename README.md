# Moto Taller NSA

Proyecto final de Desarrollo de Aplicaciones Móviles. App Android en Kotlin, Jetpack Compose, Material 3 y MVVM.

## Abrir el proyecto

Abre la carpeta MotoTaller en Android Studio, selecciona el JDK incluido con Android Studio para Gradle y sincroniza. El proyecto usa el SDK 37 y requiere Android 7.0 (API 24) o superior para ejecutarse.

## Pantallas

- **Ingresos** — registra una moto con placa, propietario, teléfono opcional y motivo. Los ingresos se guardan en Room, se consultan por placa y se pueden eliminar. Cada ingreso admite una foto opcional tomada con la cámara.
- **Sensores** — muestra X, Y y Z del acelerómetro en m/s² y la luz ambiental en lux. Prueba girando el teléfono y cambiando de pestaña.
- **Reportes** — consulta y envía reportes de prueba con Retrofit. JSONPlaceholder simula el envío. Usa datos ficticios al enviar.

## Capturas de la app

| Ingresos | Sensores | Reportes |
| --- | --- | --- |
| ![Formulario de ingreso y aviso de poca luz](docs/capturas/ingresos-original.jpg) | ![Acelerómetro y luz ambiental](docs/capturas/sensores-luz-ambiental.jpg) | ![Formulario e historial de reportes](docs/capturas/reportes-historial.jpg) |
| ![Ingreso guardado con foto](docs/capturas/ingreso-con-foto-original.jpg) | ![Lectura con poca luz](docs/capturas/sensores-poca-luz.jpg) | ![Ejemplos consultados en la API](docs/capturas/reportes-api.jpg) |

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

Pendiente incluir los códigos estudiantiles.

## Verificación del acelerómetro

Revisión asignada a Alan Palacio Serna. Nico confirmó que la app muestra X, Y y Z en el teléfono. Para repetir la prueba, abre Sensores, apoya el celular boca arriba y luego inclínalo hacia un costado y hacia delante. Comprueba que las lecturas cambien al moverlo y vuelve a abrir la pestaña para verificar que se reanudan.

## Verificación de reportes

Revisión asignada a Sebastian Pelaez Chica. Con conexión, consulta los reportes y envía uno con un título y un detalle ficticios. El envío es simulado por JSONPlaceholder. Tras el éxito, el formulario se limpia y el envío se guarda en el historial local, que persiste al cerrar la app. La consulta muestra hasta cinco ejemplos de la API. Como prueba pendiente, desactiva la conexión, vuelve a consultar y verifica que la pantalla muestre un error. Reactiva la conexión y comprueba que la consulta se pueda repetir.

## Verificación de ingresos

Nico probó en el teléfono el formulario, la búsqueda por placa y la persistencia de los registros después de cerrar la app. Para repetir la prueba, registra un ingreso con una placa ficticia, cierra la aplicación, vuelve a abrirla y busca la misma placa en Ingresos.

## Verificación de foto y luz ambiental

En Ingresos, tapa el sensor de luz del teléfono y observa la lectura en lux. Por debajo de 50 lx aparece «Poca luz». Este valor es un umbral orientativo para la foto. Si el teléfono carece de ese sensor, todavía se puede tomar la foto y registrar el ingreso.

Toma una foto, verifica la vista previa y guarda el ingreso. Cierra y abre la app, busca la placa y comprueba que la foto siga asociada. Prueba también cancelar la cámara y quitar una foto antes de guardar. Los ingresos registrados antes de esta versión admiten una foto vacía.
