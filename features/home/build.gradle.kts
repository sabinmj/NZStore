plugins {
    id("blueb.kmp.library")
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.jetbrainsCompose)
    id("blueb.koin.base")
}

android {
    namespace = "com.blueb.nzstore.feature.home"
    buildFeatures {
        compose = true
    }
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(libs.cmp.core.navigation)
            implementation(libs.cmp.core.ui)
            implementation(libs.cmp.core.viewmodel)
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
        }
        androidMain.dependencies {
            implementation(libs.androidx.core.ktx)
            implementation(libs.androidx.activity.compose)
            implementation(libs.androidx.ui.tooling.preview)
            implementation(libs.koin.android)
        }
    }
}
