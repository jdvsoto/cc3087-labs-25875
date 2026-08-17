package com.uvg.letmecoock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.uvg.letmecoock.data.ACTION_TEXT
import com.uvg.letmecoock.data.APP_LOGO_INITIAL
import com.uvg.letmecoock.data.APP_NAME
import com.uvg.letmecoock.data.INITIAL_TAB
import com.uvg.letmecoock.data.TABS
import com.uvg.letmecoock.data.sampleArticles
import com.uvg.letmecoock.ui.screens.FeedScreen
import com.uvg.letmecoock.ui.theme.LetMeCoockTheme

/**
 * It only starts the application and calls the screen. It draws nothing.
 * The template Scaffold stays and its innerPadding is handed to the screen.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LetMeCoockTheme(dynamicColor = false) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FeedScreen(
                        articles = sampleArticles,
                        publicationName = APP_NAME,
                        logoInitial = APP_LOGO_INITIAL,
                        actionText = ACTION_TEXT,
                        tabs = TABS,
                        initialTab = INITIAL_TAB,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
