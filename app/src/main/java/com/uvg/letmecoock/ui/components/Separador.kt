package com.uvg.letmecoock.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val ColorSeparador = Color(0xFFE6E6E6)

/**
 * Linea separadora: un Box de 1 dp de alto con color de fondo.
 * No es un componente especial, es una caja delgada.
 *
 * El modifier recibido se aplica al unico contenedor (el mas externo) y a ningun otro lugar.
 */
@Composable
fun Separador(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(ColorSeparador)
    )
}
