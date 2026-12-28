plugins {
    id("heximprove.platform")
}

architectury {
    fabric()
}

dependencies {
    modImplementation(libs.fabric.loader)
    modImplementation(libs.architectury.fabric)
    modImplementation(libs.kotlin.fabric) {
        exclude(group = "net.fabricmc", module = "fabric-loader")
    }

    // Hex Casting is our sole hard mod dependency (fetched from BlameJared Jenkins CI).
    modImplementation(libs.hexcasting.fabric) { isTransitive = false }

    // Dev-runtime transitive dependencies required to launch Hex Casting in dev only.
    modLocalRuntime(libs.fabric.api)
    modLocalRuntime(libs.paucal.fabric) { isTransitive = false }
    modCompileOnly(libs.cardinalComponents.base)
    modCompileOnly(libs.cardinalComponents.entity)
    modCompileOnly(libs.cardinalComponents.item)
    modCompileOnly(libs.cardinalComponents.block)
    modLocalRuntime(libs.cardinalComponents.base)
    modLocalRuntime(libs.cardinalComponents.entity)
    modLocalRuntime(libs.cardinalComponents.item)
    modLocalRuntime(libs.cardinalComponents.block)
    modLocalRuntime(libs.patchouli.fabric)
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
