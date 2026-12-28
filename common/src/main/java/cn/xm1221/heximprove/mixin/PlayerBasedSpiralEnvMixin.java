package cn.xm1221.heximprove.mixin;

import at.petrak.hexcasting.api.casting.eval.env.PlayerBasedCastEnv;
import at.petrak.hexcasting.api.casting.eval.env.PlayerBasedSpiralPatternCastEnv;
import at.petrak.hexcasting.api.casting.eval.vm.CastingImage;
import at.petrak.hexcasting.api.casting.math.HexPattern;
import cn.xm1221.heximprove.api.HexImprovePacketLimiter;
import cn.xm1221.heximprove.api.PacketType;
import cn.xm1221.heximprove.config.HexImproveConfig;
import java.util.Set;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerBasedSpiralPatternCastEnv.class)
public abstract class PlayerBasedSpiralEnvMixin extends PlayerBasedCastEnv {
    @Shadow(remap = false)
    @Final
    private Set<HexPattern> castPatterns;

    protected PlayerBasedSpiralEnvMixin(ServerPlayer caster, InteractionHand castingHand) {
        super(caster, castingHand);
    }

    @Inject(
            method = "postCast",
            at = @At(
                    value = "NEW",
                    target = "(Ljava/util/UUID;Ljava/util/List;I)Lat/petrak/hexcasting/common/msgs/MsgNewSpiralPatternsS2C;"
            ),
            cancellable = true,
            remap = false
    )
    private void heximprove$limitSpiralPackets(CastingImage image, CallbackInfo ci) {
        if ((HexImproveConfig.skipEmptySpiralPackets() && this.castPatterns.isEmpty())
                || !HexImprovePacketLimiter.tryAcquire(this.world, PacketType.PATTERN, HexImproveConfig.patternPacketsPerTick())) {
            this.castPatterns.clear();
            ci.cancel();
        }
    }
}
