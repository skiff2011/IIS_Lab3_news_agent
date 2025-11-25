package com.github.skiff2011.labnews.data.remote.response


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NewsItemResponse(
    @SerialName("article_id")
    val articleId: String,
    @SerialName("description")
    val description: String?,
    @SerialName("image_url")
    val imageUrl: String?,
    @SerialName("link")
    val link: String,
    @SerialName("pubDate")
    val pubDate: String,
    @SerialName("title")
    val title: String,
    @SerialName("source_name")
    val source: String?,
)