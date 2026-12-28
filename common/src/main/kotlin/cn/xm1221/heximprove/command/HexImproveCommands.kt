package cn.xm1221.heximprove.command

import cn.xm1221.heximprove.HexImprove
import cn.xm1221.heximprove.compat.HexImproveCompat
import cn.xm1221.heximprove.config.HexImproveConfig
import com.mojang.brigadier.CommandDispatcher
import net.minecraft.commands.CommandSourceStack
import net.minecraft.commands.Commands
import net.minecraft.network.chat.Component

object HexImproveCommands {
    @JvmStatic
    fun register(dispatcher: CommandDispatcher<CommandSourceStack>) {
        dispatcher.register(
            Commands.literal("heximprove")
                .requires { it.hasPermission(2) }
                .then(
                    Commands.literal("status").executes { ctx ->
                        sendStatus(ctx.source)
                        1
                    }
                )
                .then(
                    Commands.literal("reload").executes { ctx ->
                        HexImproveConfig.reload()
                        ctx.source.sendSuccess(
                            { Component.literal("[HexImprove] Reloaded ${HexImproveConfig.configPath.fileName} (-D overrides still apply).") },
                            true,
                        )
                        sendStatus(ctx.source)
                        1
                    }
                )
        )
    }

    private fun sendStatus(source: CommandSourceStack) {
        val compat = HexImproveCompat.activeModIds().ifEmpty { listOf("none") }.joinToString(", ")
        val summary = buildString {
            append("[HexImprove] platform=").append(HexImprove.platformName)
            append(", compat=[").append(compat).append("]\n")
            append("  HexCasting: particleBudget=").append(HexImproveConfig.particlePacketsPerTick())
            append(", beepBudget=").append(HexImproveConfig.beepPacketsPerTick())
            append(", soundBudget=").append(HexImproveConfig.soundPacketsPerTick())
            append(", patternBudget=").append(HexImproveConfig.patternPacketsPerTick())
            append(", skipEmptySpiral=").append(HexImproveConfig.skipEmptySpiralPackets())
            append(", coalesceCapSync=").append(HexImproveConfig.coalescePlayerStateSync())
            append("\n  Hexal: enabled=").append(HexImproveConfig.hexalEnabled())
            append(", lineMaxPoints=").append(HexImproveConfig.hexalParticleLineMaxPoints())
            append(", lineBudget=").append(HexImproveConfig.hexalParticleLinePacketsPerTick())
            append(", singleBudget=").append(HexImproveConfig.hexalSingleParticlePacketsPerTick())
        }
        source.sendSuccess({ Component.literal(summary) }, false)
    }
}
