package com.github.skiff2011.labnews.work

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.github.skiff2011.labnews.R
import com.github.skiff2011.labnews.data.repository.NewsRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

class FetchNewsWorker(
    appContext: Context,
    workerParams: WorkerParameters,
    private val newsRepository: NewsRepository,
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return runCatching {
            val query = inputData.getString(KEY_QUERY) ?: return Result.failure()
            val subscription = newsRepository.getSubscriptions().map { subs ->
                subs.first { it.query == query }
            }.first()
            val currentTime = LocalDateTime.now()
            val syncTime = subscription.syncTime
            val minutesPassed = ChronoUnit.MINUTES.between(syncTime, currentTime)
            Log.d("mytag", "c = $currentTime, s = $syncTime, mp = $minutesPassed")
            if (minutesPassed >= subscription.interval.minutes) {
                val resultCount = newsRepository.syncNews(subscription)
                if (resultCount > 0) {
                    showNotification("$resultCount new news added")
                }
                resultCount
            } else {
                0
            }
        }.fold(
            onSuccess = {
                Log.d("mytag", "fetch success new news count: $it")
                Result.success()
            },
            onFailure = {
                Log.e("mytag", "fetch error", it)
                Result.failure()
            }
        )
    }

    private fun showNotification(message: String) {
        val channelId = "news_channel_id"
        val notificationId = 1001

        // Create channel for Android 8.0+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "News updates",
                NotificationManager.IMPORTANCE_DEFAULT
            )

            val manager = applicationContext.getSystemService(
                Context.NOTIFICATION_SERVICE
            ) as NotificationManager
            manager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("News")
            .setContentText(message) // "10 new news added"
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(applicationContext)
            .notify(notificationId, notification)
    }

    companion object {
        const val KEY_QUERY = "key_query"
    }
}