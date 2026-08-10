package com.uvg.letmecoock.data

import com.uvg.letmecoock.model.Articulo

/**
 * Fuente de contenido de la aplicacion.
 *
 * Hoy es una lista escrita a mano. El dia que los articulos vengan de una base de datos
 * o de una API, solo cambia este paquete: ni el modelo ni la pantalla se enteran.
 */
const val NOMBRE_PUBLICACION = "Let Me Coock"
const val INICIAL_PUBLICACION = "L"
const val TEXTO_ACCION = "Escribir"

val PESTANAS: List<String> = listOf("Para ti", "Siguiendo", "Destacados")
const val PESTANA_DESTACADA = "Para ti"

val articulosDeEjemplo: List<Articulo> = listOf(
    Articulo(
        autor = "Marisol Aguilar",
        titulo = "Tu sartén no está caliente, y por eso todo se pega",
        extracto = "La prueba de la gota de agua y por qué el aceite entra después, nunca antes.",
        minutosDeLectura = 6,
        fecha = "14 nov"
    ),
    Articulo(
        autor = "Rodrigo Estrada",
        titulo = "Le echaste sal al final y arruinaste el guiso",
        extracto = "Salar por capas no es manía de chef: es lo que separa el sabor de la salinidad.",
        minutosDeLectura = 9,
        fecha = "7 nov"
    ),
    Articulo(
        autor = "Camila Ortuño",
        titulo = "Probé 40 huevos duros para encontrar el minuto exacto",
        extracto = "Trece minutos es mito. Lo que manda es el agua, la altura y el hielo.",
        minutosDeLectura = 4,
        fecha = "2 nov"
    )
)
