package com.github.skiff2011.labnews.data.local.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "subscriptions")
data class SubscriptionEntity(
    @PrimaryKey
    @ColumnInfo(name = "id_query")
    val query: String,
    @ColumnInfo(name = "interval_minutes")
    val intervalMinutes: Int,
    @ColumnInfo(name = "sync_time")
    val syncTime: LocalDateTime,
)