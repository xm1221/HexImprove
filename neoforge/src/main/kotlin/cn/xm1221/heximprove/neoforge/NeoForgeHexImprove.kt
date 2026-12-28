package cn.xm1221.heximprove.neoforge

import at.petrak.hexcasting.forge.cap.CapSyncers
import cn.xm1221.heximprove.HexImprove
import cn.xm1221.heximprove.api.StateSyncCoalescer
import net.neoforged.fml.common.Mod

@Mod(HexImprove.MOD_ID)
object NeoForgeHexImprove {
    init {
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
        HexImprove.init("NeoForge")
    }
}
