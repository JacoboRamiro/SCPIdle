package com.example.scpidle.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scpidle.R
import com.example.scpidle.ui.theme.SCPIdleTheme

data class CabeceraImagenData(
    @DrawableRes val imagen: Int,
    val onIconoIzquierdo: () -> Unit,
    val onIconoDerecho: () -> Unit
)

@Composable
fun CabeceraImagen(
    data: CabeceraImagenData,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {
        Image(
            painter = painterResource(data.imagen),
            contentDescription = stringResource(
                R.string.imagen_de_cabecera
            ),
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )
        IconButton(
            onClick = data.onIconoIzquierdo,
            modifier = Modifier.align(Alignment.TopStart)
        ) {
            Icon(
                Icons.Default.Favorite,
                contentDescription = stringResource(R.string.cabecera_favorito)
            )
        }
        IconButton(
            onClick = data.onIconoDerecho,
            modifier = Modifier.align(Alignment.TopEnd)
        ) {
            Icon(
                Icons.Default.Share,
                contentDescription = stringResource(R.string.cabecera_compartir)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CabeceraImagenPreview() {
    SCPIdleTheme {
        CabeceraImagen(
            data = CabeceraImagenData(
                imagen = R.drawable.ic_launcher_background,
                onIconoIzquierdo = {},
                onIconoDerecho = {}
            )
        )
    }
}
