package cn.xm1221.heximprove.fabric.mixin;

import at.petrak.hexcasting.fabric.cc.CCFavoredPigment;
import cn.xm1221.heximprove.api.StateSyncCoalescer;
import cn.xm1221.heximprove.config.HexImproveConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = CCFavoredPigment.class, remap = false)
public abstract class CCFavoredPigmentMixin {
    @WrapOperation(
            method = "setPigment",
            at = @At(
                    value = "INVOKE",
                    target = "Ldev/onyxstudios/cca/api/v3/component/ComponentKey;sync(Ljava/lang/Object;)V"
            )
    )
    private void heximprove$coalescePigmentSync(ComponentKey<?> key, Object provider, Operation<Void> original) {
        if (provider instanceof ServerPlayer player
                && HexImproveConfig.coalescePlayerStateSync()
                && !StateSyncCoalescer.isFlushing()) {
            StateSyncCoalescer.markDirty(player.getUUID(), StateSyncCoalescer.SyncKind.PIGMENT);
            return;
        }
        original.call(key, provider);
    }
}
