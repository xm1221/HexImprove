plugins {
    id("heximprove.minecraft")
}

architectury {
    common("fabric", "forge")
}

dependencies {
    implementation(libs.kotlin.stdlib)

    // Fabric Loader is compile-only in common for Mixin / @Environment annotations.
    // Never call FabricLoader directly from common runtime code; use HexImprovePlatform instead.
    modCompileOnly(libs.fabric.loader)

    modCompileOnly(libs.hexcasting.common)
    modCompileOnly(libs.paucal.common)

    libs.mixinExtras.common.also {
        implementation(it)
        annotationProcessor(it)
    }
}
