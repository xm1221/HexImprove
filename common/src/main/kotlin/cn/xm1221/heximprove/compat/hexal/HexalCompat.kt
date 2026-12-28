package cn.xm1221.heximprove.compat.hexal

import cn.xm1221.heximprove.HexImprove
import cn.xm1221.heximprove.compat.CompatModule
import cn.xm1221.heximprove.config.HexImproveConfig

/**
 * Isolated optional integration for Hexal (`modid = hexal`).
 *
 * Only loaded when `HexImprovePlatform.INSTANCE.isModLoaded("hexal")` is true.
 * Corresponding Mixins belong in `cn.xm1221.heximprove.mixin.compat.hexal.*` so
 * [cn.xm1221.heximprove.mixin.HexImproveMixinPlugin] automatically skips them when Hexal is absent.
 */
object HexalCompat : CompatModule {
    override val modId: String = "hexal"

    override fun init() {
        HexImprove.LOGGER.debug(
            "Hexal compat ready (enabled={}, maxLinePoints={}, lineBudget={}, singleBudget={})",
            HexImproveConfig.hexalEnabled(),
            HexImproveConfig.hexalParticleLineMaxPoints(),
            HexImproveConfig.hexalParticleLinePacketsPerTick(),
            HexImproveConfig.hexalSingleParticlePacketsPerTick(),
        )
    }
}
