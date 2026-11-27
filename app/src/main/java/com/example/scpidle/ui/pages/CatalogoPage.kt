package com.example.scpidle.ui.pages

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.booleanResource
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.integerArrayResource
import androidx.compose.ui.res.integerResource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scpidle.R
import com.example.scpidle.data.DatosEjemplo
import com.example.scpidle.ui.components.CabeceraImagen
import com.example.scpidle.ui.components.CabeceraImagenData
import com.example.scpidle.ui.navigation.abrirUrl
import com.example.scpidle.ui.navigation.enviarCorreo
import com.example.scpidle.ui.theme.SCPIdleTheme
@Composable
fun CatalogoPage(modifier: Modifier = Modifier) {
    // rememberSaveable: el texto se mantiene al girar la pantalla
    var texto by rememberSaveable { mutableStateOf("") }

    // Si hay algo escrito, atrás borra el texto en vez de salir
    BackHandler(enabled = texto.isNotEmpty()) {
        texto = ""
    }

    CatalogoContenido(
        texto = texto,
        onTextoCambiado = { nuevo -> texto = nuevo },
        modifier = modifier
    )
}

@Composable
fun CatalogoContenido(
    texto: String,
    onTextoCambiado: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Column con scroll porque el contenido es fijo
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(dimensionResource(R.dimen.margen_pantalla)),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SeccionTextoYBotones()
        SeccionCampo(texto = texto, onTextoCambiado = onTextoCambiado)
        SeccionCasilla()
        SeccionImagen()
        SeccionProgreso()
        SeccionFiltros()
        SeccionLista()
        SeccionCard()
        SeccionIntents()
        SeccionRecursos()
    }
}

