package com.example.scpidle.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scpidle.R
import com.example.scpidle.ui.theme.SCPIdleTheme

@Composable
fun BarraSuperior(
    titulo: String,
    modifier: Modifier = Modifier,
    mostrarVolver: Boolean = false,
    onVolver: () -> Unit = {},
    mostrarMenu: Boolean = false,
    onMenu: () -> Unit = {},
    acciones: @Composable () -> Unit = {}
) {
    Surface(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                // Para que el título no quede debajo de la barra de estado
                .statusBarsPadding()
                .height(64.dp)
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (mostrarVolver) {
                IconButton(onClick = onVolver) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.accion_volver)
                    )
                }
            } else if (mostrarMenu) {
                IconButton(onClick = onMenu) {
                    Icon(
                        Icons.Default.Menu,
                        contentDescription = stringResource(R.string.accion_menu)
                    )
                }
            } else {
                // Sin flecha ni menú, un hueco para que el título no quede pegado al borde
                Spacer(modifier = Modifier.width(12.dp))
            }
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleLarge,
                // Ocupa el espacio que sobra y deja las acciones a la derecha
                modifier = Modifier.weight(1f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            acciones()
        }
    }
}

// Preview con flecha de volver y una acción, con el tema aplicado
@Preview(showBackground = true)
@Composable
fun BarraSuperiorPreview() {
    SCPIdleTheme {
        BarraSuperior(
            titulo = "SCP Idle",
            mostrarVolver = true,
            acciones = {
                IconButton(onClick = {}) {
                    Icon(Icons.Default.Settings, contentDescription = "Ajustes")
                }
            }
        )
    }
}
