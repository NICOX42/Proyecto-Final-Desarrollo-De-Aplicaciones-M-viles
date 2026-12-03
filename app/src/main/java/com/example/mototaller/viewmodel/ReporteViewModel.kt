package com.example.mototaller.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mototaller.data.local.MotoTallerDatabase
import com.example.mototaller.data.local.ReporteEntity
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

class ReporteViewModel(application: Application) : AndroidViewModel(application) {
    private val reporteDao = MotoTallerDatabase.obtener(application).reporteDao()
    val historial = reporteDao.observarEnvios()
    var estado by mutableStateOf<ReporteEstado>(ReporteEstado.Inicial)
        private set
    var reportes by mutableStateOf<List<ReporteModel>>(emptyList())
        private set

    fun consultar() = solicitar {
        reportes = ReporteApi.instancia.consultar().take(5)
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
            try {
                reporteDao.insertar(ReporteEntity(titulo = respuesta.title, descripcion = respuesta.body))
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                throw ErrorAlGuardarReporte()
            }
            alEnviar()
            "Envío de prueba aceptado. ID ${respuesta.id ?: "sin asignar"}."
        }
    }

    private class ErrorAlGuardarReporte : Exception()

    private fun solicitar(operacion: suspend () -> String) {
        if (estado == ReporteEstado.Cargando) return
        estado = ReporteEstado.Cargando
        viewModelScope.launch {
            try {
                estado = ReporteEstado.Exito(operacion())
            } catch (e: CancellationException) {
                throw e
            } catch (_: ErrorAlGuardarReporte) {
                estado = ReporteEstado.Error("La API respondió, pero el reporte no se guardó en este dispositivo.")
            } catch (_: Exception) {
                estado = ReporteEstado.Error("La solicitud falló. Revisa la conexión e inténtalo de nuevo.")
            }
        }
    }
}