// Título de cada sección
@Composable
private fun TituloSeccion(texto: String) {
    Text(
        text = texto,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
private fun SeccionTextoYBotones() {
    // El primero se pierde al girar la pantalla y el segundo no
    var contador by remember { mutableIntStateOf(0) }
    var contadorGuardado by rememberSaveable { mutableIntStateOf(0) }

    TituloSeccion(stringResource(R.string.catalogo_seccion_texto))
    // Tamaño en sp para que respete el tamaño de letra del sistema
    Text(
        text = stringResource(R.string.catalogo_texto_grande),
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary
    )
    // De más a menos importante: Button, OutlinedButton y TextButton
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { contador++ }) {
            Text(stringResource(R.string.catalogo_boton_relleno))
        }
        OutlinedButton(onClick = { contadorGuardado++ }) {
            Text(stringResource(R.string.catalogo_boton_borde))
        }
        TextButton(onClick = {
            contador = 0
            contadorGuardado = 0
        }) {
            Text(stringResource(R.string.catalogo_boton_texto))
        }
    }
    Text(stringResource(R.string.catalogo_contadores, contador, contadorGuardado))
    Text(
        text = stringResource(R.string.catalogo_contadores_ayuda),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

// TextField: campo relleno, sin borde
@Composable
private fun SeccionCampo(texto: String, onTextoCambiado: (String) -> Unit) {
    TituloSeccion(stringResource(R.string.catalogo_seccion_campo))
    TextField(
        value = texto,
        onValueChange = onTextoCambiado,
        label = { Text(stringResource(R.string.catalogo_campo)) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
    Text(
        text = stringResource(R.string.catalogo_campo_ayuda),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
private fun SeccionCasilla() {
    var marcado by remember { mutableStateOf(false) }

    TituloSeccion(stringResource(R.string.catalogo_seccion_checkbox))
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .toggleable(
                value = marcado,
                onValueChange = { marcado = it },
                role = Role.Checkbox
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = marcado, onCheckedChange = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text(stringResource(R.string.catalogo_checkbox))
    }
}

@Composable
private fun SeccionImagen() {
    val context = LocalContext.current
    val textoFavorito = stringResource(R.string.cabecera_favorito)
    val textoCompartir = stringResource(R.string.cabecera_compartir)

    TituloSeccion(stringResource(R.string.catalogo_seccion_imagen))
    CabeceraImagen(
        data = CabeceraImagenData(
            imagen = R.drawable.ic_launcher_foreground,
            onIconoIzquierdo = {
                Toast.makeText(context, textoFavorito, Toast.LENGTH_SHORT).show()
            },
            onIconoDerecho = {
                Toast.makeText(context, textoCompartir, Toast.LENGTH_SHORT).show()
            }
        ),
        modifier = Modifier.background(MaterialTheme.colorScheme.primaryContainer)
    )
}

@Composable
private fun SeccionProgreso() {
    val skill = DatosEjemplo.skills.first()

    TituloSeccion(stringResource(R.string.catalogo_seccion_progreso))
    Text(stringResource(R.string.skill_nombre_nivel, skill.nombre, skill.nivel))
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Sin progress gira sin parar
        CircularProgressIndicator()
        // progress de 0f (vacía) a 1f (llena)
        LinearProgressIndicator(
            progress = { skill.experiencia.toFloat() / skill.experienciaSiguienteNivel },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun SeccionFiltros() {
    val categorias = stringArrayResource(R.array.catalogo_categorias)
    // Posición de la clase elegida
    var elegida by remember { mutableIntStateOf(0) }

    TituloSeccion(stringResource(R.string.catalogo_seccion_filtros))
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        itemsIndexed(categorias) { indice, categoria ->
            if (indice == elegida) {
                Button(onClick = { elegida = indice }) { Text(categoria) }
            } else {
                OutlinedButton(onClick = { elegida = indice }) { Text(categoria) }
            }
        }
    }
    Text(stringResource(R.string.catalogo_filtro_elegido, categorias[elegida]))
}

@Composable
private fun SeccionLista() {
    val context = LocalContext.current

    TituloSeccion(stringResource(R.string.catalogo_seccion_lista))
    DatosEjemplo.skills.take(3).forEach { skill ->
        ListItem(
            headlineContent = { Text(skill.nombre) },
            supportingContent = { Text(stringResource(R.string.skill_nivel, skill.nivel)) },
            leadingContent = { Icon(Icons.Default.Star, contentDescription = null) },
            // Al pulsar la fila sale un Toast con el nombre
            modifier = Modifier.clickable {
                Toast.makeText(context, skill.nombre, Toast.LENGTH_SHORT).show()
            }
        )
    }
}

@Composable
private fun SeccionCard() {
    TituloSeccion(stringResource(R.string.catalogo_seccion_card))
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.catalogo_card_texto),
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
private fun SeccionIntents() {
    val context = LocalContext.current
    // stringResource no se puede llamar dentro de un onClick: se leen antes
    val asunto = stringResource(R.string.catalogo_correo_asunto)
    val cuerpo = stringResource(R.string.catalogo_correo_texto)

    TituloSeccion(stringResource(R.string.catalogo_seccion_intents))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        // Icono con null porque el texto ya dice qué hace
        Button(onClick = { context.enviarCorreo(CORREO_CONTACTO, asunto, cuerpo) }) {
            Icon(Icons.Default.Email, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(stringResource(R.string.catalogo_correo))
        }
        OutlinedButton(onClick = { context.abrirUrl(WEB_SCP) }) {
            Icon(Icons.Default.Home, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(stringResource(R.string.catalogo_web))
        }
    }
}
@Composable
private fun SeccionRecursos() {
    val context = LocalContext.current
    val maximo = integerResource(R.integer.catalogo_max_autorizacion)
    val mostrarAviso = booleanResource(R.bool.catalogo_mostrar_aviso)
    val niveles = integerArrayResource(R.array.catalogo_niveles)
    var cantidad by remember { mutableIntStateOf(1) }
    val textoInformes = context.resources.getQuantityString(R.plurals.catalogo_informes, cantidad, cantidad)

    TituloSeccion(stringResource(R.string.catalogo_seccion_recursos))

    // Color de colors.xml y alto de dimens.xml
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(dimensionResource(R.dimen.catalogo_alto_franja))
            .background(colorResource(R.color.scp_amarillo_aviso)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.catalogo_franja),
            color = colorResource(R.color.black)
        )
    }

    // Bool de valores.xml
    if (mostrarAviso) {
        Text(stringResource(R.string.catalogo_aviso))
    }

    Text(stringResource(R.string.catalogo_maximo, maximo))

    // joinToString(", ") convierte el array en "1, 5, 10"
    Text(stringResource(R.string.catalogo_niveles, niveles.joinToString(", ")))

    // Plural: "1 informe" / "2 informes"
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedButton(onClick = { if (cantidad > 0) cantidad-- }) {
            Text(stringResource(R.string.catalogo_quitar))
        }
        Text(textoInformes)
        Button(onClick = { cantidad++ }) {
            Text(stringResource(R.string.catalogo_anyadir))
        }
    }

    // Dentro de un onClick no se puede usar stringResource: se usa getString
    TextButton(onClick = {
        Toast.makeText(
            context,
            context.getString(R.string.catalogo_toast_texto),
            Toast.LENGTH_SHORT
        ).show()
    }) {
        Text(stringResource(R.string.catalogo_boton_toast))
    }
}

// No se muestran en pantalla, por eso no van en strings.xml
private const val CORREO_CONTACTO = "informes@example.com"
private const val WEB_SCP = "https://scp-wiki.wikidot.com"

// Modo oscuro (el de la app)
@Preview(showBackground = true, heightDp = 1400)
@Composable
fun CatalogoPreview() {
    SCPIdleTheme {
        Surface {
            CatalogoContenido(texto = "", onTextoCambiado = {})
        }
    }
}

// Modo claro, para comprobar que los colores salen del tema
@Preview(showBackground = true, heightDp = 1400)
@Composable
fun CatalogoClaroPreview() {
    SCPIdleTheme(darkTheme = false) {
        Surface {
            CatalogoContenido(texto = "SCP-173", onTextoCambiado = {})
        }
    }
}
