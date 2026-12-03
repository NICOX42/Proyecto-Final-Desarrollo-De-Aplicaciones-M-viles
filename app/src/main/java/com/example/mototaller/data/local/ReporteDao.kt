package com.example.mototaller.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReporteDao {
    @Query("SELECT * FROM reportes_enviados ORDER BY id DESC")
    fun observarEnvios(): Flow<List<ReporteEntity>>

    @Insert
    suspend fun insertar(reporte: ReporteEntity)
}
