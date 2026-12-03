package com.example.mototaller.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [IngresoMotoEntity::class, ReporteEntity::class], version = 2, exportSchema = false)
abstract class MotoTallerDatabase : RoomDatabase() {
    abstract fun ingresoMotoDao(): IngresoMotoDao
    abstract fun reporteDao(): ReporteDao

    companion object {
        @Volatile private var instancia: MotoTallerDatabase? = null

        private val migracion1a2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE reportes_enviados (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        titulo TEXT NOT NULL,
                        descripcion TEXT NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        fun obtener(context: Context): MotoTallerDatabase = instancia ?: synchronized(this) {
            instancia ?: Room.databaseBuilder(
                context.applicationContext,
                MotoTallerDatabase::class.java,
                "moto_taller.db"
            ).addMigrations(migracion1a2).build().also { instancia = it }
        }
    }
}
