package cn.xm1221.heximprove.forge

import cn.xm1221.heximprove.HexImprove
import dev.architectury.platform.forge.EventBuses
import net.minecraftforge.fml.common.Mod
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(HexImprove.MOD_ID)
class ForgeHexImprove {
    init {
        EventBuses.registerModEventBus(HexImprove.MOD_ID, MOD_BUS)
        HexImprove.init("Forge")
    }
}
