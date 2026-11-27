package com.example.scpidle.data.model

// Partida terminada del historial. Se pinta con FilaVida
// fecha va como String porque de momento solo se muestra, no se calcula
data class Vida(
    val numero: Int,
    val fecha: String,
    val turnos: Int,
    val entidad: String,
    val causa: String
)