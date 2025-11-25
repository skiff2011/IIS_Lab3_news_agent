package com.github.skiff2011.labnews.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.github.skiff2011.labnews.data.local.db.converters.LocalDateTimeConverter
import com.github.skiff2011.labnews.data.local.db.dao.NewsDao
import com.github.skiff2011.labnews.data.local.db.dao.SubscriptionsDao
import com.github.skiff2011.labnews.data.local.db.entity.NewsPieceEntity
import com.github.skiff2011.labnews.data.local.db.entity.SubscriptionEntity

@Database(
    entities = [
        NewsPieceEntity::class,
        SubscriptionEntity::class,
    ],
    version = 1,
)
@TypeConverters(LocalDateTimeConverter::class)
abstract class Database : RoomDatabase() {
    abstract fun newsDao(): NewsDao

    abstract fun subscriptionsDao(): SubscriptionsDao
}