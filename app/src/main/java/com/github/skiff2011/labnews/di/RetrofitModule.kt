package com.github.skiff2011.labnews.di

import com.github.skiff2011.labnews.data.remote.NewsApi
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

val retrofitModule = module {
    single {
        Json {
            ignoreUnknownKeys = true
        }
    }
    single {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(
                get<Json>().asConverterFactory("application/json".toMediaType())
            )
            .build()
    }
    single {
        get<Retrofit>().create(NewsApi::class.java)
    }

}

private const val BASE_URL = "https://newsdata.io/api/1/"