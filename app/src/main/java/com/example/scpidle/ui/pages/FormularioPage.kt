package com.example.scpidle.ui.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scpidle.R
import com.example.scpidle.ui.theme.SCPIdleTheme
import com.example.scpidle.ui.viewmodel.FormularioUiState
import com.example.scpidle.ui.viewmodel.FormularioViewModel

// Formulario

@Composable
fun FormularioPage(
    // Qué hacer al pulsar "Empezar vida" (recibe el nombre). Lo decide quien
    // usa la página (ScpIdleApp): volver atrás y enseñar un snackbar
    onEmpezar: (String) -> Unit,
    // Qué hacer al pulsar "Cancelar": volver atrás
    onCancelar: () -> Unit,
    modifier: Modifier = Modifier,
    // viewModel(): crea el ViewModel la primera vez y devuelve el mismo después
    // Va como parámetro con valor por defecto
    viewModel: FormularioViewModel = viewModel()
) {
    // Se observa el estado del ViewModel. collectAsState() convierte el StateFlow
    // en estado de Compose: cada vez que cambia esta función se vuelve a ejecutar
    // con el nuevo. by evita escribir .value
    val uiState by viewModel.uiState.collectAsState()

    FormularioContenido(
        uiState = uiState,
        // viewModel::onNombreCambiado = referencia a la función: así SUBE el evento
        onNombreCambiado = viewModel::onNombreCambiado,
        onNotasCambiadas = viewModel::onNotasCambiadas,
        onSonidoAlarmaCambiado = viewModel::onSonidoAlarmaCambiado,
        onDificultadElegida = viewModel::onDificultadElegida,
        onEmpezar = { onEmpezar(uiState.nombre) },
        onCancelar = onCancelar,
        modifier = modifier
    )
}

@Composable
fun FormularioContenido(
    uiState: FormularioUiState,
    onNombreCambiado: (String) -> Unit,
    onNotasCambiadas: (String) -> Unit,
    onSonidoAlarmaCambiado: (Boolean) -> Unit,
    onDificultadElegida: (Int) -> Unit,
    onEmpezar: () -> Unit,
    onCancelar: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Textos de las opciones, desde strings.xml (array "dificultades")
    val dificultades = stringArrayResource(R.array.dificultades)

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())   // por si no cabe (móvil pequeño, horizontal)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)   // 12 dp entre cada elemento
    ) {
        Text(
            text = stringResource(R.string.formulario_titulo),
            style = MaterialTheme.typography.headlineSmall
        )

        // value = lo que se ve; onValueChange = qué hacer al escribir
        // Si onValueChange no actualiza el estado, no deja escribir
        OutlinedTextField(
            value = uiState.nombre,
            onValueChange = onNombreCambiado,
            label = { Text(stringResource(R.string.formulario_nombre)) },
            singleLine = true,
            // isError pinta el campo con el color error del tema
            isError = !uiState.esValido,
            // Texto de ayuda debajo del campo, solo si hay error
            supportingText = {
                if (!uiState.esValido) Text(stringResource(R.string.formulario_nombre_error))
            },
            modifier = Modifier.fillMaxWidth()
        )

        // Campo opcional de varias líneas (minLines)
        OutlinedTextField(
            value = uiState.notas,
            onValueChange = onNotasCambiadas,
            label = { Text(stringResource(R.string.formulario_notas)) },
            minLines = 3,
            modifier = Modifier.fillMaxWidth()
        )

        // Toda la fila es pulsable, por eso el Switch lleva onCheckedChange = null
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)   // zona táctil mínima de 48 dp
                .toggleable(
                    value = uiState.sonidoAlarma,
                    onValueChange = onSonidoAlarmaCambiado,
                    role = Role.Switch
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(stringResource(R.string.formulario_sonido))
            Switch(checked = uiState.sonidoAlarma, onCheckedChange = null)
        }

        Text(
            text = stringResource(R.string.formulario_dificultad),
            style = MaterialTheme.typography.titleSmall
        )
        // selectableGroup: estos botones son un grupo en el que solo se elige uno
        Column(modifier = Modifier.selectableGroup()) {
            // forEachIndexed: recorre la lista dando la posición (0, 1, 2) y el texto
            dificultades.forEachIndexed { indice, texto ->
                // Toda la fila es pulsable (no solo el circulito): más cómodo y
                // accesible. Por eso el RadioButton lleva onClick = null
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)   // zona táctil mínima de 48 dp
                        .selectable(
                            selected = uiState.dificultad == indice,
                            onClick = { onDificultadElegida(indice) },
                            role = Role.RadioButton
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Exclusión hecha a mano: marcado si su posición es la guardada
                    RadioButton(selected = uiState.dificultad == indice, onClick = null)
                    Text(text = texto, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }

        // Acción principal: Button (relleno, el más visible). enabled = false
        // lo desactiva mientras el formulario no es válido
        Button(
            onClick = onEmpezar,
            enabled = uiState.esValido,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.formulario_empezar))
        }
        // Acción secundaria: TextButton (solo texto, poco intrusivo)
        TextButton(onClick = onCancelar, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.formulario_cancelar))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FormularioPagePreview() {
    SCPIdleTheme {
        Surface {
            FormularioContenido(
                uiState = FormularioUiState(nombre = "Agente Ramírez"),
                onNombreCambiado = {},
                onNotasCambiadas = {},
                onSonidoAlarmaCambiado = {},
                onDificultadElegida = {},
                onEmpezar = {},
                onCancelar = {}
            )
        }
    }
}
