package com.example.scpidle.data.model

// Habilidad del jugador. Se pinta con TarjetaSkill y FilaSkill
data class Skill(
    val nombre: String,
    val nivel: Int,
    val experiencia: Int,
    // experiencia / experienciaSiguienteNivel = progreso de la barra (de 0 a 1)
    val experienciaSiguienteNivel: Int
)