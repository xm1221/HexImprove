plugins {
    id("heximprove.platform")
}

architectury {
    forge()
}

loom {
    forge {
        mixinConfig(
            "heximprove-common.mixins.json",
            "heximprove-forge.mixins.json",
        )
    }
}

dependencies {
    forge(libs.forge)
    modApi(libs.architectury.forge)
    implementation(libs.kotlin.forge)

    // Hex Casting is our sole hard mod dependency.
    modImplementation(libs.hexcasting.forge) { isTransitive = false }

    // Dev-runtime transitive dependencies required to launch Hex Casting in dev only.
    modLocalRuntime(libs.paucal.forge)
    modLocalRuntime(libs.patchouli.forge)
    modLocalRuntime(libs.caelus)
    modLocalRuntime(libs.inline.forge) { isTransitive = false }
    modLocalRuntime(libs.clothConfig.forge)

    libs.mixinExtras.common.also {
        compileOnly(it)
        annotationProcessor(it)
    }
    libs.mixinExtras.forge.also {
        localRuntime(it)
        include(it)
    }
}

tasks {
    processResources {
        val props = mapOf(
            "version" to project.version.toString(),
            "minecraft" to libs.versions.minecraft.get(),
            "forge_dependency" to libs.versions.forge.dependency.get(),
            "architectury" to libs.versions.architectury.asProvider().get(),
            "hexcasting" to libs.versions.hexcasting.get(),
        )
        inputs.properties(props)
        filesMatching("META-INF/mods.toml") {
            expand(props)
        }
    }

    shadowJar {
        exclude("fabric.mod.json")
    }
}
