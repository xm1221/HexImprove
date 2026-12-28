package cn.xm1221.heximprove.config

import cn.xm1221.heximprove.HexImprove
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dev.architectury.platform.Platform
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path

/**
 * Unified JSON configuration (`config/heximprove.json`) with JVM `-D` system property overrides.
 *
 * Uses Minecraft's bundled Gson so all 4 loader targets share an identical format with zero extra
 * runtime dependencies.
 */
object HexImproveConfig {
    private const val FILE_NAME = "heximprove.json"
    private val GSON: Gson = GsonBuilder().setPrettyPrinting().create()

    @Volatile
    private var data: ConfigData = ConfigData()

    val configPath: Path
        get() = Platform.getConfigFolder().resolve(FILE_NAME)

    val current: ConfigData
        get() = data

    @Synchronized
    fun load(): ConfigData {
        val path = configPath
        if (!Files.exists(path)) {
            data = ConfigData()
            save(data)
            return data
        }

        return try {
            val raw = Files.readString(path, StandardCharsets.UTF_8)
            val parsed = GSON.fromJson(raw, ConfigData::class.java) ?: ConfigData()
            data = parsed
            // Rewrite cleanly so newly added fields appear in existing config files.
            save(parsed)
            parsed
        } catch (ex: Exception) {
            HexImprove.LOGGER.error("Failed to parse {}, falling back to defaults", path, ex)
            data = ConfigData()
            data
        }
    }

    @Synchronized
    fun reload(): ConfigData = load()

    @Synchronized
    fun save(config: ConfigData = data) {
        val path = configPath
        try {
            Files.createDirectories(path.parent)
            Files.writeString(path, GSON.toJson(config) + "\n", StandardCharsets.UTF_8)
        } catch (ex: Exception) {
            HexImprove.LOGGER.error("Failed to write {}", path, ex)
        }
    }

    // --- Effective values (JVM -D properties take precedence over config/heximprove.json) ---

    @JvmStatic
    fun particlePacketsPerTick(): Int {
        if (!data.hexCasting.limitParticlePackets) return -1
        return readIntProperty("hexcasting.particlePacketsPerTick", data.hexCasting.particlePacketsPerTick)
    }

    @JvmStatic
    fun beepPacketsPerTick(): Int {
        if (!data.hexCasting.limitBeepPackets) return -1
        return readIntProperty("hexcasting.beepPacketsPerTick", data.hexCasting.beepPacketsPerTick)
    }

    @JvmStatic
    fun soundPacketsPerTick(): Int {
        if (!data.hexCasting.limitSoundPackets) return -1
        return readIntProperty("hexcasting.soundPacketsPerTick", data.hexCasting.soundPacketsPerTick)
    }

    @JvmStatic
    fun patternPacketsPerTick(): Int {
        if (!data.hexCasting.limitPatternPackets) return -1
        return readIntProperty("hexcasting.patternPacketsPerTick", data.hexCasting.patternPacketsPerTick)
    }

    @JvmStatic
    fun skipEmptySpiralPackets(): Boolean = data.hexCasting.skipEmptySpiralPackets

    @JvmStatic
    fun coalescePlayerStateSync(): Boolean = data.hexCasting.coalescePlayerStateSync

    @JvmStatic
    fun hexalEnabled(): Boolean = data.hexal.enabled

    @JvmStatic
    fun hexalParticleLineMaxPoints(): Int {
        if (!data.hexal.enabled) return -1
        return readIntProperty("hexal.particleLineMaxPoints", data.hexal.particleLineMaxPoints)
    }

    @JvmStatic
    fun hexalParticleLinePacketsPerTick(): Int {
        if (!data.hexal.enabled) return -1
        return readIntProperty("hexal.particleLinePacketsPerTick", data.hexal.particleLinePacketsPerTick)
    }

    @JvmStatic
    fun hexalSingleParticlePacketsPerTick(): Int {
        if (!data.hexal.enabled) return -1
        return readIntProperty("hexal.singleParticlePacketsPerTick", data.hexal.singleParticlePacketsPerTick)
    }

    private fun readIntProperty(key: String, fallback: Int): Int {
        val raw = System.getProperty(key) ?: return fallback
        return raw.trim().toIntOrNull() ?: fallback
    }

    data class ConfigData(
        val hexCasting: HexCastingSection = HexCastingSection(),
        val hexal: HexalSection = HexalSection(),
    )

    data class HexCastingSection(
        val limitParticlePackets: Boolean = true,
        val particlePacketsPerTick: Int = 32,
        val limitBeepPackets: Boolean = true,
        val beepPacketsPerTick: Int = 16,
        val limitSoundPackets: Boolean = true,
        val soundPacketsPerTick: Int = 16,
        val limitPatternPackets: Boolean = true,
        val patternPacketsPerTick: Int = 32,
        val skipEmptySpiralPackets: Boolean = true,
        val coalescePlayerStateSync: Boolean = true,
    )

    data class HexalSection(
        val enabled: Boolean = true,
        val particleLineMaxPoints: Int = 256,
        val particleLinePacketsPerTick: Int = 8,
        val singleParticlePacketsPerTick: Int = 32,
    )
}
