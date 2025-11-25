package com.github.skiff2011.labnews.data.local.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.github.skiff2011.labnews.data.local.db.entity.SubscriptionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SubscriptionsDao {
    @Query("SELECT * FROM subscriptions ORDER BY id_query ASC")
    fun getAllSubscriptions(): Flow<List<SubscriptionEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addSubscription(subscription: SubscriptionEntity): Long

    @Update
    suspend fun updateSubscriptionSyncTime(subscription: SubscriptionEntity)

    // delete subscription
    @Delete
    suspend fun deleteSubscription(subscription: SubscriptionEntity)
}