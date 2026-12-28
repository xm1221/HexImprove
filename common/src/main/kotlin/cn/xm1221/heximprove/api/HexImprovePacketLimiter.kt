package cn.xm1221.heximprove.api

import cn.xm1221.heximprove.HexImprove
import net.minecraft.server.level.ServerLevel
import java.util.EnumMap
import java.util.WeakHashMap

/**
 * Per-level, per-tick packet budget tracker.
 *
 * Stores only integer counters (no captured packet objects or player references) and is reset
 * at the end of every server tick and cleared on server stop.
 */
object HexImprovePacketLimiter {
    private class Counter(
        var allowed: Int = 0,
        var dropped: Int = 0,
    )

    private val lock = Any()
    private val counters: MutableMap<ServerLevel, EnumMap<PacketType, Counter>> = WeakHashMap()

    /**
     * Attempts to consume one slot from the current tick's budget for [type] in [level].
     *
     * - [budget] < 0: unlimited (always allowed, not counted).
     * - [budget] == 0: disabled (always dropped).
     * - [budget] > 0: allows up to [budget] calls per level per tick.
     */
    @JvmStatic
    fun tryAcquire(level: ServerLevel, type: PacketType, budget: Int): Boolean {
        if (budget < 0) {
            return true
        }
        synchronized(lock) {
            val byType = counters.getOrPut(level) { EnumMap(PacketType::class.java) }
            val counter = byType.getOrPut(type) { Counter() }
            if (counter.allowed >= budget) {
                counter.dropped++
                return false
            }
            counter.allowed++
            return true
        }
    }

    @JvmStatic
    fun allowedCount(level: ServerLevel, type: PacketType): Int = synchronized(lock) {
        counters[level]?.get(type)?.allowed ?: 0
    }

    @JvmStatic
    fun droppedCount(level: ServerLevel, type: PacketType): Int = synchronized(lock) {
        counters[level]?.get(type)?.dropped ?: 0
    }

    /**
     * Emits an aggregated debug summary for any throttled packets and resets all counters.
     * Should be called once at the end of each server tick.
     */
    @JvmStatic
    fun flushAndReset() {
        val logDebug = HexImprove.LOGGER.isDebugEnabled
        synchronized(lock) {
            if (counters.isEmpty()) {
                return
            }
            for ((level, byType) in counters) {
                for ((type, counter) in byType) {
                    if (logDebug && counter.dropped > 0) {
                        HexImprove.LOGGER.debug(
                            "Dropped {} {} packets in {} this tick (allowed={})",
                            counter.dropped,
                            type.id,
                            level.dimension().location(),
                            counter.allowed,
                        )
                    }
                    counter.allowed = 0
                    counter.dropped = 0
                }
            }
        }
    }

    @JvmStatic
    fun clearAll() {
        synchronized(lock) {
            counters.clear()
        }
    }
}
