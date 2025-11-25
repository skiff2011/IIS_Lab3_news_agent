package com.github.skiff2011.labnews.presentation.add

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.Data
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequest.Companion.MIN_PERIODIC_INTERVAL_MILLIS
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.github.skiff2011.labnews.data.repository.NewsRepository
import com.github.skiff2011.labnews.model.Subscription
import com.github.skiff2011.labnews.model.SyncInterval
import com.github.skiff2011.labnews.work.FetchNewsWorker
import com.github.skiff2011.labnews.work.FetchNewsWorker.Companion.KEY_QUERY
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class AddSubViewModel(
    private val newsRepository: NewsRepository,
    private val context: Context,
) : ViewModel() {

    private val _subscriptionAddedFlow = MutableSharedFlow<Subscription?>()
    val subscriptionAddedFlow = _subscriptionAddedFlow.asSharedFlow()

    fun createSubscription(query: String, interval: SyncInterval) {
        viewModelScope.launch {
            val result = runCatching {
                newsRepository.addSubscription(query, interval)
            }.getOrNull()
            if (result != null) {
                val work = PeriodicWorkRequestBuilder<FetchNewsWorker>(
                    interval.minutes.toLong(),
                    TimeUnit.MINUTES,
                )
                    .setInputData(
                        Data.Builder()
                            .apply {
                                putString(KEY_QUERY, result.query)
                            }
                            .build()
                    )
                    .build()
                WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                    uniqueWorkName = result.query,
                    existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.KEEP,
                    request = work
                )
            }
            _subscriptionAddedFlow.emit(result)
        }
    }
}