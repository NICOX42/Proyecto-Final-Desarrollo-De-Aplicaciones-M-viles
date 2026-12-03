package com.example.mototaller.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface IngresoMotoDao {
    @Query("SELECT * FROM ingresos ORDER BY id DESC")
    fun observarIngresos(): Flow<List<IngresoMotoEntity>>

    @Insert
    suspend fun insertar(ingreso: IngresoMotoEntity)

    @Delete
    suspend fun eliminar(ingreso: IngresoMotoEntity)
}
