import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

internal val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

internal fun VersionCatalog.lib(alias: String) = findLibrary(alias).get()

internal fun VersionCatalog.intVersion(alias: String) = findVersion(alias).get().requiredVersion.toInt()

/** `:core:common` -> `com.infranova.one.core.common` */
internal val Project.moduleNamespace: String
    get() = "com.infranova.one" + path.replace(':', '.').replace('-', '_')
