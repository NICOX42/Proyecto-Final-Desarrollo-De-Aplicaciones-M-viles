package com.example.mototaller.view

import android.content.ActivityNotFoundException
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.mototaller.data.local.archivoFotoIngreso
import java.io.IOException
import java.util.UUID
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mototaller.model.IngresoMotoModel
import com.example.mototaller.viewmodel.IngresoMotoViewModel

@Composable
fun IngresoMotoView(model: IngresoMotoViewModel = viewModel()) {
    val ingresos by model.ingresos.collectAsStateWithLifecycle()
    var placa by rememberSaveable { mutableStateOf("") }
    var propietario by rememberSaveable { mutableStateOf("") }
    var telefono by rememberSaveable { mutableStateOf("") }
    var motivo by rememberSaveable { mutableStateOf("") }
    var busqueda by rememberSaveable { mutableStateOf("") }
    var porEliminar by remember { mutableStateOf<IngresoMotoModel?>(null) }

    val context = LocalContext.current
    val estadoLuz = estadoLuzAmbiente()
    var fotoNombre by rememberSaveable { mutableStateOf<String?>(null) }
    var capturaPendiente by rememberSaveable { mutableStateOf<String?>(null) }
    var mensajeFoto by rememberSaveable { mutableStateOf<String?>(null) }

    val camara = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { aceptada ->
        capturaPendiente?.let { nombre ->
            val archivo = archivoFotoIngreso(context, nombre)
            if (aceptada && archivo.length() > 0) {
                fotoNombre?.let { archivoFotoIngreso(context, it).delete() }
                fotoNombre = nombre
                mensajeFoto = null
            } else {
                archivo.delete()
                mensajeFoto = if (aceptada) "La cámara no guardó la foto." else null
            }
        }
        capturaPendiente = null
    }

    val resultados = ingresos.filter { it.placa.contains(busqueda.trim(), ignoreCase = true) }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Registrar ingreso", style = MaterialTheme.typography.headlineSmall)
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(placa, { placa = it }, Modifier.fillMaxWidth(), label = { Text("Placa") }, singleLine = true, enabled = !model.ocupado)
                OutlinedTextField(propietario, { propietario = it }, Modifier.fillMaxWidth(), label = { Text("Propietario") }, singleLine = true, enabled = !model.ocupado)
                OutlinedTextField(
                    telefono, { telefono = it }, Modifier.fillMaxWidth(), label = { Text("Teléfono (opcional)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), singleLine = true, enabled = !model.ocupado
                )
                OutlinedTextField(motivo, { motivo = it }, Modifier.fillMaxWidth(), label = { Text("Motivo del servicio") }, enabled = !model.ocupado)
                Text(estadoLuz)
                fotoNombre?.let {
                    FotoIngreso(it, "Foto del ingreso por registrar")
                    TextButton(
                        onClick = {
                            archivoFotoIngreso(context, it).delete()
                            fotoNombre = null
                        },
                        enabled = !model.ocupado && capturaPendiente == null
                    ) { Text("Quitar foto") }
                }
                TextButton(
                    onClick = {
                        val nombre = UUID.randomUUID().toString() + ".jpg"
                        val archivo = archivoFotoIngreso(context, nombre)
                        mensajeFoto = null
                        try {
                            archivo.parentFile?.mkdirs()
                            if (!archivo.createNewFile()) throw IOException("No se creó el archivo.")
                            val uri = FileProvider.getUriForFile(context, context.packageName + ".fotos", archivo)
                            capturaPendiente = nombre
                            camara.launch(uri)
                        } catch (_: ActivityNotFoundException) {
                            archivo.delete()
                            capturaPendiente = null
                            mensajeFoto = "No hay una aplicación de cámara disponible."
                        } catch (_: IOException) {
                            archivo.delete()
                            capturaPendiente = null
                            mensajeFoto = "No se pudo preparar el archivo de la foto."
                        }
                    },
                    enabled = !model.ocupado && capturaPendiente == null
                ) { Text(if (fotoNombre == null) "Tomar foto (opcional)" else "Cambiar foto") }
                mensajeFoto?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                Button(
                    onClick = {
                        model.guardar(placa, propietario, telefono, motivo, fotoNombre) {
                            fotoNombre = null
                            mensajeFoto = null
                            placa = ""
                            propietario = ""
                            telefono = ""
                            motivo = ""
                        }
                    },
                    enabled = !model.ocupado
                ) { Text("Registrar ingreso") }
                model.mensaje?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        }
        item {
            OutlinedTextField(busqueda, { busqueda = it }, Modifier.fillMaxWidth(), label = { Text("Buscar por placa") }, singleLine = true)
        }
        if (resultados.isEmpty()) {
            item { Text(if (busqueda.isBlank()) "Aún no hay ingresos." else "No hay coincidencias.") }
        }
        items(resultados, key = { it.id }) { ingreso ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(ingreso.placa, style = MaterialTheme.typography.titleMedium)
                    Text(ingreso.propietario)
                    if (ingreso.telefono.isNotBlank()) Text(ingreso.telefono)
                    Text(ingreso.motivo)
                    ingreso.fotoNombre?.let { FotoIngreso(it, "Foto de la moto " + ingreso.placa) }
                    TextButton(onClick = { porEliminar = ingreso }, enabled = !model.ocupado) { Text("Eliminar") }
                }
            }
        }
    }

    porEliminar?.let { ingreso ->
        AlertDialog(
            onDismissRequest = { porEliminar = null },
            title = { Text("Eliminar ingreso") },
            text = { Text("¿Eliminar el ingreso de la moto ${ingreso.placa}?") },
            confirmButton = {
                TextButton(onClick = {
                    model.eliminar(ingreso)
                    porEliminar = null
                }) { Text("Eliminar") }
            },
            dismissButton = { TextButton(onClick = { porEliminar = null }) { Text("Cancelar") } }
        )
    }
}
