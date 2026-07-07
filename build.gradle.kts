// Top-level build file where you can add configuration options common to all sub-projects/modules.

plugins {
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlinAndroidKsp) apply false
    alias(libs.plugins.google.services) apply false
    alias(libs.plugins.firebase.crashlytics) apply false
    alias(libs.plugins.serialization) apply false
    alias(libs.plugins.dependency.graph.generator)
    id("blueb.code.quality.analysis") apply true
}

subprojects {
    apply(plugin = "com.vanniktech.dependency.graph.generator")
}
