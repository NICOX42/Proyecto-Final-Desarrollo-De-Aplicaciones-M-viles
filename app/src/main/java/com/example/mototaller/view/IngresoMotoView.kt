package com.example.mototaller.view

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
                Button(
                    onClick = {
                        model.guardar(placa, propietario, telefono, motivo) {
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
