package com.uvg.letmecoock.model

/**
 * Entidad de dominio: un articulo publicado en el feed.
 *
 * No sabe nada de pantallas, colores ni tamanos: por eso este archivo no importa
 * absolutamente nada de Compose ni de Android. Los colores de avatar y miniatura son
 * una decision de la capa de interfaz, no del modelo, y viven en ui/screens/FeedScreen.kt.
 */
data class Articulo(
    val autor: String,
    val titulo: String,
    val extracto: String,
    val minutosDeLectura: Int,
    val fecha: String
)
