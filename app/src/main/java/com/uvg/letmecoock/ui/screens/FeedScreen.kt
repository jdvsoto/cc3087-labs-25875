/*
 * ============================================================================
 * LABORATORY 6 - State and rotation in the feed
 * Jose Soto - ID 25875
 * ============================================================================
 */

package com.uvg.letmecoock.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uvg.letmecoock.data.ACTION_TEXT
import com.uvg.letmecoock.data.APP_LOGO_INITIAL
import com.uvg.letmecoock.data.APPLAUSE_ACTION
import com.uvg.letmecoock.data.APP_NAME
import com.uvg.letmecoock.data.EMPTY_SUGGESTION
import com.uvg.letmecoock.data.EMPTY_TITLE
import com.uvg.letmecoock.data.INITIAL_TAB
import com.uvg.letmecoock.data.SEARCH_PLACEHOLDER
import com.uvg.letmecoock.data.SHORT_READS_LABEL
import com.uvg.letmecoock.data.SHORT_READS_THRESHOLD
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
private val PRIMARY_TEXT_COLOR = Color(0xFF242424)
private val SUBDUED_TEXT_COLOR = Color(0xFF6B6B6B)

/**
 * Full feed screen.
 *
 * The three controls live here, and not inside their components, because all three decide
 * which articles the screen shows. TabBar only receives the current selection and reports
 * the new one through onTabSelected.
 *
 * All three are rememberSaveable: they are small pieces of interface state that the person
 * should not lose when Android recreates the Activity on rotation.
 *
 * visibleArticles is a plain val derived from the original list and the three controls, and
 * resultCount is derived from that: neither is a second mutable collection. An article stays
 * only if it satisfies every active condition at once.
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
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var showShortReadsOnly by rememberSaveable { mutableStateOf(false) }

    // TEST C, and the version that stays: rememberSaveable + mutableStateOf.
    // remember survived recomposition but not the recreation of the Activity, because the
    // whole composition is discarded when it rotates. A counter is small interface state
    // that the person should not lose, so it belongs in rememberSaveable like the other three.
    var applauseCount by rememberSaveable { mutableStateOf(0) }

    val visibleArticles = articles.filter { article ->
        val matchesTab = when (selectedTab) {
            TAB_FOLLOWING -> article.isAuthorFollowed
            TAB_FEATURED -> article.isFeatured
            else -> true
        }

        // An empty search discards nothing; partial match on title or author, ignoring case.
        val matchesSearch = searchQuery.isBlank() ||
                article.title.contains(searchQuery, ignoreCase = true) ||
                article.author.contains(searchQuery, ignoreCase = true)

        // Switched off the filter discards nothing; switched on it accepts five minutes or less.
        val matchesLength = !showShortReadsOnly ||
                article.readingMinutes <= SHORT_READS_THRESHOLD

        matchesTab && matchesSearch && matchesLength
    }
    FeedContent(
        visibleArticles = visibleArticles,
        publicationName = publicationName,
        logoInitial = logoInitial,
        actionText = actionText,
        tabs = tabs,
        searchQuery = searchQuery,
        onSearchQueryChange = { searchQuery = it },
        showShortReadsOnly = showShortReadsOnly,
        onShortReadsOnlyChange = { showShortReadsOnly = it },
        selectedTab = selectedTab,
        onTabSelected = { selectedTab = it },
        applauseCount = applauseCount,
        onApplaud = { applauseCount++ },
        modifier = modifier
    )
}

/**
 * Stateless content: it only reads the values it receives and reports events through
 * callbacks. It never remembers anything itself, so FeedScreen is the single owner of
 * every value shown here.
 */
@Composable
fun FeedContent(
    visibleArticles: List<Article>,
    publicationName: String,
    logoInitial: String,
    actionText: String,
    tabs: List<String>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    showShortReadsOnly: Boolean,
    onShortReadsOnlyChange: (Boolean) -> Unit,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    applauseCount: Int,
    onApplaud: () -> Unit,
    modifier: Modifier = Modifier
) {
    val resultCount = visibleArticles.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BACKGROUND_COLOR)
            // The controls plus the articles no longer fit on one screen in landscape,
            // which is exactly the orientation the rotation test needs to be readable in.
            .verticalScroll(rememberScrollState())
    )
    {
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
            onTabSelected = onTabSelected,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Divider()

        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            label = { Text(SEARCH_PLACEHOLDER) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Switch(
                checked = showShortReadsOnly,
                onCheckedChange = onShortReadsOnlyChange
            )
            Text(
                text = SHORT_READS_LABEL,
                fontSize = 14.sp,
                color = PRIMARY_TEXT_COLOR
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (resultCount == 1) "1 result" else "$resultCount results",
                fontSize = 14.sp,
                color = SUBDUED_TEXT_COLOR
            )
            TextButton(onClick = onApplaud) {
                Text(
                    text = "$APPLAUSE_ACTION · $applauseCount",
                    fontSize = 14.sp
                )
            }
        }

        Divider()

        // The empty state explains what happened instead of leaving a blank gap.
        if (visibleArticles.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = EMPTY_TITLE,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PRIMARY_TEXT_COLOR
                )
                Text(
                    text = EMPTY_SUGGESTION,
                    fontSize = 14.sp,
                    color = SUBDUED_TEXT_COLOR
                )
            }
        } else {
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

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FeedContentWithResultsPreview() {
    LetMeCoockTheme(dynamicColor = false) {
        FeedContent(
            visibleArticles = sampleArticles.filter { it.author.contains("Camila") },
            publicationName = APP_NAME,
            logoInitial = APP_LOGO_INITIAL,
            actionText = ACTION_TEXT,
            tabs = TABS,
            searchQuery = "Camila",
            onSearchQueryChange = {},
            showShortReadsOnly = false,
            onShortReadsOnlyChange = {},
            selectedTab = INITIAL_TAB,
            onTabSelected = {},
            applauseCount = 3,
            onApplaud = {}
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FeedContentEmptyPreview() {
    LetMeCoockTheme(dynamicColor = false) {
        FeedContent(
            visibleArticles = emptyList(),
            publicationName = APP_NAME,
            logoInitial = APP_LOGO_INITIAL,
            actionText = ACTION_TEXT,
            tabs = TABS,
            searchQuery = "asdkjasd",
            onSearchQueryChange = {},
            showShortReadsOnly = false,
            onShortReadsOnlyChange = {},
            selectedTab = INITIAL_TAB,
            onTabSelected = {},
            applauseCount = 0,
            onApplaud = {}
        )
    }
}
