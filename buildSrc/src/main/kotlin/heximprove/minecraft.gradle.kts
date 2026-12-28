@file:Suppress("UnstableApiUsage")

package heximprove

import libs

plugins {
    id("heximprove.java")
    id("dev.architectury.loom")
}

val modId: String by project
val platform: String by project

base.archivesName = "$modId-$platform"

loom {
    silentMojangMappingsLicense()

    mixin {
        // Loom 1.7+ disables the legacy Mixin AP by default, which leaves Fabric without an
        // intermediary refmap for MC-targeting mixins. NeoForge strips this refmap in its build.
        useLegacyMixinAp.set(true)
        defaultRefmapName = "${base.archivesName.get()}.refmap.json"
    }
}

dependencies {
    minecraft(libs.minecraft)

    mappings(loom.layered {
        officialMojangMappings()
        parchment(libs.parchment)
    })

    annotationProcessor(libs.bundles.asm)
}

sourceSets {
    main {
        kotlin {
            srcDir(file("src/main/java"))
        }
    }
}
