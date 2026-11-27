package com.example.scpidle.ui.navigation

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.scpidle.R

// Intents implícitos para abrir otras apps. Son extensiones de Context:
// context.abrirUrl("...")

// Abre el correo con destinatario, asunto y texto ya puestos
fun Context.enviarCorreo(destinatario: String, asunto: String, texto: String) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:")
        putExtra(Intent.EXTRA_EMAIL, arrayOf(destinatario))
        putExtra(Intent.EXTRA_SUBJECT, asunto)
        putExtra(Intent.EXTRA_TEXT, texto)
    }
    abrirSeguro(intent)
}

// Abre la web en el navegador
fun Context.abrirUrl(url: String) {
    abrirSeguro(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
}

// Si no hay ninguna app que lo abra, avisa con un Toast en vez de cerrarse
private fun Context.abrirSeguro(intent: Intent) {
    try {
        startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(this, getString(R.string.intent_sin_app), Toast.LENGTH_SHORT).show()
    }
}
