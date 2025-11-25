package com.github.skiff2011.labnews.data.local.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "news")
data class NewsPieceEntity(
    @PrimaryKey
    @ColumnInfo(name = "article_id")
    val articleId: String,
    @ColumnInfo(name = "link")
    val link: String,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "description")
    val description: String?,
    @ColumnInfo(name = "image_link")
    val imageLink: String?,
    @ColumnInfo(name = "pub_date")
    val pubDate: LocalDateTime,
    @ColumnInfo(name = "source")
    val source: String?,
)