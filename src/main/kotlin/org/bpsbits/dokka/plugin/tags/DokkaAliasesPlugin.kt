package org.bpsbits.dokka.plugin.tags

import org.jetbrains.dokka.CoreExtensions
import org.jetbrains.dokka.plugability.DokkaPlugin
import org.jetbrains.dokka.plugability.PluginApiPreviewAcknowledgement

/**
 * Dokka plugin entry point for package aliasing.
 *
 * Registers [PackageAliasTransformer] to replace long technical package names
 * with short, user-friendly aliases in the generated documentation.
 */
@Suppress("unused")
class DokkaAliasesPlugin : DokkaPlugin() {

    val packageAliasTransformer by extending {
        CoreExtensions.documentableTransformer providing ::PackageAliasTransformer
    }

    override fun pluginApiPreviewAcknowledgement(): PluginApiPreviewAcknowledgement = PluginApiPreviewAcknowledgement
}