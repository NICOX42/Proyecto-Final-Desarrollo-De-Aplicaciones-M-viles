package com.example.mototaller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mototaller.data.remote.ReporteApi
import com.example.mototaller.model.ReporteModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

sealed interface ReporteEstado {
    data object Inicial : ReporteEstado
    data object Cargando : ReporteEstado
    data class Exito(val mensaje: String) : ReporteEstado
    data class Error(val mensaje: String) : ReporteEstado
}

class ReporteViewModel : ViewModel() {
    var estado by mutableStateOf<ReporteEstado>(ReporteEstado.Inicial)
        private set
    var reportes by mutableStateOf<List<ReporteModel>>(emptyList())
        private set

    var ultimoEnvio by mutableStateOf<ReporteModel?>(null)
        private set

    fun consultar() = solicitar {
        reportes = ReporteApi.instancia.consultar()
        "Consulta completada."
    }

    fun enviar(titulo: String, descripcion: String, alEnviar: () -> Unit) {
        if (estado == ReporteEstado.Cargando) return
        if (titulo.isBlank() || descripcion.isBlank()) {
            estado = ReporteEstado.Error("Completa el título y la descripción.")
            return
        }
        solicitar {
            val respuesta = ReporteApi.instancia.enviar(
                ReporteModel(title = titulo.trim(), body = descripcion.trim())
            )
            ultimoEnvio = respuesta
            alEnviar()
            "Envío de prueba aceptado. ID ${respuesta.id ?: "sin asignar"}."
        }
    }

    private fun solicitar(operacion: suspend () -> String) {
        if (estado == ReporteEstado.Cargando) return
        estado = ReporteEstado.Cargando
        viewModelScope.launch {
            try {
                estado = ReporteEstado.Exito(operacion())
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                estado = ReporteEstado.Error("La solicitud falló. Revisa la conexión e inténtalo de nuevo.")
            }
        }
    }
}
