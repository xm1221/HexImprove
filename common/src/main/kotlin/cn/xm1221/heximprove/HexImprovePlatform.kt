package cn.xm1221.heximprove

import java.nio.file.Path
import java.util.ServiceLoader

/**
 * Lightweight loader abstraction backed by Java [ServiceLoader], avoiding any runtime dependency
 * on Architectury API.
 */
interface HexImprovePlatform {
    val platformName: String
    val configDir: Path

    fun isModLoaded(modId: String): Boolean

    companion object {
        @JvmStatic
        val INSTANCE: HexImprovePlatform by lazy {
            ServiceLoader.load(HexImprovePlatform::class.java)
                .findFirst()
                .orElseThrow {
                    IllegalStateException("Failed to load HexImprovePlatform service implementation")
                }
        }
    }
}
