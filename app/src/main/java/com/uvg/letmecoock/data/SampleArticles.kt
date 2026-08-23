package com.uvg.letmecoock.data

import com.uvg.letmecoock.model.Article

/**
 * Application's content source.
 *
 * Today it's a hardcoded list. When articles come from a database or an API,
 * only this package changes: neither the model nor the screen find out.
 */

// Publication identity
const val APP_NAME = "Let Me Coock"
const val APP_LOGO_INITIAL = "L"
const val ACTION_TEXT = "Write"

// Feed controls
const val SEARCH_PLACEHOLDER = "Search by title or author"
const val SHORT_READS_LABEL = "Short reads only"
const val SHORT_READS_THRESHOLD = 5
const val APPLAUSE_ACTION = "Applaud"

// Shown instead of the articles when every filter combined leaves nothing
const val EMPTY_TITLE = "No articles found"
const val EMPTY_SUGGESTION = "Change the tab, the search or the filter."

// Tabs. "For you" is the absence of a tab filter: it accepts every article.
const val TAB_FOR_YOU = "For you"
const val TAB_FOLLOWING = "Following"
const val TAB_FEATURED = "Featured"
const val INITIAL_TAB = TAB_FOR_YOU

val TABS: List<String> = listOf(TAB_FOR_YOU, TAB_FOLLOWING, TAB_FEATURED)

/**
 * The three articles from Laboratory 5, now carrying the two flags the tabs read.
 *
 * "Following" keeps Marisol and Camila; "Featured" keeps Rodrigo and Camila. The two
 * sets are deliberately different so each tab proves it reads a different property.
 * These flags are ordinary immutable data, not MutableState.
 */
val sampleArticles: List<Article> = listOf(
    Article(
        author = "Marisol Aguilar",
        title = "Your pan is not hot, and that is why everything sticks",
        excerpt = "The water drop test, and why the oil goes in after, never before.",
        readingMinutes = 5,
        date = "Nov 14",
        isAuthorFollowed = true,
        isFeatured = false
    ),
    Article(
        author = "Rodrigo Estrada",
        title = "You salted at the end and ruined the stew",
        excerpt = "Salting in layers is not a chef quirk: it separates flavour from saltiness.",
        readingMinutes = 9,
        date = "Nov 7",
        isAuthorFollowed = false,
        isFeatured = true
    ),
    Article(
        author = "Camila Ortuno",
        title = "I boiled 40 eggs to find the exact minute",
        excerpt = "Thirteen minutes is a myth. What rules is the water, the altitude and the ice.",
        readingMinutes = 4,
        date = "Nov 2",
        isAuthorFollowed = true,
        isFeatured = true
    )
)
