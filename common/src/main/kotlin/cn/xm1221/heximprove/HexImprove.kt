package cn.xm1221.heximprove

import cn.xm1221.heximprove.api.HexImprovePacketLimiter
import cn.xm1221.heximprove.api.StateSyncCoalescer
import cn.xm1221.heximprove.command.HexImproveCommands
import cn.xm1221.heximprove.compat.HexImproveCompat
import cn.xm1221.heximprove.config.HexImproveConfig
import dev.architectury.event.events.common.CommandRegistrationEvent
import dev.architectury.event.events.common.LifecycleEvent
import dev.architectury.event.events.common.TickEvent
import dev.architectury.platform.Platform
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger

object HexImprove {
    const val MOD_ID = "heximprove"

    @JvmField
    val LOGGER: Logger = LogManager.getLogger(MOD_ID)

    @Volatile
    var platformName: String = "unknown"
        private set

    @Volatile
    private var initialized = false

    fun init(loaderName: String) {
        if (initialized) return
        initialized = true
        platformName = "$loaderName ${Platform.getMinecraftVersion()}"

        HexImproveConfig.load()
        HexImproveCompat.initAll()

        CommandRegistrationEvent.EVENT.register { dispatcher, _, _ ->
            HexImproveCommands.register(dispatcher)
        }
        TickEvent.SERVER_POST.register { server ->
            StateSyncCoalescer.flush(server)
            HexImprovePacketLimiter.flushAndReset()
        }
        LifecycleEvent.SERVER_STOPPING.register {
            StateSyncCoalescer.clearAll()
            HexImprovePacketLimiter.clearAll()
        }

        LOGGER.info(
            "HexImprove initialized on {} (active optional compat: {})",
            platformName,
            HexImproveCompat.activeModIds().ifEmpty { listOf("none") }.joinToString(", "),
        )
    }
}
