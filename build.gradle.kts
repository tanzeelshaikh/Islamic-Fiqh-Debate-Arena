// Root project build file. Module settings go in app/build.gradle.kts.

buildscript {
    dependencies {
        // Makes AGP's built-in Kotlin use the catalog's Kotlin version
        classpath(libs.kotlin.gradle.plugin)
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
}
