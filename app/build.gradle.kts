plugins {
    alias(libs.plugins.relay.android.application)
    alias(libs.plugins.relay.hilt)
}

android {
    namespace = "com.haykbaghdasaryan.relay"

    defaultConfig {
        applicationId = "com.haykbaghdasaryan.relay"
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
}

dependencies {
    implementation(projects.core.designsystem)
    implementation(projects.feature.chatlist)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
}
