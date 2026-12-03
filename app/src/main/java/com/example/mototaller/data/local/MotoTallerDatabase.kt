package com.example.mototaller.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [IngresoMotoEntity::class], version = 1, exportSchema = false)
abstract class MotoTallerDatabase : RoomDatabase() {
    abstract fun ingresoMotoDao(): IngresoMotoDao

    companion object {
        @Volatile private var instancia: MotoTallerDatabase? = null

        fun obtener(context: Context): MotoTallerDatabase = instancia ?: synchronized(this) {
            instancia ?: Room.databaseBuilder(
                context.applicationContext,
                MotoTallerDatabase::class.java,
                "moto_taller.db"
            ).build().also { instancia = it }
        }
    }
}
