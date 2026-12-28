package cn.xm1221.heximprove.api

import cn.xm1221.heximprove.HexImprove
import net.minecraft.server.MinecraftServer
import java.util.EnumMap
import java.util.UUID

/**
 * Coalesces per-player Hex Casting state syncs (Sentinel / Pigment / Altiora) to once per
 * server tick, flushing the latest value at `TickEvent.SERVER_POST`.
 */
object StateSyncCoalescer {
    enum class SyncKind {
        SENTINEL,
        PIGMENT,
        ALTIORA,
    }

    private val lock = Any()
    private val dirty: EnumMap<SyncKind, MutableSet<UUID>> = EnumMap(SyncKind::class.java)
    private val flushing: ThreadLocal<Boolean> = ThreadLocal.withInitial { false }

    @Volatile
    private var flusher: ((MinecraftServer, Map<SyncKind, Set<UUID>>) -> Unit)? = null

    init {
        for (kind in SyncKind.entries) {
            dirty[kind] = HashSet()
        }
    }

    @JvmStatic
    fun isFlushing(): Boolean = flushing.get()

    @JvmStatic
    fun setFlusher(handler: (MinecraftServer, Map<SyncKind, Set<UUID>>) -> Unit) {
        flusher = handler
    }

    @JvmStatic
    fun markDirty(playerId: UUID, kind: SyncKind) {
        synchronized(lock) {
            dirty.getOrPut(kind) { HashSet() }.add(playerId)
        }
    }

    @JvmStatic
    fun flush(server: MinecraftServer) {
        val handler = flusher ?: return
        val snapshot: EnumMap<SyncKind, Set<UUID>>
        var total = 0
        synchronized(lock) {
            var any = false
            for (set in dirty.values) {
                if (set.isNotEmpty()) {
                    any = true
                    break
                }
            }
            if (!any) {
                return
            }
            snapshot = EnumMap(SyncKind::class.java)
            for ((kind, set) in dirty) {
                if (set.isNotEmpty()) {
                    snapshot[kind] = HashSet(set)
                    total += set.size
                    set.clear()
                }
            }
        }

        val previous = flushing.get()
        flushing.set(true)
        try {
            handler(server, snapshot)
        } finally {
            flushing.set(previous)
        }

        if (HexImprove.LOGGER.isDebugEnabled && total > 0) {
            HexImprove.LOGGER.debug(
                "Flushed {} coalesced player state syncs (sentinel={}, pigment={}, altiora={})",
                total,
                snapshot[SyncKind.SENTINEL]?.size ?: 0,
                snapshot[SyncKind.PIGMENT]?.size ?: 0,
                snapshot[SyncKind.ALTIORA]?.size ?: 0,
            )
        }
    }

    @JvmStatic
    fun clearAll() {
        synchronized(lock) {
            for (set in dirty.values) {
                set.clear()
            }
        }
    }
}
