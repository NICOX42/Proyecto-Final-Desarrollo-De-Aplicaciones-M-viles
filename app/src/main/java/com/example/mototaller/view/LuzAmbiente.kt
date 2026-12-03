package com.example.mototaller.view

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import java.text.NumberFormat

private const val UMBRAL_POCA_LUZ = 50f

@Composable
internal fun estadoLuzAmbiente(): String {
    val context = LocalContext.current
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    var lectura by remember { mutableStateOf<Float?>(null) }
    var disponible by remember { mutableStateOf(true) }

    DisposableEffect(context, lifecycle) {
        val gestor = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val sensor = gestor.getDefaultSensor(Sensor.TYPE_LIGHT)
        val receptor = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                lectura = event.values.firstOrNull()
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
        }

        val observador = LifecycleEventObserver { _, evento ->
            when (evento) {
                Lifecycle.Event.ON_RESUME -> {
                    lectura = null
                    disponible = sensor != null &&
                        gestor.registerListener(receptor, sensor, SensorManager.SENSOR_DELAY_UI)
                }
                Lifecycle.Event.ON_PAUSE -> gestor.unregisterListener(receptor)
                else -> Unit
            }
        }

        lifecycle.addObserver(observador)
        onDispose {
            lifecycle.removeObserver(observador)
            gestor.unregisterListener(receptor)
        }
    }

    if (!disponible) return "Sensor de luz no disponible."
    val lux = lectura ?: return "Esperando lectura de luz."
    val formato = remember { NumberFormat.getNumberInstance().apply { maximumFractionDigits = 1 } }
    val medicion = formato.format(lux) + " lx"
    return if (lux < UMBRAL_POCA_LUZ) "Poca luz · " + medicion else "Luz ambiental · " + medicion
}
