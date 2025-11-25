package com.github.skiff2011.labnews.di

import com.github.skiff2011.labnews.work.FetchNewsWorker
import org.koin.androidx.workmanager.dsl.workerOf
import org.koin.dsl.module

val workModule = module {
    workerOf(::FetchNewsWorker)
}