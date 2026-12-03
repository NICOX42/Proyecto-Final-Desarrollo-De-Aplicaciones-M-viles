package com.example.mototaller.data.local

import android.content.Context
import java.io.File

internal fun archivoFotoIngreso(context: Context, nombre: String): File =
    File(File(context.filesDir, "fotos_ingreso"), nombre)
