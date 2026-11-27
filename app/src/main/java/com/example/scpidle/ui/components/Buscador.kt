package com.example.scpidle.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.scpidle.R
import com.example.scpidle.ui.theme.SCPIdleTheme

@Composable
fun Buscador(
    texto: String,
    onTextoCambiado: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = texto,
        onValueChange = onTextoCambiado,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(stringResource(R.string.buscador_pista)) },
        // Decorativa: el placeholder ya dice que es para buscar
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        // La X solo sale si hay algo escrito y vacía la búsqueda
        trailingIcon = {
            if (texto.isNotEmpty()) {
                IconButton(onClick = { onTextoCambiado("") }) {
                    Icon(
                        Icons.Default.Clear,
                        contentDescription = stringResource(R.string.buscador_borrar)
                    )
                }
            }
        },
        singleLine = true
    )
}

// Preview con algo escrito, para que se vea la X de borrar
@Preview(showBackground = true)
@Composable
fun BuscadorPreview() {
    SCPIdleTheme {
        Buscador(texto = "fuerza", onTextoCambiado = {})
    }
}
