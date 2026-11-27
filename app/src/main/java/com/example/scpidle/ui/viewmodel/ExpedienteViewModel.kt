package com.example.scpidle.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.scpidle.data.DatosEjemplo
import com.example.scpidle.data.model.Entidad
import androidx.navigation.toRoute
import com.example.scpidle.ui.navigation.Detalle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ExpedienteUiState(
    val codigo: String? = null,
    val entidad: Entidad? = null
)

class ExpedienteViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {

    // El código que llegó en la ruta
    private val codigo: String = savedStateHandle.toRoute<Detalle>().codigo

    // Privado y mutable: solo lo cambia el ViewModel
    private val _uiState = MutableStateFlow(ExpedienteUiState(codigo = codigo))

    // Público y de solo lectura: la pantalla lo observa
    val uiState: StateFlow<ExpedienteUiState> = _uiState.asStateFlow()

    init {
        // De momento solo hay una entidad: takeIf devuelve null si el código no coincide
        val entidad = DatosEjemplo.entidad.takeIf { it.codigo == codigo }
        _uiState.update { estado -> estado.copy(entidad = entidad) }
    }
}
