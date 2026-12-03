package com.example.mototaller.view

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mototaller.viewmodel.SensorViewModel
import java.text.NumberFormat

@Composable
fun SensorView(model: SensorViewModel = viewModel()) {
    val context = LocalContext.current
    val lifecycle = LocalLifecycleOwner.current.lifecycle

    DisposableEffect(context, lifecycle, model) {
        val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val sensor = manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                model.actualizar(event.values[0], event.values[1], event.values[2])
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
        }

        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> {
                    if (sensor == null || !manager.registerListener(listener, sensor, SensorManager.SENSOR_DELAY_UI)) {
                        model.sinSensor()
                    }
                }
                Lifecycle.Event.ON_PAUSE -> manager.unregisterListener(listener)
                else -> Unit
            }
        }

        lifecycle.addObserver(observer)
        onDispose {
            lifecycle.removeObserver(observer)
            manager.unregisterListener(listener)
        }
    }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Acelerómetro", style = MaterialTheme.typography.headlineSmall)
        val lectura = model.lectura
        if (lectura == null) {
            Text(model.mensaje ?: "Esperando lecturas…")
        } else {
            val formato = NumberFormat.getNumberInstance().apply { maximumFractionDigits = 2 }
            Text("X · ${formato.format(lectura.x)} m/s²")
            Text("Y · ${formato.format(lectura.y)} m/s²")
            Text("Z · ${formato.format(lectura.z)} m/s²")
        }
        Text("Luz ambiental", style = MaterialTheme.typography.headlineSmall)
        Text(estadoLuzAmbiente())
    }
}
