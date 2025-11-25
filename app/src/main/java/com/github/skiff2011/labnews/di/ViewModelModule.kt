package com.github.skiff2011.labnews.di

import com.github.skiff2011.labnews.presentation.add.AddSubViewModel
import com.github.skiff2011.labnews.presentation.news.NewsViewModel
import com.github.skiff2011.labnews.presentation.subs.SubscriptionsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::AddSubViewModel)
    viewModelOf(::SubscriptionsViewModel)
    viewModelOf(::NewsViewModel)
}