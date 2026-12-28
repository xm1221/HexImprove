<div align="center">

<img src="common/src/main/resources/assets/heximprove/icon.png" alt="HexImprove icon" width="128" />

# HexImprove

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-62B47A?style=flat-square)
![Loaders](https://img.shields.io/badge/Loaders-Fabric%20%7C%20NeoForge-4A90E2?style=flat-square)
![Hex Casting](https://img.shields.io/badge/Hex%20Casting-0.12.0--devel-8D6E63?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-lightgrey?style=flat-square)

**面向 Hex Casting（咒法学）的轻量服务端网络优化模组。**

[English](README.md) | 简体中文

</div>

针对循环施法时的大量视觉/音效包进行按维度每 tick 限流，并合并高频玩家状态同步。不引入自定义网络协议，纯服务端安装即可生效，客户端无需强制安装。

> 分支：**`1.21`**（`1.21.1` Fabric + NeoForge，当前） | **`main`**（`1.20.1` Fabric + Forge）

---

## 优化内容

| 目标 | Mixin | 行为 |
| --- | --- | --- |
| 粒子包（`MsgCastParticleS2C`） | `ParticleSprayMixin` | 按维度每 tick 限流 |
| 弹奏音符（`MsgBeepS2C`） | `OpBeepSpellMixin` | 按维度每 tick 限流（保留 `GameEvent.NOTE_BLOCK_PLAY`） |
| 施法与法术环音效（`playSound`） | `StaffCastEnvMixin` / `CircleCastEnvMixin` | 按维度每 tick 限流 |
| 悬浮图案包（`MsgNewSpiralPatternsS2C`） | `PlayerBasedSpiralEnvMixin` | 跳过空包；非空包按维度每 tick 限流 |
| 哨卫 / 染色剂 / 翱翔 | `CapSyncersMixin` / Fabric CCA Mixin | 合并为每玩家每 tick 同步一次 |

---

## 配置与命令

配置文件：`config/heximprove.json`（4 端格式一致）。负数表示不限制，`0` 表示完全拦截。

JVM `-D` 参数覆盖：

```text
-Dhexcasting.particlePacketsPerTick=32
-Dhexcasting.beepPacketsPerTick=16
-Dhexcasting.soundPacketsPerTick=16
-Dhexcasting.patternPacketsPerTick=32
```

管理命令（OP 2 级）：`/heximprove status`、`/heximprove reload`（`-D` 覆盖仍然优先）。

---

## 依赖

| 加载器 | 必选前置 |
| --- | --- |
| **Fabric** | Fabric Loader `>=0.19.5`、Fabric Language Kotlin `>=1.13.7+kotlin.2.2.21`、Architectury API `>=13.0.8`、Hex Casting `>=0.12.0-devel` |
| **NeoForge** | NeoForge `>=21.1`、Kotlin for Forge `>=5`、Architectury API `>=13.0.8`、Hex Casting `>=0.12.0-devel` |

---

## 构建与运行

需要 **JDK 21**。1.21.1 未发布的 Hex Casting 与 PAUCAL 构建直接通过 BlameJared Jenkins CI 拉取。

```powershell
# 构建 common / fabric / neoforge
.\gradlew.bat :common:build :fabric:build :neoforge:build

# 启动开发客户端
.\gradlew.bat :fabric:runClient
.\gradlew.bat :neoforge:runClient
```

发布包位于 `fabric/build/libs/heximprove-fabric-<version>.jar` 与 `neoforge/build/libs/heximprove-neoforge-<version>.jar`。

---

## 自动发版

推送形如 `v*` 的 tag（例如 `v0.1.0+1.21.1`）会自动触发 GitHub Actions：构建 Fabric / NeoForge 双端 jar 并创建对应 GitHub Release 附带发布包。

---

## License

MIT
