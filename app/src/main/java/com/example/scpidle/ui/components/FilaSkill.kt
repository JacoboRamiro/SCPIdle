package com.example.scpidle.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scpidle.R
import com.example.scpidle.data.model.Skill
import com.example.scpidle.ui.theme.SCPIdleTheme

@Composable
fun FilaSkill(skill: Skill, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(vertical = 8.dp)) {
        Text(text = stringResource(R.string.skill_nombre_nivel, skill.nombre, skill.nivel))
        // toFloat() porque Int / Int daría división entera
        LinearProgressIndicator(
            progress = { skill.experiencia.toFloat() / skill.experienciaSiguienteNivel },
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun FilaSkillPreview() {
    SCPIdleTheme {
        FilaSkill(
            Skill("Hacking", 3, 180, 250),
            modifier = Modifier.padding(16.dp)
        )
    }
}
