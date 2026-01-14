package com.example.statesapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.statesapp.model.EstadoDataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EstadoViewModel(application: Application): AndroidViewModel(application) {

    private val estadoDataStore = EstadoDataStore(application)

    //PRIMERO: PARA CAMBIAR EL BOTÓN DE DESACTIVADO A ACTIVADO (GRIS A VERDE)
    private val _activo = MutableStateFlow<Boolean?>(null)

    val activo : StateFlow<Boolean?> = _activo

    //SEGUNDO: PARA ACTIVAR Y DESACTIVAR EL MENSAJE DE DATOS GUARDADOS
    private val _mostrarMensaje = MutableStateFlow(false)

    val mostrarMensaje: StateFlow<Boolean> = _mostrarMensaje


    //INIT: Bloque de ejecución inmediato
    init {
        cargarEstado()
    }

    //Corrutina que permite mostrar el círculo de carga
    fun cargarEstado() {
        viewModelScope.launch {
            delay(1500L)
            _activo.value = estadoDataStore.obtenerEstado().first() ?:false

        }
    }

    //Permite mostrar los cambios al cambiar: mostrar mensaje y cambio de color activo
    fun alternarEstado() {
        viewModelScope.launch {
            val nuevoValor = !(_activo.value ?: false)
            estadoDataStore.guardarEstado(nuevoValor)
            _activo.value = nuevoValor
            _mostrarMensaje.value = true

            delay(2000)
            _mostrarMensaje.value = false
        }
    }




}