package com.github.skiff2011.labnews

import android.app.Application
import com.github.skiff2011.labnews.di.databaseModule
import com.github.skiff2011.labnews.di.repositoryModule
import com.github.skiff2011.labnews.di.retrofitModule
import com.github.skiff2011.labnews.di.viewModelModule
import com.github.skiff2011.labnews.di.workModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.androidx.workmanager.koin.workManagerFactory
import org.koin.core.context.startKoin
import org.koin.dsl.module

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@App)
            workManagerFactory()
            modules(appModule)
        }
    }
}

private val appModule = module {
    includes(
        databaseModule,
        repositoryModule,
        viewModelModule,
        retrofitModule,
        workModule,
    )
}