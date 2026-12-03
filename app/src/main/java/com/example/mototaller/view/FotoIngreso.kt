package com.example.mototaller.view

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.os.Build
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.mototaller.data.local.archivoFotoIngreso
import java.io.File
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
internal fun FotoIngreso(nombre: String, descripcion: String) {
    val context = LocalContext.current
    val bitmap by produceState<Bitmap?>(null, nombre, context) {
        value = null
        value = withContext(Dispatchers.IO) {
            leerFoto(archivoFotoIngreso(context, nombre))
        }
    }

    bitmap?.let {
        Image(
            bitmap = it.asImageBitmap(),
            contentDescription = descripcion,
            modifier = Modifier.fillMaxWidth().heightIn(max = 240.dp),
            contentScale = ContentScale.Fit
        )
    } ?: Text("Vista previa de la foto no disponible.")
}

private fun leerFoto(archivo: File): Bitmap? {
    if (!archivo.isFile) return null
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        try {
            ImageDecoder.decodeBitmap(ImageDecoder.createSource(archivo)) { decoder, info, _ ->
                val mayor = maxOf(info.size.width, info.size.height)
                val muestra = ((mayor.toLong() + 1023) / 1024).toInt().coerceAtLeast(1)
                decoder.setTargetSampleSize(muestra)
                decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
            }
        } catch (_: IOException) {
            null
        }
    } else {
        val opciones = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(archivo.path, opciones)
        val mayor = maxOf(opciones.outWidth, opciones.outHeight)
        opciones.inSampleSize = Integer.highestOneBit((mayor / 512).coerceAtLeast(1))
        opciones.inJustDecodeBounds = false
        BitmapFactory.decodeFile(archivo.path, opciones)
    }
}
