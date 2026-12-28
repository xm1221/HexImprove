plugins {
    id("heximprove.minecraft")
}

architectury {
    common("fabric", "neoforge")
}

dependencies {
    implementation(libs.kotlin.stdlib)

    // Fabric Loader is compile-only in common for Mixin / @Environment annotations.
    // Never call FabricLoader directly from common runtime code; use Architectury Platform instead.
    modCompileOnly(libs.fabric.loader)
    modApi(libs.architectury)

    // Fabric Hex Casting jar is intermediary; Loom remaps it to Mojmap for common compilation.
    modCompileOnly(libs.hexcasting.fabric) { isTransitive = false }
    modCompileOnly(libs.paucal.common) { isTransitive = false }

    libs.mixinExtras.common.also {
        implementation(it)
        annotationProcessor(it)
    }
}
