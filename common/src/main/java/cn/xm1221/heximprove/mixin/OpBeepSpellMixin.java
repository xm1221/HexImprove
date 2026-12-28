package cn.xm1221.heximprove.mixin;

import at.petrak.hexcasting.xplat.IXplatAbstractions;
import cn.xm1221.heximprove.api.HexImprovePacketLimiter;
import cn.xm1221.heximprove.api.PacketType;
import cn.xm1221.heximprove.config.HexImproveConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "at.petrak.hexcasting.common.casting.actions.spells.OpBeep$Spell", remap = false)
public abstract class OpBeepSpellMixin {
    @WrapOperation(
            method = "cast(Lat/petrak/hexcasting/api/casting/eval/CastingEnvironment;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lat/petrak/hexcasting/xplat/IXplatAbstractions;sendPacketNear(Lnet/minecraft/world/phys/Vec3;DLnet/minecraft/server/level/ServerLevel;Lnet/minecraft/network/protocol/common/custom/CustomPacketPayload;)V",
                    remap = true
            ),
            remap = false
    )
    private void heximprove$limitBeepPacket(
            IXplatAbstractions xplat,
            Vec3 pos,
            double radius,
            ServerLevel level,
            CustomPacketPayload payload,
            Operation<Void> original
    ) {
        if (HexImprovePacketLimiter.tryAcquire(level, PacketType.BEEP, HexImproveConfig.beepPacketsPerTick())) {
            original.call(xplat, pos, radius, level, payload);
        }
    }
}
