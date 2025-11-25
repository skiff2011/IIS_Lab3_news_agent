package com.github.skiff2011.labnews.data.remote

import com.github.skiff2011.labnews.data.remote.response.NewsResponse
import retrofit2.http.GET
import retrofit2.http.QueryMap

interface NewsApi {
    @GET("latest")
    suspend fun getNews(
        @QueryMap params: Map<String, String>
    ): NewsResponse
}