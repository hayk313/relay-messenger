import com.haykbaghdasaryan.relay.buildlogic.javaVersion
import com.haykbaghdasaryan.relay.buildlogic.libs
import dev.detekt.gradle.Detekt
import dev.detekt.gradle.extensions.DetektExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.withType

/** Detekt with the Compose rule set, using the shared config in config/detekt/detekt.yml. */
class DetektConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("dev.detekt")

        extensions.configure<DetektExtension> {
            buildUponDefaultConfig.set(true)
            parallel.set(true)
            config.setFrom(rootProject.file("config/detekt/detekt.yml"))
        }

        tasks.withType<Detekt>().configureEach {
            jvmTarget.set(javaVersion().toString())
        }

        dependencies {
            add("detektPlugins", libs.findLibrary("compose-rules-detekt").get())
        }
    }
}
