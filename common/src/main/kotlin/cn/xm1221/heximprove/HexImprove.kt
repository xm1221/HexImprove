package cn.xm1221.heximprove

import cn.xm1221.heximprove.compat.HexImproveCompat
import cn.xm1221.heximprove.config.HexImproveConfig
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger

object HexImprove {
    const val MOD_ID = "heximprove"

    @JvmField
    val LOGGER: Logger = LogManager.getLogger(MOD_ID)

    @Volatile
    private var initialized = false

    fun init() {
        if (initialized) return
        initialized = true

        HexImproveConfig.load()
        HexImproveCompat.initAll()

        LOGGER.info(
            "HexImprove initialized on {} (active optional compat: {})",
            HexImprovePlatform.INSTANCE.platformName,
            HexImproveCompat.activeModIds().ifEmpty { listOf("none") }.joinToString(", "),
        )
    }
}
