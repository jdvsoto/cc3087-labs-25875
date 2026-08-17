package com.uvg.letmecoock

import android.os.Bundle
import android.util.Log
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
 * Log tag for this laboratory: the student ID makes it easy to filter in Logcat
 * and tells these lines apart from every other message the system writes.
 */
private const val LOG_TAG = "LAB6_25875"

/**
 * It only starts the application and calls the screen. It draws nothing.
 * The template Scaffold stays and its innerPadding is handed to the screen.
 *
 * The six lifecycle callbacks are logged to show that recomposing the interface and
 * recreating the Activity are not the same event: changing a MutableState recomposes
 * without running any of these, while rotating destroys and recreates the Activity.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(LOG_TAG, "onCreate")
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

    override fun onStart() {
        super.onStart()
        Log.d(LOG_TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(LOG_TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(LOG_TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(LOG_TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(LOG_TAG, "onDestroy")
    }
}
