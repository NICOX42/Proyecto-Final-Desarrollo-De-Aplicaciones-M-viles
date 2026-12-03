package com.example.mototaller.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.mototaller.model.IngresoMotoModel

@Entity(tableName = "ingresos")
data class IngresoMotoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val placa: String,
    val propietario: String,
    val telefono: String,
    val motivo: String,
    val fotoNombre: String? = null
) {
    fun toModel() = IngresoMotoModel(id, placa, propietario, telefono, motivo, fotoNombre)
}
