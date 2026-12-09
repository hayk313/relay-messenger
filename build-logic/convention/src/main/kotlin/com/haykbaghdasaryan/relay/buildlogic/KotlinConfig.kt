package com.haykbaghdasaryan.relay.buildlogic

import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

internal fun Project.javaVersion(): JavaVersion =
    JavaVersion.toVersion(libs.versionInt("jvmTarget"))

/** Sets the Kotlin bytecode target; works for both kotlin-jvm and AGP's built-in Kotlin. */
internal fun Project.configureKotlin() {
    tasks.withType<KotlinCompile>().configureEach {
        compilerOptions.jvmTarget.set(JvmTarget.fromTarget(javaVersion().toString()))
    }
}
