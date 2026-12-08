import com.iamkaf.multiloader.fabric.MultiloaderFabricExtension
import org.gradle.api.GradleException
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension

plugins {
    id("com.iamkaf.multiloader.fabric")
}

val minecraftVersion = project.name
val isModernLine = !minecraftVersion.startsWith("1.")
val hasRuntimeJei = !minecraftVersion.startsWith("26.2") && !minecraftVersion.startsWith("26.3") && !minecraftVersion.startsWith("26.4")
val catalog = mcCatalog(minecraftVersion)

fun mcCatalog(minecraftVersion: String): VersionCatalog {
    val catalogs = extensions.getByType<VersionCatalogsExtension>()
    val name = "libsMc${minecraftVersion.replace(".", "").replace("-", "")}"
    return catalogs.named(name)
}

fun VersionCatalog.requiredDependency(alias: String) =
    findLibrary(alias).orElseThrow { GradleException("Missing library alias: $alias") }

extensions.configure<MultiloaderFabricExtension>("multiloaderFabric") {
    commonDatagen.set(true)
}

apply(from = rootProject.file("gradle/jei.gradle.kts"))

dependencies {
    if (isModernLine && hasRuntimeJei) {
        runtimeOnly(catalog.requiredDependency("jei-fabric"))
    }
    // JEI at dev runtime on 1.21.1, so its recipe categories can be checked there. Obfuscated lines remap it.
    if (minecraftVersion == "1.21.1") {
        val configuration = if (configurations.names.contains("modRuntimeOnly")) "modRuntimeOnly" else "runtimeOnly"
        add(configuration, catalog.requiredDependency("jei-fabric"))
    }
}
