package cn.xm1221.heximprove.mixin;

import at.petrak.hexcasting.api.casting.ParticleSpray;
import at.petrak.hexcasting.api.pigment.FrozenPigment;
import at.petrak.hexcasting.common.msgs.MsgCastParticleS2C;
import cn.xm1221.heximprove.api.HexImporveCatcher;
import cn.xm1221.heximprove.api.PacketType;
import cn.xm1221.heximprove.config.HexImproveConfig;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ParticleSpray.class})
public class ParitcleSparyMixin {
    @WrapMethod(method = "sprayParticles")
    private void HexIm$sprayParticles(ServerLevel world, FrozenPigment color, Operation<Void> original) {
        if(HexImporveCatcher.read(PacketType.getPARITCLE()).size() <= HexImproveConfig.particlePacketsPerTick()){
            HexImporveCatcher.write(null,new MsgCastParticleS2C((ParticleSpray)(Object)this,color),world,PacketType.getPARITCLE());
            original.call(world, color);
        }
    }
}
