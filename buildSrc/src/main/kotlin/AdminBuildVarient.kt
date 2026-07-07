import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension

internal fun CommonAndroidExtension.adminBuildTypes() {
    when (this) {
        is ApplicationExtension -> setupAppBuildTypes()
        is LibraryExtension -> setupLibraryBuildTypes()
        else -> error("Unsupported Android module type: ${this::class.java.simpleName}")
    }
}

private fun ApplicationExtension.setupAppBuildTypes() {
    buildFeatures {
        buildConfig = true
    }
    buildTypes {
        getByName("debug") {
            isDebuggable = true
            isMinifyEnabled = false
            buildConfigField("String", "BASE_URL", "\"mallunz.sabinmj.com\"")
        }
        create("preprod") {
            initWith(getByName("release"))
            matchingFallbacks += listOf("release")
            isDebuggable = true
            buildConfigField("String", "BASE_URL", "\"us-1037098170825.us-central1.run.app\"")
            signingConfig = signingConfigs.getByName("debug")
        }
        getByName("release") {
            buildConfigField("String", "BASE_URL", "\"mallunz.sabinmj.com\"")
            isDebuggable = false
            isMinifyEnabled = true
        }
    }
}

private fun LibraryExtension.setupLibraryBuildTypes() {
    buildTypes {
        getByName("debug") { isMinifyEnabled = false }
        create("preprod") {
            initWith(getByName("release"))
            matchingFallbacks += listOf("release")
        }
        getByName("release") { isMinifyEnabled = true }
    }
}
