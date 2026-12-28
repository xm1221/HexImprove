plugins {
    id("heximprove.platform")
}

architectury {
    fabric()
}

dependencies {
    modImplementation(libs.fabric.loader)
    modImplementation(libs.architectury.fabric)
    modImplementation(libs.kotlin.fabric)

    // Hex Casting is our sole hard mod dependency.
    modImplementation(libs.hexcasting.fabric) { isTransitive = false }

    // Dev-runtime transitive dependencies required to launch Hex Casting in dev only.
    modLocalRuntime(libs.fabric.api)
    modLocalRuntime(libs.paucal.fabric)
    modLocalRuntime(libs.patchouli.fabric)
    modCompileOnly(libs.cardinalComponents)
    modLocalRuntime(libs.cardinalComponents)
    modLocalRuntime(libs.inline.fabric) { isTransitive = false }
    modLocalRuntime(libs.clothConfig.fabric) {
        exclude(group = "net.fabricmc.fabric-api")
    }

    libs.mixinExtras.fabric.also {
        localRuntime(it)
        include(it)
        annotationProcessor(it)
    }
}

tasks {
    processResources {
        val props = mapOf(
            "version" to project.version.toString(),
            "minecraft" to libs.versions.minecraft.get(),
            "fabric_loader" to libs.versions.fabric.loader.get(),
            "architectury" to libs.versions.architectury.asProvider().get(),
            "kotlin_fabric" to libs.versions.kotlin.fabric.get(),
            "hexcasting" to libs.versions.hexcasting.get(),
        )
        inputs.properties(props)
        filesMatching("fabric.mod.json") {
            expand(props)
        }
    }
}
