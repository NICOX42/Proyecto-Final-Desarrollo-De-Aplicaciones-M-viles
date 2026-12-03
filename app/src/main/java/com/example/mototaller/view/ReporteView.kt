package com.example.mototaller.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mototaller.viewmodel.ReporteEstado
import com.example.mototaller.viewmodel.ReporteViewModel

@Composable
fun ReporteView(model: ReporteViewModel = viewModel()) {
    var titulo by rememberSaveable { mutableStateOf("") }
    var descripcion by rememberSaveable { mutableStateOf("") }
    val cargando = model.estado == ReporteEstado.Cargando

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Reportes", style = MaterialTheme.typography.headlineSmall)
                Text("Servicio de prueba. Usa datos ficticios. Los envíos se simulan.")
                Button(onClick = model::consultar, enabled = !cargando) { Text("Consultar reportes") }
                OutlinedTextField(titulo, { titulo = it }, Modifier.fillMaxWidth(), label = { Text("Título") }, singleLine = true, enabled = !cargando)
                OutlinedTextField(descripcion, { descripcion = it }, Modifier.fillMaxWidth(), label = { Text("Descripción") }, enabled = !cargando)
                Button(
                    onClick = {
                        model.enviar(titulo, descripcion) {
                            titulo = ""
                            descripcion = ""
                        }
                    },
                    enabled = !cargando
                ) { Text("Enviar reporte") }

                when (val estado = model.estado) {
                    ReporteEstado.Inicial -> Unit
                    ReporteEstado.Cargando -> Text("Cargando…")
                    is ReporteEstado.Exito -> Text(estado.mensaje)
                    is ReporteEstado.Error -> Text(estado.mensaje, color = MaterialTheme.colorScheme.error)
                }
            }
        }

        model.ultimoEnvio?.let { reporte ->
            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Último envío de prueba", style = MaterialTheme.typography.labelLarge)
                        Text(reporte.title, style = MaterialTheme.typography.titleMedium)
                        Text(reporte.body)
                    }
                }
            }
        }

        items(model.reportes) { reporte ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(reporte.title, style = MaterialTheme.typography.titleMedium)
                    Text(reporte.body)
                }
            }
        }
    }
}
