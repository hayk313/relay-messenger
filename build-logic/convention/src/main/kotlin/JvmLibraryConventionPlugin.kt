import com.haykbaghdasaryan.relay.buildlogic.configureKotlin
import com.haykbaghdasaryan.relay.buildlogic.javaVersion
import com.haykbaghdasaryan.relay.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

/** Pure Kotlin module with no Android dependencies. */
class JvmLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("org.jetbrains.kotlin.jvm")
        pluginManager.apply("relay.detekt")
        extensions.configure<JavaPluginExtension> {
            sourceCompatibility = javaVersion()
            targetCompatibility = javaVersion()
        }
        configureKotlin()
        dependencies {
            add("testImplementation", libs.findLibrary("junit").get())
        }
    }
}
