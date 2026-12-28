package cn.xm1221.heximprove.fabric

import at.petrak.hexcasting.fabric.cc.HexCardinalComponents
import cn.xm1221.heximprove.HexImprove
import cn.xm1221.heximprove.api.StateSyncCoalescer
import net.fabricmc.api.ModInitializer

object FabricHexImprove : ModInitializer {
    override fun onInitialize() {
        StateSyncCoalescer.setFlusher { server, dirty ->
            val players = server.playerList
            dirty[StateSyncCoalescer.SyncKind.SENTINEL]?.forEach { id ->
                players.getPlayer(id)?.let { HexCardinalComponents.SENTINEL.sync(it) }
            }
            dirty[StateSyncCoalescer.SyncKind.PIGMENT]?.forEach { id ->
                players.getPlayer(id)?.let { HexCardinalComponents.FAVORED_PIGMENT.sync(it) }
            }
            dirty[StateSyncCoalescer.SyncKind.ALTIORA]?.forEach { id ->
                players.getPlayer(id)?.let { HexCardinalComponents.ALTIORA.sync(it) }
            }
        }
        HexImprove.init("Fabric")
    }
}
