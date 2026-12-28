plugins {
    id("heximprove.java")
}

val minecraftVersion: String by project

libs.versions.minecraft.get().also {
    if (minecraftVersion != it) {
        throw IllegalArgumentException("Mismatched Minecraft version: gradle.properties ($minecraftVersion) != libs.versions.toml ($it)")
    }
}

architectury {
    minecraft = libs.versions.minecraft.get()
}
