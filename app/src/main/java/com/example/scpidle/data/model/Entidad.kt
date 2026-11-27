package com.example.scpidle.data.model

// Ficha de un SCP. Se muestra en ExpedientePage
data class Entidad(
    val codigo: String,
    val nombre: String,
    val clase: String,
    val descripcion: String,
    val contencion: String,
    val autor: String,
    val enlace: String
)
