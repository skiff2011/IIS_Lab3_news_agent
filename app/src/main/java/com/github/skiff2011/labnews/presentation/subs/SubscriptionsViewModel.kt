package com.github.skiff2011.labnews.presentation.subs

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.WorkManager
import com.github.skiff2011.labnews.data.repository.NewsRepository
import com.github.skiff2011.labnews.model.Subscription
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SubscriptionsViewModel(
    private val newsRepository: NewsRepository,
    private val context: Context,
) : ViewModel() {
    val subscriptionsFlow: StateFlow<List<Subscription>> = newsRepository
        .getSubscriptions()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = emptyList()
        )

    fun deleteSubscription(subscription: Subscription) {
        viewModelScope.launch {
            newsRepository.deleteSubscription(subscription)
            val workmanager = WorkManager.getInstance(context)
            workmanager.cancelUniqueWork(subscription.query)
        }
    }
}