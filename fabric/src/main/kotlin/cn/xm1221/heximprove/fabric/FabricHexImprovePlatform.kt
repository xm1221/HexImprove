package cn.xm1221.heximprove.fabric

import cn.xm1221.heximprove.HexImprovePlatform
import net.fabricmc.loader.api.FabricLoader
import java.nio.file.Path

class FabricHexImprovePlatform : HexImprovePlatform {
    override val platformName: String = "Fabric 1.20.1"

    override val configDir: Path
        get() = FabricLoader.getInstance().configDir

    override fun isModLoaded(modId: String): Boolean =
        FabricLoader.getInstance().isModLoaded(modId)
}
