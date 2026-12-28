package cn.xm1221.heximprove.mixin;

import at.petrak.hexcasting.api.casting.ParticleSpray;
import at.petrak.hexcasting.api.pigment.FrozenPigment;
import cn.xm1221.heximprove.api.HexImprovePacketLimiter;
import cn.xm1221.heximprove.api.PacketType;
import cn.xm1221.heximprove.config.HexImproveConfig;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ParticleSpray.class)
public abstract class ParticleSprayMixin {
    @WrapMethod(method = "sprayParticles", remap = false)
    private void heximprove$sprayParticles(ServerLevel world, FrozenPigment color, Operation<Void> original) {
        if (HexImprovePacketLimiter.tryAcquire(world, PacketType.PARTICLE, HexImproveConfig.particlePacketsPerTick())) {
            original.call(world, color);
        }
    }
}
