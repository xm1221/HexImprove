package cn.xm1221.heximprove.fabric

import cn.xm1221.heximprove.HexImprove
import net.fabricmc.api.ModInitializer

object FabricHexImprove : ModInitializer {
    override fun onInitialize() {
        HexImprove.init("Fabric")
    }
}
