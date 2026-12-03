package com.example.mototaller.model

data class IngresoMotoModel(
    val id: Int = 0,
    val placa: String,
    val propietario: String,
    val telefono: String,
    val motivo: String,
    val fotoNombre: String? = null
)
