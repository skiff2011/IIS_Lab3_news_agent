package com.github.skiff2011.labnews.presentation.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.skiff2011.labnews.data.repository.NewsRepository
import kotlinx.coroutines.flow.SharingStarted.Companion.Eagerly
import kotlinx.coroutines.flow.stateIn

class NewsViewModel(
    newsRepository: NewsRepository,
) : ViewModel() {
    val news = newsRepository.getNews().stateIn(
        scope = viewModelScope,
        started = Eagerly,
        initialValue = emptyList()
    )
}