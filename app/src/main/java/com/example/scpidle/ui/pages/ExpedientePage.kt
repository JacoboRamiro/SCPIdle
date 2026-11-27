package com.example.scpidle.ui.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scpidle.R
import com.example.scpidle.data.DatosEjemplo
import com.example.scpidle.data.model.Entidad
import com.example.scpidle.ui.components.SeccionExpediente
import com.example.scpidle.ui.theme.SCPIdleTheme
import com.example.scpidle.ui.viewmodel.ExpedienteViewModel

// DETALLE
@Composable
fun ExpedientePage(
    modifier: Modifier = Modifier,
    // El ViewModel recibe el código de la ruta en su SavedStateHandle
    viewModel: ExpedienteViewModel = viewModel()
) {
    // Se observa el estado del ViewModel
    val uiState by viewModel.uiState.collectAsState()

    // Se copia a una variable local para que Kotlin sepa que, dentro del else,
    // ya no es null (smart cast)
    val entidad = uiState.entidad
    if (entidad == null) {
        // No se ha encontrado: mensaje en lugar de una pantalla vacía
        Text(
            text = stringResource(R.string.expediente_no_encontrado, uiState.codigo ?: ""),
            modifier = modifier.padding(16.dp)
        )
    } else {
        ExpedienteContenido(entidad = entidad, modifier = modifier)
    }
}

@Composable
fun ExpedienteContenido(entidad: Entidad, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            // Scroll por si el texto no cabe en móviles pequeños
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = entidad.codigo, style = MaterialTheme.typography.headlineMedium)
        Text(
            text = stringResource(R.string.expediente_nombre_clase, entidad.nombre, entidad.clase),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        // Mismo componente para las dos secciones
        SeccionExpediente(
            titulo = stringResource(R.string.expediente_contencion),
            texto = entidad.contencion
        )
        SeccionExpediente(
            titulo = stringResource(R.string.expediente_descripcion),
            texto = entidad.descripcion
        )
        Text(
            text = stringResource(R.string.expediente_autor, entidad.autor),
            style = MaterialTheme.typography.bodySmall
        )
        Text(
            // MEJORA: el enlace se muestra pero no se puede pulsar. Accesibilidad: si
            // fuera pulsable, su zona táctil debería medir al menos 48 dp
            text = entidad.enlace,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

// Llama a ExpedienteContenido porque el preview no puede crear el ViewModel
@Preview(showBackground = true)
@Composable
fun ExpedientePagePreview() {
    SCPIdleTheme {
        Surface {
            ExpedienteContenido(DatosEjemplo.entidad)
        }
    }
}
