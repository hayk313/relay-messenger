plugins {
    alias(libs.plugins.relay.android.library)
    alias(libs.plugins.relay.hilt)
}

android {
    namespace = "com.haykbaghdasaryan.relay.core.data"
}

dependencies {
    // Repository APIs expose model types, so consumers need core:model too.
    api(projects.core.model)
    api(libs.kotlinx.coroutines.core)
}
