/*
 * ============================================================================
 * LABORATORY 6 - State and rotation in the feed
 * Jose Soto - ID 25875
 * ============================================================================
 */

package com.uvg.letmecoock.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.uvg.letmecoock.data.ACTION_TEXT
import com.uvg.letmecoock.data.APP_LOGO_INITIAL
import com.uvg.letmecoock.data.APP_NAME
import com.uvg.letmecoock.data.INITIAL_TAB
import com.uvg.letmecoock.data.TABS
import com.uvg.letmecoock.data.TAB_FEATURED
import com.uvg.letmecoock.data.TAB_FOLLOWING
import com.uvg.letmecoock.data.sampleArticles
import com.uvg.letmecoock.model.Article
import com.uvg.letmecoock.ui.components.ArticleItem
import com.uvg.letmecoock.ui.components.Divider
import com.uvg.letmecoock.ui.components.TabBar
import com.uvg.letmecoock.ui.components.TopBar
import com.uvg.letmecoock.ui.theme.LetMeCoockTheme

/**
 * Interface layer palettes. They live here and not in the model because an Article
 * describes content and should not know what colour it is painted. They are indexed with
 * the remainder of the division, so adding a fourth article to the list keeps working
 * without touching this screen.
 */
private val AVATAR_PALETTE = listOf(
    Color(0xFFB4531E),
    Color(0xFF2E6F4E),
    Color(0xFF7A3E8F)
)

private val THUMBNAIL_PALETTE = listOf(
    Color(0xFFE8C07D),
    Color(0xFFA8C8A0),
    Color(0xFFD98C8C)
)

private val BACKGROUND_COLOR = Color(0xFFFFFFFF)

/**
 * Full feed screen.
 *
 * The selected tab lives here, and not inside TabBar, because it is what decides which
 * articles the screen shows. TabBar only receives the current selection and reports the
 * new one through onTabSelected.
 *
 * visibleArticles is a plain val derived from the original list and the current
 * selection: it is not a second mutable collection.
 */
@Composable
fun FeedScreen(
    articles: List<Article>,
    publicationName: String,
    logoInitial: String,
    actionText: String,
    tabs: List<String>,
    initialTab: String,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableStateOf(initialTab) }

    val visibleArticles = articles.filter { article ->
        when (selectedTab) {
            TAB_FOLLOWING -> article.isAuthorFollowed
            TAB_FEATURED -> article.isFeatured
            else -> true
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BACKGROUND_COLOR)
    ) {
        TopBar(
            publicationName = publicationName,
            logoInitial = logoInitial,
            actionText = actionText,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Divider()

        TabBar(
            tabs = tabs,
            selectedTab = selectedTab,
            onTabSelected = { tab -> selectedTab = tab },
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Divider()

        visibleArticles.forEachIndexed { index, article ->
            ArticleItem(
                article = article,
                avatarColor = AVATAR_PALETTE[index % AVATAR_PALETTE.size],
                thumbnailColor = THUMBNAIL_PALETTE[index % THUMBNAIL_PALETTE.size],
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
            )
            Divider()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FeedScreenPreview() {
    LetMeCoockTheme(dynamicColor = false) {
        FeedScreen(
            articles = sampleArticles,
            publicationName = APP_NAME,
            logoInitial = APP_LOGO_INITIAL,
            actionText = ACTION_TEXT,
            tabs = TABS,
            initialTab = INITIAL_TAB
        )
    }
}
