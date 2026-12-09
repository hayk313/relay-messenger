import com.android.build.api.dsl.ApplicationExtension
import com.haykbaghdasaryan.relay.buildlogic.configureAndroid
import com.haykbaghdasaryan.relay.buildlogic.configureCompose
import com.haykbaghdasaryan.relay.buildlogic.libs
import com.haykbaghdasaryan.relay.buildlogic.versionInt
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.android.application")
        pluginManager.apply("relay.detekt")
        extensions.configure<ApplicationExtension> {
            configureAndroid(this)
            configureCompose(this)
            defaultConfig.targetSdk = libs.versionInt("targetSdk")
        }
    }
}
