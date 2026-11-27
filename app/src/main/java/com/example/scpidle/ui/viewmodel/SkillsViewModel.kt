package com.example.scpidle.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.scpidle.data.DatosEjemplo
import com.example.scpidle.data.model.Skill
import com.example.scpidle.data.model.Vida
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class SkillsUiState(
    val skills: List<Skill> = emptyList(),
    val vidas: List<Vida> = emptyList(),
    val textoBusqueda: String = ""
) {
    // Las listas filtradas se calculan, así no se pierde la lista completa
    val skillsFiltradas: List<Skill>
        get() = if (textoBusqueda.isBlank()) {
            skills
        } else {
            skills.filter { skill -> skill.nombre.contains(textoBusqueda, ignoreCase = true) }
        }

    // En las vidas se busca por entidad o por causa
    val vidasFiltradas: List<Vida>
        get() = if (textoBusqueda.isBlank()) {
            vidas
        } else {
            vidas.filter { vida ->
                vida.entidad.contains(textoBusqueda, ignoreCase = true) ||
                    vida.causa.contains(textoBusqueda, ignoreCase = true)
            }
        }
}

class SkillsViewModel : ViewModel() {

    // Privado y mutable: solo lo cambia el ViewModel
    private val _uiState = MutableStateFlow(SkillsUiState())

    // Público y de solo lectura: la pantalla lo observa
    val uiState: StateFlow<SkillsUiState> = _uiState.asStateFlow()

    init {
        _uiState.update { estado ->
            estado.copy(skills = DatosEjemplo.skills, vidas = DatosEjemplo.vidas)
        }
    }

    fun onBusquedaCambiada(texto: String) {
        _uiState.update { estado -> estado.copy(textoBusqueda = texto) }
    }

    // Al pulsar una skill sube un nivel. Se crea una lista nueva con copy()
    fun onSkillPulsada(nombre: String) {
        _uiState.update { estado ->
            estado.copy(
                skills = estado.skills.map { skill ->
                    if (skill.nombre == nombre) skill.copy(nivel = skill.nivel + 1) else skill
                }
            )
        }
    }
}
