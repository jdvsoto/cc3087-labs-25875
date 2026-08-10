package com.uvg.letmecoock.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ColorLogo = Color(0xFFD94F04)
private val ColorAvatarUsuario = Color(0xFF2E6F4E)
private val ColorTextoPrincipal = Color(0xFF242424)
private val ColorTextoTenue = Color(0xFF6B6B6B)
private val ColorBlanco = Color(0xFFFFFFFF)

/**
 * Barra superior de la publicacion.
 *
 * Arrangement.SpaceBetween es lo que empuja el contenido hacia AMBOS extremos:
 * a la izquierda el logo con su inicial y el nombre; a la derecha la accion y el avatar.
 *
 * Ningun texto esta escrito adentro: los tres llegan por parametro.
 */
@Composable
fun BarraSuperior(
    nombrePublicacion: String,
    inicialLogo: String,
    textoAccion: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Extremo izquierdo: logo + nombre de la publicacion.
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(ColorLogo),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = inicialLogo,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = ColorBlanco
                )
            }
            Text(
                text = nombrePublicacion,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = ColorTextoPrincipal
            )
        }

        // Extremo derecho: accion de escribir + avatar circular del usuario.
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = textoAccion,
                fontSize = 14.sp,
                color = ColorTextoTenue
            )
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(ColorAvatarUsuario)
            )
        }
    }
}
