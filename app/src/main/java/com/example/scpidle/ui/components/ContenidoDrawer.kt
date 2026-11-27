package com.example.scpidle.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scpidle.R
import com.example.scpidle.ui.theme.SCPIdleTheme

@Composable
fun ContenidoDrawer(
    enSkills: Boolean,
    enVidas: Boolean,
    onIrASkills: () -> Unit,
    onIrAVidas: () -> Unit,
    onNuevaVida: () -> Unit,
    onCatalogo: () -> Unit,
    modifier: Modifier = Modifier
) {
    ModalDrawerSheet(modifier = modifier) {
        // Título arriba del menú, con margen para que no toque los bordes
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )
        // Línea fina que separa el título de las opciones
        HorizontalDivider()

        NavigationDrawerItem(
            label = { Text(stringResource(R.string.nav_habilidades)) },
            // null porque el texto de al lado ya dice qué es (accesibilidad)
            icon = { Icon(Icons.Default.Star, contentDescription = null) },
            selected = enSkills, // resaltada si es la pantalla actual
            onClick = onIrASkills,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
        NavigationDrawerItem(
            label = { Text(stringResource(R.string.nav_vidas)) },
            icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
            selected = enVidas,
            onClick = onIrAVidas,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
        NavigationDrawerItem(
            label = { Text(stringResource(R.string.accion_nueva_vida)) },
            icon = { Icon(Icons.Default.Add, contentDescription = null) },
            // Nunca sale marcada: el menú solo se abre desde las pestañas
            selected = false,
            onClick = onNuevaVida,
            modifier = Modifier.padding(horizontal = 12.dp)
        )

        // Otro separador: lo de abajo no es parte del juego.
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        NavigationDrawerItem(
            label = { Text(stringResource(R.string.nav_catalogo)) },
            icon = { Icon(Icons.Default.Info, contentDescription = null) },
            // Tampoco sale marcada nunca (se abre encima, con flecha de volver)
            selected = false,
            onClick = onCatalogo,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ContenidoDrawerPreview() {
    SCPIdleTheme {
        ContenidoDrawer(
            enSkills = true,
            enVidas = false,
            onIrASkills = {},
            onIrAVidas = {},
            onNuevaVida = {},
            onCatalogo = {}
        )
    }
}
