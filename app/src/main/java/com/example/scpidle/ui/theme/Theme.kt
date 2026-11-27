package com.example.scpidle.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
private val EsquemaOscuro = darkColorScheme(
    // lo más destacado (botón principal, FAB)
    primary = Color(0xFFE53935),
    onPrimary = Color(0xFFFFFFFF),
    // versión suave para superficies grandes
    primaryContainer = Color(0xFF5C1B1B),
    onPrimaryContainer = Color(0xFFFFDAD6),
    // elementos de apoyo
    secondary = Color(0xFF8E8E96),
    onSecondary = Color(0xFF0F0F10),
    secondaryContainer = Color(0xFF3A2326),
    onSecondaryContainer = Color(0xFFFFDAD6),
    // fondos neutros y su texto
    background = Color(0xFF0F0F10),
    onBackground = Color(0xFFE8E8EA),
    surface = Color(0xFF0F0F10),
    onSurface = Color(0xFFE8E8EA),
    surfaceVariant = Color(0xFF1F1F23),
    onSurfaceVariant = Color(0xFFA6A6AD),
    // zonas sutilmente distintas, texto secundario
    surfaceContainer = Color(0xFF17171A),
    surfaceContainerHighest = Color(0xFF1F1F24),
    // bordes y separadores
    outline = Color(0xFF3D3D44)
)
private val EsquemaClaro = lightColorScheme(
    primary = Color(0xFFB71C1C),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFDAD6),
    onPrimaryContainer = Color(0xFF410002),
    secondary = Color(0xFF5D5D66),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFF3DDDF),
    onSecondaryContainer = Color(0xFF2C1517),
    background = Color(0xFFFAFAFB),
    onBackground = Color(0xFF1A1A1D),
    surface = Color(0xFFFAFAFB),
    onSurface = Color(0xFF1A1A1D),
    surfaceVariant = Color(0xFFE6E6EA),
    onSurfaceVariant = Color(0xFF46464D),
    surfaceContainer = Color(0xFFF0F0F3),
    surfaceContainerHighest = Color(0xFFE4E4E8),
    outline = Color(0xFF77777F)
)

@Composable
fun SCPIdleTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    // if como expresión: devuelve una paleta u otra
    val colorScheme = if (darkTheme) EsquemaOscuro else EsquemaClaro
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
