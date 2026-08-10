package com.uvg.letmecoock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.uvg.letmecoock.data.INICIAL_PUBLICACION
import com.uvg.letmecoock.data.NOMBRE_PUBLICACION
import com.uvg.letmecoock.data.PESTANAS
import com.uvg.letmecoock.data.PESTANA_DESTACADA
import com.uvg.letmecoock.data.TEXTO_ACCION
import com.uvg.letmecoock.data.articulosDeEjemplo
import com.uvg.letmecoock.ui.screens.FeedScreen
import com.uvg.letmecoock.ui.theme.LetMeCoockTheme

/**
 * Solo arranca la aplicacion y llama a la pantalla. No dibuja nada.
 * El Scaffold de la plantilla se queda y su innerPadding se le pasa a la pantalla.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LetMeCoockTheme(dynamicColor = false) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FeedScreen(
                        articulos = articulosDeEjemplo,
                        nombrePublicacion = NOMBRE_PUBLICACION,
                        inicialLogo = INICIAL_PUBLICACION,
                        textoAccion = TEXTO_ACCION,
                        pestanas = PESTANAS,
                        pestanaDestacada = PESTANA_DESTACADA,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
