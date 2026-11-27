package com.example.scpidle.ui.pages

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scpidle.R
import com.example.scpidle.data.DatosEjemplo
import com.example.scpidle.ui.components.FilaSkill
import com.example.scpidle.ui.components.FilaVida
import com.example.scpidle.ui.theme.SCPIdleTheme

// Sin Scaffold propio: el hueco de las barras lo daría el Scaffold de ScpIdleApp
@Composable
fun InicioPage(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.padding(horizontal = 16.dp)) {
        item {
            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineMedium)
            Text(stringResource(R.string.nav_habilidades), style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 16.dp))
        }
        items(DatosEjemplo.skills) { skill -> FilaSkill(skill) }
        item {
            Text(stringResource(R.string.inicio_ultimas_vidas), style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 16.dp))
        }
        items(DatosEjemplo.vidas) { vida -> FilaVida(vida) }
        item {
            Button(
                onClick = { /* Navegará a Turno más adelante */ },
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
            ) {
                Text(stringResource(R.string.accion_nueva_vida))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InicioPagePreview() {
    SCPIdleTheme {
        Surface {
            InicioPage()
        }
    }
}
