package com.example.mototaller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.mototaller.model.SensorModel

class SensorViewModel : ViewModel() {
    var lectura by mutableStateOf<SensorModel?>(null)
        private set
    var mensaje by mutableStateOf<String?>(null)
        private set

    fun actualizar(x: Float, y: Float, z: Float) {
        lectura = SensorModel(x, y, z)
        mensaje = null
    }

    fun sinSensor() {
        lectura = null
        mensaje = "Acelerómetro no disponible."
    }
}
