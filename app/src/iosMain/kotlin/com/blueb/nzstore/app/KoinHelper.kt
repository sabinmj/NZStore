package com.blueb.nzstore.app

import com.blueb.nzstore.app.composeAppModule
import com.blueb.nzstore.feature.home.homeScreenModule
import org.koin.core.context.startKoin
import org.koin.dsl.module

fun initKoin() {
    try {
        startKoin {
            modules(
                composeAppModule,
                homeScreenModule,
                module {
                    val bundleId = platform.Foundation.NSBundle.mainBundle.bundleIdentifier ?: ""
                    val baseUrl = when {
                        bundleId.endsWith(".dev") -> "nzstore.sabinmj.com"
                        bundleId.endsWith(".preprod") -> "nzstore.sabinmj.com"
                        else -> "nzstore.sabinmj.com"
                    }
                    val apiKey = ""
                    single(org.koin.core.qualifier.named("BaseUrl")) { baseUrl }
                    single(org.koin.core.qualifier.named("ApiKey")) { apiKey }
                    single(org.koin.core.qualifier.named("IsNativeLogin")) { true }
                    single(org.koin.core.qualifier.named("WebLoginUrl")) { "" }
                }
            )
        }
    } catch (e: Exception) {
        // Koin already started
    }
}
