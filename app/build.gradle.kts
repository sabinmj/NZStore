plugins {
    id("blueb.kmp.application")
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.jetbrainsCompose)
    id("blueb.koin.base")
}

android {
    namespace = "com.blueb.nzstore"

    defaultConfig {
        applicationId = "com.blueb.nzstore"
        buildFeatures {
            buildConfig = true
        }
        buildConfigField("String", "PLACES_API_KEY", "\"\"")
    }

    buildFeatures {
        compose = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

kotlin {
    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(libs.androidx.navigation3.runtime.get().toString()) {
                exclude(group = "androidx.compose.runtime")
                exclude(group = "androidx.compose.ui")
            }
            implementation(libs.kotlinx.datetime)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.cmp.core.ui)
            implementation(libs.cmp.core.navigation)
            implementation(libs.cmp.core.utils)
            implementation(libs.cmp.core.viewmodel)
            implementation(project(":features:home"))
        }
        androidMain.dependencies {
            implementation(libs.androidx.core.ktx)
            implementation(libs.androidx.lifecycle.runtime.ktx)
            implementation(libs.androidx.activity.compose)
            implementation(libs.androidx.ui)
            implementation(libs.androidx.ui.graphics)
            implementation(libs.androidx.ui.tooling.preview)
            implementation(libs.androidx.material3)
            implementation(libs.koin.androidx.compose)
            implementation(libs.androidx.navigation3.runtime)
            implementation(libs.androidx.navigation3.ui)
            implementation(libs.androidx.lifecycle.viewmodel.navigation3)
            implementation(libs.androidx.splashscreen)
            implementation(libs.cmp.core.system)
            implementation(libs.material)
        }
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}
