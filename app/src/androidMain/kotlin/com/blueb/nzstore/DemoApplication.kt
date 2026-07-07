package com.blueb.nzstore

import android.app.Application
import com.blueb.nzstore.app.composeAppModule
import com.blueb.nzstore.di.appModule
import com.blueb.nzstore.feature.home.homeScreenModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class DemoApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@DemoApplication)
            modules(
                appModule,
                composeAppModule,
                homeScreenModule
            )
        }
    }
}
