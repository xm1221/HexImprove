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
