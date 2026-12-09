plugins {
    alias(libs.plugins.relay.android.feature)
}

android {
    namespace = "com.haykbaghdasaryan.relay.feature.chatlist"
}

dependencies {
    implementation(projects.core.data)
}
