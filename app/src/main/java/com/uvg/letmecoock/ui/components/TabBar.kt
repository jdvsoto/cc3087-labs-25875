package com.uvg.letmecoock.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ACTIVE_TAB_COLOR = Color(0xFF242424)
private val INACTIVE_TAB_COLOR = Color(0xFF9A9A9A)

/**
 * Tab bar for the publication.
 *
 * The selected tab looks different only by its color and font weight,
 * and which one is selected comes as a parameter.
 * Each tab responds to touch via onTabSelected callback.
 */
@Composable
fun TabBar(
    tabs: List<String>,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(44.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        tabs.forEach { tab ->
            val isSelected = tab == selectedTab
            Text(
                text = tab,
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) ACTIVE_TAB_COLOR else INACTIVE_TAB_COLOR,
                modifier = Modifier.clickable { onTabSelected(tab) }
            )
        }
    }
}
