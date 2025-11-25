package com.github.skiff2011.labnews.di

import androidx.room.Room
import com.github.skiff2011.labnews.data.local.db.Database
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.module

val databaseModule = module {
    single {
        Room.databaseBuilder(
            androidApplication(),
            Database::class.java, "app_db"
        ).build()
    }
}