package com.example.mototaller.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mototaller.data.local.IngresoMotoEntity
import com.example.mototaller.data.local.MotoTallerDatabase
import com.example.mototaller.data.local.archivoFotoIngreso
import com.example.mototaller.model.IngresoMotoModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IngresoMotoViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = MotoTallerDatabase.obtener(application).ingresoMotoDao()
    val ingresos = dao.observarIngresos()
        .map { lista -> lista.map { it.toModel() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    var ocupado by mutableStateOf(false)
        private set
    var mensaje by mutableStateOf<String?>(null)
        private set

    fun guardar(placa: String, propietario: String, telefono: String, motivo: String, fotoNombre: String?, alGuardar: () -> Unit) {
        if (placa.isBlank() || propietario.isBlank() || motivo.isBlank()) {
            mensaje = "Completa la placa, el propietario y el motivo."
            return
        }

        ejecutar("No se pudo guardar el ingreso.") {
            dao.insertar(
                IngresoMotoEntity(
                    placa = placa.trim().uppercase(Locale.ROOT),
                    propietario = propietario.trim(),
                    telefono = telefono.trim(),
                    motivo = motivo.trim(),
                    fotoNombre = fotoNombre
                )
            )
            alGuardar()
        }
    }

    fun eliminar(ingreso: IngresoMotoModel) {
        ejecutar("No se pudo eliminar el ingreso.") {
            dao.eliminar(
                IngresoMotoEntity(ingreso.id, ingreso.placa, ingreso.propietario, ingreso.telefono, ingreso.motivo)
            )
            ingreso.fotoNombre?.let { nombre ->
                withContext(Dispatchers.IO) {
                    archivoFotoIngreso(getApplication<Application>(), nombre).delete()
                }
            }
        }
    }

    private fun ejecutar(error: String, operacion: suspend () -> Unit) {
        if (ocupado) return
        ocupado = true
        mensaje = null
        viewModelScope.launch {
            try {
                operacion()
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                mensaje = error
            } finally {
                ocupado = false
            }
        }
    }
}
