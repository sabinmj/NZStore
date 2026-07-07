package com.blueb.nzstore.di

import com.blueb.nzstore.BuildConfig
import org.koin.core.qualifier.named
import org.koin.dsl.module

val appModule = module {
    single(named("BaseUrl")) { BuildConfig.BASE_URL }
    single(named("ApiKey")) { BuildConfig.API_KEY }
    single(named("IsNativeLogin")) { BuildConfig.IS_NATIVE_LOGIN }
    single(named("WebLoginUrl")) { BuildConfig.WEB_LOGIN_URL }
}
