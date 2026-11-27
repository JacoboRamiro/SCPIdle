package com.example.scpidle.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Arrangement
import com.example.scpidle.R
import com.example.scpidle.data.model.Vida

@Composable
fun FilaVida(vida: Vida, modifier: Modifier = Modifier, onClick: () -> Unit = {}) {
    Row(
        // clickable antes del padding para que la zona pulsable incluya el margen
        // y heightIn para que mida al menos 48 dp
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .heightIn(min = 48.dp)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        // Un texto a cada lado
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = stringResource(R.string.vida_titulo, vida.numero, vida.entidad))
        Text(text = stringResource(R.string.vida_turnos, vida.turnos))
    }
}


@Preview(showBackground = true)
@Composable
fun FilaVidaPreview() {
    FilaVida(Vida(12, "30/09/2026", 9, "SCP-173", "Correr"))
}
