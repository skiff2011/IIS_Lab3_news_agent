package com.github.skiff2011.labnews.model

import java.time.LocalDateTime

data class NewsPiece(
    val articleId: String,
    val link: String,
    val title: String,
    val description: String?,
    val imageLink: String?,
    val pubDate: LocalDateTime,
    val source: String?,
)