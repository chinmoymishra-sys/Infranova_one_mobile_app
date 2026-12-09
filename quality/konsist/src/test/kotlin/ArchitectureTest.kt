import com.lemonappdev.konsist.api.Konsist
import com.lemonappdev.konsist.api.declaration.KoFileDeclaration
import com.lemonappdev.konsist.api.verify.assertFalse
import kotlin.test.Test
import kotlin.test.assertTrue

private const val FEATURE_PACKAGE = "com.infranova.one.feature."

class ArchitectureTest {
    private val files =
        Konsist.scopeFromProject().files.filter { file ->
            val path = file.path.replace('\\', '/')
            "/feature/" in path && "/src/commonMain/" in path
        }

    private fun layer(name: String): List<KoFileDeclaration> {
        val result = files.filter { it.path.replace('\\', '/').contains("/$name/") }
        // Without this, a renamed folder would make every rule pass silently.
        assertTrue(result.isNotEmpty(), "No files found for layer '$name'")
        return result
    }

    @Test
    fun domainIsPureKotlin() {
        val forbidden =
            listOf(
                "io.ktor",
                "androidx.",
                "org.koin",
                "org.jetbrains.compose",
                "com.infranova.one.core.network",
                "com.infranova.one.core.database",
                "com.infranova.one.core.datastore",
                "com.infranova.one.core.security",
                "com.infranova.one.core.designsystem",
                "com.infranova.one.core.ui",
            )
        layer("domain").assertFalse { file ->
            file.imports.any { import -> forbidden.any { import.name.startsWith(it) } }
        }
    }

    @Test
    fun domainDependsOnNoOtherLayer() {
        layer("domain").assertFalse { file ->
            file.imports.any { ".data." in it.name || ".presentation." in it.name }
        }
    }

    @Test
    fun presentationAndDataDoNotKnowEachOther() {
        layer("presentation").assertFalse { file -> file.imports.any { ".data." in it.name } }
        layer("data").assertFalse { file -> file.imports.any { ".presentation." in it.name } }
    }

    @Test
    fun featuresDoNotImportOtherFeatures() {
        assertTrue(files.isNotEmpty())
        files.assertFalse { file ->
            val own =
                file.path
                    .replace('\\', '/')
                    .substringAfter("/feature/")
                    .substringBefore('/')
            file.imports.any {
                it.name.startsWith(FEATURE_PACKAGE) && !it.name.startsWith("$FEATURE_PACKAGE$own.")
            }
        }
    }
}
