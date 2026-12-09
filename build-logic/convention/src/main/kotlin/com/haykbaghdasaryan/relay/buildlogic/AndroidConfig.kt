package com.haykbaghdasaryan.relay.buildlogic

import com.android.build.api.dsl.CommonExtension
import org.gradle.api.Project

/** Config shared by application and library modules. */
internal fun Project.configureAndroid(extension: CommonExtension) {
    extension.apply {
        compileSdk = libs.versionInt("compileSdk")
        compileSdkMinor = libs.versionInt("compileSdkMinor")
        defaultConfig.minSdk = libs.versionInt("minSdk")
        compileOptions.sourceCompatibility = javaVersion()
        compileOptions.targetCompatibility = javaVersion()
    }
    configureKotlin()
}
