# Dokka Tags Plugin

A simple, user-friendly [Dokka](https://github.com/kotlin/dokka) plugin that lets you rename or shorten package names in your generated documentation. 

## Why this plugin?

Dokka is API documentation engine for Kotlin. Dokka can generate documentation in multiple formats, including its own modern HTML format, multiple flavors of Markdown, and Java's Javadoc HTML.

When you build large Kotlin or Java projects, your package structure often becomes very deep and technical (e.g., `org.company.project.internal.module.api`). While this is great for organizing code, it can make your documentation look cluttered and harder to navigate for your users.

**Dokka Tags Plugin** acts as a "nickname" system for your packages. It allows you to replace long, technical package paths with short, friendly names (like "App" or "Core") in the final documentation, without changing a single line of your actual source code.

## What makes it unique?

Currently, Dokka doesn't offer a simple way to "alias" packages through configuration. Most solutions require writing complex custom code or manually editing the output.

This plugin is the **only one on the market** that provides a straightforward, configuration-driven approach to package renaming. You just tell it which package should be called what, and it handles the rest.

## How to use it

### 1. Add the dependency
To use the plugin, you need to add it to your documentation build process.

#### For Maven users:
Add this to the `<configuration>` section of your `dokka-maven-plugin`:

```xml
<plugin>
    <groupId>org.jetbrains.dokka</groupId>
    <artifactId>dokka-maven-plugin</artifactId>
    <version>2.2.0</version> <!-- or your current version -->
    <executions>
        <execution>
            <phase>prepare-package</phase>
            <goals>
                <goal>dokka</goal>
                <goal>javadoc</goal>
                <goal>javadocJar</goal>
            </goals>
        </execution>
    </executions>
    <configuration>
        <dokkaPlugins>
            <plugin>
                <groupId>org.bpsbits</groupId>
                <artifactId>dokka-tags-plugin</artifactId>
                <version>1.1.0</version>
            </plugin>
        </dokkaPlugins>
        <pluginsConfiguration>
            <!-- Use the plugin's Full Qualified Name (FQN) as the tag name -->
            <org.bpsbits.dokka.plugin.tags.DokkaAliasesPlugin>
                <![CDATA[
                {
                    "aliases": {
                        "your.long.package.name": "ShortName",
                        "org.bpsbits.bps.quarkus.app": "app"
                    }
                }
                ]]>
            </org.bpsbits.dokka.plugin.tags.DokkaAliasesPlugin>
        </pluginsConfiguration>
    </configuration>
</plugin>
```

### 2. Configure your Aliases
In the JSON block above (tag `org.bpsbits.dokka.plugin.tags.DokkaAliasesPlugin`), you define a simple list of mapping:
- **Key:** The real package name in your code (e.g., `org.bpsbits.bps.quarkus.app`).
- **Value:** The "nickname" you want to show in the documentation (e.g., `app`).

### 3. Run your documentation task

Run your usual Dokka command (e.g., `mvn dokka:dokka`), and your packages will appear with their new, shorter names!
