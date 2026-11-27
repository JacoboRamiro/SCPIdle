package com.example.scpidle.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FormularioUiState(
    val nombre: String = "",
    val notas: String = "",
    val sonidoAlarma: Boolean = true,
    // Posición en el array "dificultades": 0 = Fácil, 1 = Normal, 2 = Difícil
    val dificultad: Int = 1
) {
    // Se calcula a partir del estado: válido si el nombre no está vacío
    val esValido: Boolean
        get() = nombre.isNotBlank()
}

class FormularioViewModel : ViewModel() {

    // Privado y mutable: solo lo cambia el ViewModel
    private val _uiState = MutableStateFlow(FormularioUiState())

    // Público y de solo lectura: la pantalla lo observa
    val uiState: StateFlow<FormularioUiState> = _uiState.asStateFlow()

    // Una función por control. Cada una copia el estado cambiando solo su campo
    fun onNombreCambiado(texto: String) {
        _uiState.update { it.copy(nombre = texto) }
    }

    fun onNotasCambiadas(texto: String) {
        _uiState.update { it.copy(notas = texto) }
    }

    fun onSonidoAlarmaCambiado(activado: Boolean) {
        _uiState.update { it.copy(sonidoAlarma = activado) }
    }

    fun onDificultadElegida(opcion: Int) {
        _uiState.update { it.copy(dificultad = opcion) }
    }
}
