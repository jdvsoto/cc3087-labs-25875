package com.uvg.letmecoock.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DIVIDER_COLOR = Color(0xFFE6E6E6)

/**
 * Separator line: a thin Box with background color.
 * Not a special component, just a thin box.
 *
 * The received modifier applies to the single container (the outermost) and nowhere else.
 */
@Composable
fun Divider(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(DIVIDER_COLOR)
    )
}
