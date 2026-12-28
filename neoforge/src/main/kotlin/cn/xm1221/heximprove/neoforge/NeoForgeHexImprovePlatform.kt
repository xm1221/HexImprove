package cn.xm1221.heximprove.neoforge

import cn.xm1221.heximprove.HexImprovePlatform
import net.neoforged.fml.ModList
import net.neoforged.fml.loading.FMLPaths
import java.nio.file.Path

class NeoForgeHexImprovePlatform : HexImprovePlatform {
    override val platformName: String = "NeoForge 1.21.1"

    override val configDir: Path
        get() = FMLPaths.CONFIGDIR.get()

    override fun isModLoaded(modId: String): Boolean =
        ModList.get().isLoaded(modId)
}
