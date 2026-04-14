package org.bpsbits.dokka.plugin.tags

import kotlinx.serialization.Serializable

/**
 * Configuration model for package name aliases.
 *
 * @property aliases mapping of original package names to their display aliases.
 */
@Serializable
data class AliasesConfig(
    val aliases: Map<String, String> = mapOf(
        "org.bpsbits.bps.quarkus.app" to "app",
    )
)