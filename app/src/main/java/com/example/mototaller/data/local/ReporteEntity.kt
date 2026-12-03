package com.example.mototaller.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reportes_enviados")
data class ReporteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titulo: String,
    val descripcion: String
)
