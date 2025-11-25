package com.github.skiff2011.labnews.data.local.db.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.github.skiff2011.labnews.data.local.db.entity.NewsPieceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {
    @Query("SELECT * FROM news ORDER BY pub_date DESC")
    fun getAllNews(): Flow<List<NewsPieceEntity>>

    @Upsert
    suspend fun upsertNewsPieces(newsPieces: List<NewsPieceEntity>)
}