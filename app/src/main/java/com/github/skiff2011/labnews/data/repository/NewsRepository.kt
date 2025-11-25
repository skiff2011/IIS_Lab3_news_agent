package com.github.skiff2011.labnews.data.repository

import com.github.skiff2011.labnews.BuildConfig
import com.github.skiff2011.labnews.data.local.db.Database
import com.github.skiff2011.labnews.data.local.db.dao.NewsDao
import com.github.skiff2011.labnews.data.local.db.dao.SubscriptionsDao
import com.github.skiff2011.labnews.data.local.db.entity.NewsPieceEntity
import com.github.skiff2011.labnews.data.local.db.entity.SubscriptionEntity
import com.github.skiff2011.labnews.data.remote.NewsApi
import com.github.skiff2011.labnews.data.remote.response.NewsItemResponse
import com.github.skiff2011.labnews.model.NewsPiece
import com.github.skiff2011.labnews.model.Subscription
import com.github.skiff2011.labnews.model.SyncInterval
import com.github.skiff2011.labnews.utils.ApiDateTimeFormat
import com.github.skiff2011.labnews.utils.local
import com.github.skiff2011.labnews.utils.utc
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime

class NewsRepository(
    private val database: Database,
    private val newsApi: NewsApi,
) {
    private val newsDao: NewsDao = database.newsDao()
    private val subscriptionsDao: SubscriptionsDao = database.subscriptionsDao()

    suspend fun addSubscription(query: String, interval: SyncInterval): Subscription? {
        val entity = SubscriptionEntity(
            query = query,
            intervalMinutes = interval.minutes,
            syncTime = LocalDateTime.now().utc(),
        )
        val result = subscriptionsDao.addSubscription(entity)
        return if (result != -1L) {
            entity.toSubscription()
        } else {
            null
        }
    }

    fun getSubscriptions(): Flow<List<Subscription>> {
        return subscriptionsDao.getAllSubscriptions().map {
            it.map { sub -> sub.toSubscription() }
        }
    }

    suspend fun deleteSubscription(subscription: Subscription) {
        subscriptionsDao.deleteSubscription(subscription.toEntity())
    }

    suspend fun syncNews(subscription: Subscription): Int {
        val news = newsApi.getNews(createParams(subscription.query))
        return if (news.status == "success") {
            val newsEntities = news.results?.map { it.toNewsPieceEntity() } ?: emptyList()
            newsDao.upsertNewsPieces(newsEntities)
            subscriptionsDao.updateSubscriptionSyncTime(
                subscription.copy(
                    syncTime = LocalDateTime.now(),
                ).toEntity()
            )
            newsEntities.size
        } else {
            0
        }
    }

    fun getNews() : Flow<List<NewsPiece>> {
        return newsDao.getAllNews().map {
            it.map { newsEntity -> newsEntity.toNewsPiece() }
        }
    }

    private fun createParams(query: String): Map<String, String> = buildMap {
        put("apikey", BuildConfig.API_KEY)
        put("language", "en,uk")
        put("image", "1")
        put("removeduplicate", "1")
        put("q", query)
        put("country", "ua")
    }
}

fun SubscriptionEntity.toSubscription(): Subscription {
    return Subscription(
        query = this.query,
        interval = SyncInterval.fromMinutes(this.intervalMinutes),
        syncTime = this.syncTime.local(),
    )
}

fun Subscription.toEntity(): SubscriptionEntity {
    return SubscriptionEntity(
        query = this.query,
        intervalMinutes = this.interval.minutes,
        syncTime = this.syncTime.utc(),
    )
}

fun NewsItemResponse.toNewsPieceEntity(): NewsPieceEntity {
    return NewsPieceEntity(
        articleId = this.articleId,
        link = this.link,
        title = this.title,
        description = this.description,
        imageLink = this.imageUrl,
        source = this.source,
        pubDate = LocalDateTime.parse(
            this.pubDate,
            ApiDateTimeFormat,
        )
    )
}

fun NewsPieceEntity.toNewsPiece(): NewsPiece {
    return NewsPiece(
        articleId = this.articleId,
        link = this.link,
        title = this.title,
        description = this.description,
        imageLink = this.imageLink,
        source = this.source,
        pubDate = this.pubDate.local(),
    )
}