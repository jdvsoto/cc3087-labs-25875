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
import com.uvg.letmecoock.model.Article

private val PRIMARY_TEXT_COLOR = Color(0xFF242424)
private val SECONDARY_TEXT_COLOR = Color(0xFF6B6B6B)

/**
 * A single article card in the feed.
 *
 * Colors come as parameters and don't live in the model: an Article describes content, not appearance.
 * The caller decides spacing too, so this component has no internal padding.
 */
@Composable
fun ArticleItem(
    article: Article,
    avatarColor: Color,
    thumbnailColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.Top
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Author row
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(avatarColor)
                )
                Text(
                    text = article.author,
                    fontSize = 12.sp,
                    color = PRIMARY_TEXT_COLOR
                )
            }

            Text(
                text = article.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = PRIMARY_TEXT_COLOR,
                lineHeight = 22.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = article.excerpt,
                fontSize = 14.sp,
                color = SECONDARY_TEXT_COLOR,
                lineHeight = 18.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            // Metadata row
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${article.readingMinutes} min read",
                    fontSize = 12.sp,
                    color = SECONDARY_TEXT_COLOR
                )
                Box(
                    modifier = Modifier
                        .size(3.dp)
                        .clip(CircleShape)
                        .background(SECONDARY_TEXT_COLOR)
                )
                Text(
                    text = article.date,
                    fontSize = 12.sp,
                    color = SECONDARY_TEXT_COLOR
                )
            }
        }

        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(thumbnailColor)
        )
    }
}
