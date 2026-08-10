package com.uvg.letmecoock.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uvg.letmecoock.model.Articulo

private val ColorTextoPrincipal = Color(0xFF242424)
private val ColorTextoTenue = Color(0xFF6B6B6B)

/**
 * Un articulo del feed.
 *
 * Los colores llegan por parametro y no viven en el modelo: un Articulo describe
 * contenido, no apariencia. Quien coloca el componente decide tambien su espaciado,
 * por eso aqui no hay ningun padding propio.
 */
@Composable
fun ArticuloItem(
    articulo: Articulo,
    colorAvatar: Color,
    colorMiniatura: Color,
    modifier: Modifier = Modifier
) {
    // ===== ROW 1: la fila del articulo completo =====
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.Top
    ) {
        // La columna se queda con el espacio que sobra despues de acomodar la miniatura.
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // ===== ROW 2: la fila del autor =====
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(colorAvatar)
                )
                Text(
                    text = articulo.autor,
                    fontSize = 12.sp,
                    color = ColorTextoPrincipal
                )
            }

            Text(
                text = articulo.titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = ColorTextoPrincipal,
                lineHeight = 22.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = articulo.extracto,
                fontSize = 14.sp,
                color = ColorTextoTenue,
                lineHeight = 18.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            // ===== ROW 3: la fila de metadata =====
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${articulo.minutosDeLectura} min de lectura",
                    fontSize = 12.sp,
                    color = ColorTextoTenue
                )
                // El punto separador tambien es una caja de color, no un icono.
                Box(
                    modifier = Modifier
                        .size(3.dp)
                        .clip(CircleShape)
                        .background(ColorTextoTenue)
                )
                Text(
                    text = articulo.fecha,
                    fontSize = 12.sp,
                    color = ColorTextoTenue
                )
            }
        }

        // La miniatura conserva siempre su tamano: no es una imagen, es un Box de color.
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(colorMiniatura)
        )
    }
}
