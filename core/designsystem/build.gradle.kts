plugins {
    alias(libs.plugins.relay.android.compose.library)
}

android {
    namespace = "com.haykbaghdasaryan.relay.core.designsystem"
}

dependencies {
    // Exposed as api so every module using the design system gets Material3 and Compose UI.
    api(libs.androidx.compose.material3)
    api(libs.androidx.compose.ui)
    api(libs.androidx.compose.ui.graphics)
}
