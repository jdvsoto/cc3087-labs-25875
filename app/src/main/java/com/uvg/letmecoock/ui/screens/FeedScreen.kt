/*
 * ============================================================================
 * LABORATORIO 5 - RUTA B
 * Jose Soto - Carne 25875
 * ============================================================================
 *
 * 1) Quita el weight de la columna del articulo, observa el @Preview y describe
 *    que le paso a la pantalla y por que.
 *
 *    Sin el weight(1f) la columna deja de repartirse el espacio sobrante y pide
 *    todo el ancho que necesita su contenido, asi que el titulo y el extracto se
 *    estiran hasta el borde derecho y empujan la miniatura fuera de la fila: en el
 *    @Preview la caja de color queda cortada o desaparece. Con el weight, Compose
 *    mide primero la miniatura de 80.dp y a la columna le entrega solo lo que
 *    quedo, por eso los dos caben. El codigo final conserva el weight.
 *
 * 2) Por que tu componente de articulo recibe un Modifier por parametro en lugar
 *    de fijar su propio margen adentro?
 *
 *    Porque el espaciado es una decision de la pantalla que coloca el componente,
 *    no del componente. Este mismo ArticuloItem lleva 16.dp de padding en el feed,
 *    pero en una pantalla de guardados o en una tarjeta compacta podria necesitar
 *    8.dp o ninguno. Si el margen estuviera escrito adentro tendria que duplicar el
 *    componente para cada caso; con el Modifier por parametro cada pantalla decide
 *    su propio espaciado y el componente se reutiliza sin editarlo.
 *
 * ----------------------------------------------------------------------------
 * DECLARACION DE USO DE IA
 * Use Claude (Anthropic) como apoyo para armar el proyecto de este laboratorio:
 * la generacion del andamiaje de Gradle y una primera
 * version de los componentes de Compose. Revise, ajuste y comprendo el codigo
 * resultante, incluyendo el uso de weight, la convencion de Modifier y el
 * anidamiento de Row y Column que se describe arriba.
 * ============================================================================
 */

package com.uvg.letmecoock.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.uvg.letmecoock.data.INICIAL_PUBLICACION
import com.uvg.letmecoock.data.NOMBRE_PUBLICACION
import com.uvg.letmecoock.data.PESTANAS
import com.uvg.letmecoock.data.PESTANA_DESTACADA
import com.uvg.letmecoock.data.TEXTO_ACCION
import com.uvg.letmecoock.data.articulosDeEjemplo
import com.uvg.letmecoock.model.Articulo
import com.uvg.letmecoock.ui.components.ArticuloItem
import com.uvg.letmecoock.ui.components.BarraSuperior
import com.uvg.letmecoock.ui.components.FilaDePestanas
import com.uvg.letmecoock.ui.components.Separador
import com.uvg.letmecoock.ui.theme.LetMeCoockTheme

/**
 * Paletas de la capa de interfaz. Viven aqui y no en el modelo porque un Articulo
 * describe contenido y no deberia saber de que color se pinta. Se indexan con el
 * resto de la division, asi que agregar un cuarto articulo a la lista sigue funcionando
 * sin tocar esta pantalla.
 */
private val PaletaAvatares = listOf(
    Color(0xFFB4531E),
    Color(0xFF2E6F4E),
    Color(0xFF7A3E8F)
)

private val PaletaMiniaturas = listOf(
    Color(0xFFE8C07D),
    Color(0xFFA8C8A0),
    Color(0xFFD98C8C)
)

private val ColorFondo = Color(0xFFFFFFFF)

/**
 * Pantalla completa del feed.
 *
 * Recibe la lista de articulos; no la define adentro. Los tres articulos aparecen
 * porque la pantalla recorre la coleccion, no porque haya tres llamadas escritas.
 * Aqui tambien se decide el espaciado de cada pieza.
 */
@Composable
fun FeedScreen(
    articulos: List<Articulo>,
    nombrePublicacion: String,
    inicialLogo: String,
    textoAccion: String,
    pestanas: List<String>,
    pestanaDestacada: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ColorFondo)
    ) {
        BarraSuperior(
            nombrePublicacion = nombrePublicacion,
            inicialLogo = inicialLogo,
            textoAccion = textoAccion,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Separador()

        FilaDePestanas(
            pestanas = pestanas,
            pestanaDestacada = pestanaDestacada,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Separador()

        articulos.forEachIndexed { indice, articulo ->
            ArticuloItem(
                articulo = articulo,
                colorAvatar = PaletaAvatares[indice % PaletaAvatares.size],
                colorMiniatura = PaletaMiniaturas[indice % PaletaMiniaturas.size],
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
            )
            Separador()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FeedScreenPreview() {
    LetMeCoockTheme(dynamicColor = false) {
        FeedScreen(
            articulos = articulosDeEjemplo,
            nombrePublicacion = NOMBRE_PUBLICACION,
            inicialLogo = INICIAL_PUBLICACION,
            textoAccion = TEXTO_ACCION,
            pestanas = PESTANAS,
            pestanaDestacada = PESTANA_DESTACADA
        )
    }
}
