package com.uvg.letmecoock.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ColorPestanaActiva = Color(0xFF242424)
private val ColorPestanaInactiva = Color(0xFF9A9A9A)

/**
 * Fila de pestanas de la publicacion.
 *
 * No hay nada seleccionable ni ningun estado: la pestana destacada se ve distinta
 * unicamente por su color y su peso de fuente, y cual es se decide por parametro.
 */
@Composable
fun FilaDePestanas(
    pestanas: List<String>,
    pestanaDestacada: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(44.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        pestanas.forEach { pestana ->
            val destacada = pestana == pestanaDestacada
            Text(
                text = pestana,
                fontSize = 14.sp,
                fontWeight = if (destacada) FontWeight.Bold else FontWeight.Normal,
                color = if (destacada) ColorPestanaActiva else ColorPestanaInactiva
            )
        }
    }
}
