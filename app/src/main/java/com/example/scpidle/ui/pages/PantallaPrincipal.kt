package com.example.scpidle.ui.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scpidle.R
import com.example.scpidle.data.DatosEjemplo
import com.example.scpidle.data.model.Skill
import com.example.scpidle.data.model.Vida
import com.example.scpidle.ui.components.Buscador
import com.example.scpidle.ui.components.FilaVida
import com.example.scpidle.ui.components.TarjetaSkill
import com.example.scpidle.ui.theme.SCPIdleTheme
import com.example.scpidle.ui.viewmodel.SkillsUiState
import com.example.scpidle.ui.viewmodel.SkillsViewModel

@Composable
fun PantallaPrincipal(
    seccion: Int,
    onVidaClick: (Vida) -> Unit,
    modifier: Modifier = Modifier,
    // viewModel(): crea el ViewModel la primera vez y devuelve el mismo después
    // (también al rotar). Va como parámetro con valor por defecto
    viewModel: SkillsViewModel = viewModel()
) {
    // Se observa el estado del ViewModel. collectAsState() convierte el
    // StateFlow en estado de Compose: cuando cambia, la pantalla se redibuja
    // by evita escribir uiState.value
    val uiState by viewModel.uiState.collectAsState()

    PantallaPrincipalContenido(
        uiState = uiState,
        seccion = seccion,
        onSkillClick = { skill -> viewModel.onSkillPulsada(skill.nombre) },
        onVidaClick = onVidaClick,
        // Cada letra del buscador sube al ViewModel, que guarda el texto
        onBusquedaCambiada = { texto -> viewModel.onBusquedaCambiada(texto) },
        modifier = modifier
    )
}

@Composable
fun PantallaPrincipalContenido(
    uiState: SkillsUiState,
    seccion: Int,
    onSkillClick: (Skill) -> Unit,
    onVidaClick: (Vida) -> Unit,
    onBusquedaCambiada: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // La lista que se pinta: la FILTRADA por el buscador (la calcula el UiState)
    val hayBusqueda = uiState.textoBusqueda.isNotBlank()
    val sinResultados = if (seccion == 0) {
        uiState.skillsFiltradas.isEmpty()
    } else {
        uiState.vidasFiltradas.isEmpty()
    }

    val context = LocalContext.current
    val total = if (seccion == 0) uiState.skillsFiltradas.size else uiState.vidasFiltradas.size
    val idPlural = if (seccion == 0) R.plurals.skills_total else R.plurals.vidas_total
    val textoTotal = context.resources.getQuantityString(idPlural, total, total)

    // Arriba el buscador y debajo la lista, con el margen de dimens.xml para los dos
    Column(modifier = modifier.padding(horizontal = dimensionResource(R.dimen.margen_pantalla))) {
        Buscador(
            texto = uiState.textoBusqueda,
            onTextoCambiado = onBusquedaCambiada,
            modifier = Modifier.padding(vertical = dimensionResource(R.dimen.separacion_elementos))
        )
        // Si se ha buscado algo y no sale nada, se avisa (si no, la pantalla
        // quedaría en blanco y el usuario no sabría por qué)
        if (!sinResultados) {
            Text(
                text = textoTotal,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }
        if (hayBusqueda && sinResultados) {
            Text(
                text = stringResource(R.string.buscador_sin_resultados, uiState.textoBusqueda),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
        ListaPrincipal(
            uiState = uiState,
            seccion = seccion,
            onSkillClick = onSkillClick,
            onVidaClick = onVidaClick
        )
    }
}

// La lista en sí. Separada para que PantallaPrincipalContenido se lea mejor
@Composable
private fun ListaPrincipal(
    uiState: SkillsUiState,
    seccion: Int,
    onSkillClick: (Skill) -> Unit,
    onVidaClick: (Vida) -> Unit
) {
    // LazyColumn porque las skills y las vidas son listas que pueden crecer
    // Sin padding(paddingValues): ese hueco lo pone el NavHost en ScpIdleApp
    LazyColumn {
        if (seccion == 0) {
            // Las que coinciden con el buscador (todas si está vacío)
            items(uiState.skillsFiltradas) { skill ->
                TarjetaSkill(
                    skill = skill,
                    onClick = { onSkillClick(skill) },
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        } else {
            items(uiState.vidasFiltradas) { vida ->
                // Al pulsar la fila se avisa hacia arriba con la vida pulsada
                FilaVida(vida, onClick = { onVidaClick(vida) })
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPrincipalPreview() {
    SCPIdleTheme {
        Surface {
            PantallaPrincipalContenido(
                uiState = SkillsUiState(skills = DatosEjemplo.skills, vidas = DatosEjemplo.vidas),
                seccion = 0,
                onSkillClick = {},
                onVidaClick = {},
                onBusquedaCambiada = {}
            )
        }
    }
}
