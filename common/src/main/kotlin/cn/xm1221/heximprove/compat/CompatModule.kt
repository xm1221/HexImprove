package cn.xm1221.heximprove.compat

import cn.xm1221.heximprove.HexImprove
import cn.xm1221.heximprove.compat.hexal.HexalCompat
import dev.architectury.platform.Platform

/**
 * Optional addon compatibility module.
 *
 * Implementations MUST live in a dedicated class under `compat.<modid>` and only be referenced
 * inside the factory lambda passed to [HexImproveCompat.register], so optional mod classes are
 * never verified by the JVM when that mod is absent.
 */
interface CompatModule {
    val modId: String

    fun init()
}

object HexImproveCompat {
    private val activeModules = mutableListOf<CompatModule>()

    fun initAll() {
        activeModules.clear()

        register("hexal") { HexalCompat }
    }

    private fun register(modId: String, factory: () -> CompatModule) {
        if (!Platform.isModLoaded(modId)) {
            return
        }
        try {
            val module = factory()
            module.init()
            activeModules += module
            HexImprove.LOGGER.info("Enabled optional compatibility module for '{}'", modId)
        } catch (t: Throwable) {
            HexImprove.LOGGER.error("Failed to initialize optional compatibility module for '{}'", modId, t)
        }
    }

    fun activeModIds(): List<String> = activeModules.map { it.modId }
}
