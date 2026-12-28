package cn.xm1221.heximprove.neoforge.mixin;

import at.petrak.hexcasting.forge.cap.CapSyncers;
import cn.xm1221.heximprove.api.StateSyncCoalescer;
import cn.xm1221.heximprove.config.HexImproveConfig;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = CapSyncers.class, remap = false)
public abstract class CapSyncersMixin {
    @Inject(method = "syncSentinel", at = @At("HEAD"), cancellable = true)
    private static void heximprove$coalesceSentinel(ServerPlayer player, CallbackInfo ci) {
        if (HexImproveConfig.coalescePlayerStateSync() && !StateSyncCoalescer.isFlushing()) {
            StateSyncCoalescer.markDirty(player.getUUID(), StateSyncCoalescer.SyncKind.SENTINEL);
            ci.cancel();
        }
    }

    @Inject(method = "syncPigment", at = @At("HEAD"), cancellable = true)
    private static void heximprove$coalescePigment(ServerPlayer player, CallbackInfo ci) {
        if (HexImproveConfig.coalescePlayerStateSync() && !StateSyncCoalescer.isFlushing()) {
            StateSyncCoalescer.markDirty(player.getUUID(), StateSyncCoalescer.SyncKind.PIGMENT);
            ci.cancel();
        }
    }

    @Inject(method = "syncAltiora", at = @At("HEAD"), cancellable = true)
    private static void heximprove$coalesceAltiora(ServerPlayer player, CallbackInfo ci) {
        if (HexImproveConfig.coalescePlayerStateSync() && !StateSyncCoalescer.isFlushing()) {
            StateSyncCoalescer.markDirty(player.getUUID(), StateSyncCoalescer.SyncKind.ALTIORA);
            ci.cancel();
        }
    }
}
