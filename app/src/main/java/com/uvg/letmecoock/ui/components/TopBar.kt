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

private val LOGO_COLOR = Color(0xFFD94F04)
private val USER_AVATAR_COLOR = Color(0xFF2E6F4E)
private val PRIMARY_TEXT_COLOR = Color(0xFF242424)
private val SECONDARY_TEXT_COLOR = Color(0xFF6B6B6B)
private val WHITE_COLOR = Color(0xFFFFFFFF)

/**
 * Top bar of the publication.
 *
 * Arrangement.SpaceBetween pushes content to BOTH ends:
 * left side: logo with initial and name; right side: action and avatar.
 *
 * No text is written inside: all three come as parameters.
 */
@Composable
fun TopBar(
    publicationName: String,
    logoInitial: String,
    actionText: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left end: logo + publication name.
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(LOGO_COLOR),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = logoInitial,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = WHITE_COLOR
                )
            }
            Text(
                text = publicationName,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = PRIMARY_TEXT_COLOR
            )
        }

        // Right end: write action + circular user avatar.
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = actionText,
                fontSize = 14.sp,
                color = SECONDARY_TEXT_COLOR
            )
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(USER_AVATAR_COLOR)
            )
        }
    }
}
