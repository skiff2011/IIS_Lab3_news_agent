package com.github.skiff2011.labnews.data.remote.response


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NewsResponse(
    @SerialName("nextPage")
    val nextPage: String?,
    @SerialName("results")
    val results: List<NewsItemResponse>?,
    @SerialName("status")
    val status: String?,
    @SerialName("totalResults")
    val totalResults: Int?,
)