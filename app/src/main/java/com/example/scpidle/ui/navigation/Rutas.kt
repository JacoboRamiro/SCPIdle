package com.example.scpidle.ui.navigation

import kotlinx.serialization.Serializable

// Las dos pestañas de la barra inferior
@Serializable
data object Skills

@Serializable
data object Vidas

// Formulario para empezar una vida nueva (se abre con el botón flotante)
@Serializable
data object Formulario

// Detalle de una entidad. Lleva el código de la entidad que hay que enseñar
@Serializable
data class Detalle(val codigo: String)

// Catálogo de componentes. Se abre desde el menú lateral
@Serializable
data object Catalogo
