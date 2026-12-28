package cn.xm1221.heximprove.mixin;

import at.petrak.hexcasting.api.casting.eval.env.StaffCastEnv;
import cn.xm1221.heximprove.api.HexImprovePacketLimiter;
import cn.xm1221.heximprove.api.PacketType;
import cn.xm1221.heximprove.config.HexImproveConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(StaffCastEnv.class)
public abstract class StaffCastEnvMixin {
    @WrapOperation(
            method = "postExecution",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;playSound(Lnet/minecraft/world/entity/player/Player;DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"
            )
    )
    private void heximprove$limitStaffSound(
            ServerLevel level,
            Player player,
            double x,
            double y,
            double z,
            SoundEvent sound,
            SoundSource source,
            float volume,
            float pitch,
            Operation<Void> original
    ) {
        if (HexImprovePacketLimiter.tryAcquire(level, PacketType.SOUND, HexImproveConfig.soundPacketsPerTick())) {
            original.call(level, player, x, y, z, sound, source, volume, pitch);
        }
    }
}
