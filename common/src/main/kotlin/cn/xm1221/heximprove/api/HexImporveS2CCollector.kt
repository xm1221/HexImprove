package cn.xm1221.heximprove.api

import cn.xm1221.heximprove.HexImprove
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.entity.player.Player

class HexImporveCatcher {
    data class CapturedPacket(val player: Player?, val packet: CustomPacketPayload, val level: ServerLevel?) {
        fun call(){
            HexImprove.LOGGER.info("capturing packet $packet form $player , $level")
        }
    }

    companion object {
        @JvmStatic
        val PACKETS: MutableMap<PacketType, MutableList<CapturedPacket>> = mutableMapOf()

        @JvmStatic
        fun read(type: PacketType):List<CapturedPacket>{
            return PACKETS.getOrDefault(type, mutableListOf()).toList()
        }

        @JvmStatic
        fun write(player: Player?, packet: CustomPacketPayload, level: ServerLevel?,type: PacketType){
            PACKETS.getOrPut(type) { mutableListOf() }.add(CapturedPacket(player, packet, level))
        }

        @JvmStatic
        fun call(type: PacketType){
            HexImprove.LOGGER.info("capturing packet $type :")
            var n : Int = 0
            PACKETS[type]?.forEach { it ->
                it.call()
                n+=1
            }
            HexImprove.LOGGER.info("captured $n packets")
        }

        @JvmStatic
        fun clear(type: PacketType){
            PACKETS[type]?.clear()
        }

        @JvmStatic
        fun clearALL(){
            PACKETS.clear()
        }

    }
}