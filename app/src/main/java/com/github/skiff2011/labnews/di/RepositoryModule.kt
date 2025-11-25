package com.github.skiff2011.labnews.di

import com.github.skiff2011.labnews.data.repository.NewsRepository
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val repositoryModule = module {
    factoryOf(::NewsRepository)
}