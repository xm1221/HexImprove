package cn.xm1221.heximprove.forge

import at.petrak.hexcasting.forge.cap.CapSyncers
import cn.xm1221.heximprove.HexImprove
import cn.xm1221.heximprove.api.StateSyncCoalescer
import dev.architectury.platform.forge.EventBuses
import net.minecraftforge.fml.common.Mod
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(HexImprove.MOD_ID)
class ForgeHexImprove {
    init {
        EventBuses.registerModEventBus(HexImprove.MOD_ID, MOD_BUS)
        StateSyncCoalescer.setFlusher { server, dirty ->
            val players = server.playerList
            dirty[StateSyncCoalescer.SyncKind.SENTINEL]?.forEach { id ->
                players.getPlayer(id)?.let { CapSyncers.syncSentinel(it) }
            }
            dirty[StateSyncCoalescer.SyncKind.PIGMENT]?.forEach { id ->
                players.getPlayer(id)?.let { CapSyncers.syncPigment(it) }
            }
            dirty[StateSyncCoalescer.SyncKind.ALTIORA]?.forEach { id ->
                players.getPlayer(id)?.let { CapSyncers.syncAltiora(it) }
            }
        }
        HexImprove.init("Forge")
    }
}
