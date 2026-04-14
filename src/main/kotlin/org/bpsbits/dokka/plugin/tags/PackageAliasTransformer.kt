package org.bpsbits.dokka.plugin.tags


import kotlinx.serialization.json.Json
import org.jetbrains.dokka.model.DModule
import org.jetbrains.dokka.plugability.DokkaContext
import org.jetbrains.dokka.transformers.documentation.DocumentableTransformer

/**
 * Documentable transformer that applies package aliases from the plugin configuration.
 *
 * Parses the JSON config provided to Dokka and replaces package names in the documentation model.
 */
class PackageAliasTransformer(private val context: DokkaContext) : DocumentableTransformer {

    private val aliases: Map<String, String> = run {
        val configEntry = context.configuration.pluginsConfiguration.firstOrNull { it.toString().contains("DokkaAliasesPlugin") }
        val raw = configEntry?.toString() ?: ""
        val start = raw.indexOf('{')
        if (start == -1) return@run AliasesConfig().aliases
        var braceCount = 0
        var end = -1
        for (i in start until raw.length) {
            when (raw[i]) {
                '{' -> braceCount++
                '}' -> {
                    braceCount--
                    if (braceCount == 0) {
                        end = i
                        break
                    }
                }
            }
        }

        val configJson = if (end != -1) {
            raw.substring(start, end + 1)
                .replace("&quot;", "\"")
                .replace("&amp;", "&")
        } else {
            ""
        }

        if (configJson.startsWith("{")) {
            try {
                Json.decodeFromString<AliasesConfig>(configJson).aliases
            } catch (e: Exception) {
                println("⚠️  Failed to parse Dokka aliases config → using defaults: ${e.message}")
                AliasesConfig().aliases
            }
        } else {
            AliasesConfig().aliases
        }
    }

    /**
     * Applies aliases to all packages in the documentation module.
     */
    override fun invoke(original: DModule, context: DokkaContext): DModule {
        return original.copy(
            packages = original.packages.map { pkg ->
                val alias = aliases[pkg.name] ?: pkg.name
                if (alias != pkg.name) {
                    val newDri = pkg.dri.copy(packageName = alias)
                    pkg.copy(dri = newDri)
                } else {
                    pkg
                }
            }
        )
    }
}