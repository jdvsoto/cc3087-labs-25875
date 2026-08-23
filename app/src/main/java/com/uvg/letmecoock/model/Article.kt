package com.uvg.letmecoock.model

/**
 * Domain entity: an article published in the feed.
 *
 * Knows nothing about screens, colors, or sizes: this file imports nothing from Compose or Android.
 * Avatar and thumbnail colors are a UI layer decision, not the model's, and live in ui/screens/FeedScreen.kt.
 */
data class Article(
    val author: String,
    val title: String,
    val excerpt: String,
    val readingMinutes: Int,
    val date: String,
    val isAuthorFollowed: Boolean = false,
    val isFeatured: Boolean = false
)
