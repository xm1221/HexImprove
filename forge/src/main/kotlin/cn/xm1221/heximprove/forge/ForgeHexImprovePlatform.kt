package cn.xm1221.heximprove.forge

import cn.xm1221.heximprove.HexImprovePlatform
import net.minecraftforge.fml.ModList
import net.minecraftforge.fml.loading.FMLPaths
import java.nio.file.Path

class ForgeHexImprovePlatform : HexImprovePlatform {
    override val platformName: String = "Forge 1.20.1"

    override val configDir: Path
        get() = FMLPaths.CONFIGDIR.get()

    override fun isModLoaded(modId: String): Boolean =
        ModList.get().isLoaded(modId)
}
