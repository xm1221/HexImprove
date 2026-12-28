# HexImprove

[English](#english) | [简体中文](#简体中文)

---

## English

Lightweight server-side network optimization for **Hex Casting** (Fabric, Forge, NeoForge). No custom network protocol — clients do not need to install it.

### What It Fixes
- **Particle spray limit** (`ParticleSprayMixin`): per-dimension, per-tick cap on `MsgCastParticleS2C`.
- **Beep limit** (`OpBeepSpellMixin`): per-dimension, per-tick cap on `MsgBeepS2C` (keeps `GameEvent.NOTE_BLOCK_PLAY` intact for sculk sensors).
- **Cast & circle sound limit** (`StaffCastEnvMixin`, `CircleCastEnvMixin`): per-dimension, per-tick cap on vanilla `ServerLevel.playSound` calls.
- **Spiral pattern packets** (`PlayerBasedSpiralEnvMixin`): skips empty `MsgNewSpiralPatternsS2C` packets and caps non-empty ones per tick.
- **State sync coalescing** (`CapSyncersMixin` / Fabric CCA mixins): batches `Sentinel`, `Pigment`, and `Altiora` syncs to once per player per tick.

### Dependencies & Branches
Requires **Hex Casting**, **Architectury API**, and the loader's Kotlin runtime (`fabric-language-kotlin` / `kotlinforforge`).

| Branch | Minecraft | Loaders | JDK |
| --- | --- | --- | --- |
| `main` | `1.20.1` | Fabric + Forge | JDK 17 |
| `1.21` | `1.21.1` | Fabric + NeoForge | JDK 21 |

*(On `1.21`, unreleased Hex Casting & PAUCAL builds are fetched directly from BlameJared Jenkins CI.)*

### Configuration & Commands
Config file: `config/heximprove.json` (shared format across all loaders). Setting a negative budget disables the limit; `0` drops the packets.

JVM `-D` flags override the config file:
```text
-Dhexcasting.particlePacketsPerTick=32
-Dhexcasting.beepPacketsPerTick=16
-Dhexcasting.soundPacketsPerTick=16
-Dhexcasting.patternPacketsPerTick=32
```

Commands (OP level 2):
- `/heximprove status` — show active budgets and platform info
- `/heximprove reload` — reload `config/heximprove.json` (`-D` overrides still win)

### Build & Release
```bash
./gradlew build
```
Push a tag matching `modVersion` in `gradle.properties` (e.g. `v0.1.0+1.20.1` on `main`, `v0.1.0+1.21.1` on `1.21`) to trigger GitHub Releases automatically. Tags containing `-` (e.g. `v0.1.0-beta.1+1.20.1`) are marked as pre-releases.

### License
MIT

---

## 简体中文

面向 **Hex Casting（咒法学）** 的轻量服务端网络优化模组（支持 Fabric / Forge / NeoForge）。不引入自定义网络协议，纯服务端安装即可生效，客户端无需强制安装。

### 优化内容
- **粒子包限流**（`ParticleSprayMixin`）：按维度每 tick 限制 `MsgCastParticleS2C` 发包量。
- **Beep 限流**（`OpBeepSpellMixin`）：按维度每 tick 限制 `MsgBeepS2C` 发包量，保留 `GameEvent.NOTE_BLOCK_PLAY`（不影响幽匿感测体触发）。
- **施法与法阵音效限流**（`StaffCastEnvMixin`、`CircleCastEnvMixin`）：按维度每 tick 限制原版 `ServerLevel.playSound` 广播。
- **螺旋图案包优化**（`PlayerBasedSpiralEnvMixin`）：跳过空的 `MsgNewSpiralPatternsS2C`，并对非空包按维度每 tick 限流。
- **玩家状态同步合并**（`CapSyncersMixin` / Fabric CCA Mixin）：将 `Sentinel`、`Pigment`、`Altiora` 的同步合并为每玩家每 tick 一次（取最终状态）。

### 前置与分支
仅依赖 **Hex Casting**、**Architectury API** 以及对应加载器的 Kotlin 运行时（`fabric-language-kotlin` / `kotlinforforge`）。

| 分支 | Minecraft | 加载器 | JDK |
| --- | --- | --- | --- |
| `main` | `1.20.1` | Fabric + Forge | JDK 17 |
| `1.21` | `1.21.1` | Fabric + NeoForge | JDK 21 |

*（`1.21` 分支直接通过 BlameJared Jenkins CI 拉取未发布的 Hex Casting 与 PAUCAL 构建。）*

### 配置与命令
配置文件位于 `config/heximprove.json`（4 端格式一致）。阈值设为负数表示不限制，设为 `0` 表示完全拦截该类发包。

支持 JVM `-D` 参数覆盖：
```text
-Dhexcasting.particlePacketsPerTick=32
-Dhexcasting.beepPacketsPerTick=16
-Dhexcasting.soundPacketsPerTick=16
-Dhexcasting.patternPacketsPerTick=32
```

管理命令（OP 2 级）：
- `/heximprove status` — 查看当前生效阈值与平台信息
- `/heximprove reload` — 热重载 `config/heximprove.json`（`-D` 覆盖仍然优先）

### 构建与发布
```bash
./gradlew build
```
推送与 `gradle.properties` 中 `modVersion` 匹配的 tag（例如在 `main` 推 `v0.1.0+1.20.1`，在 `1.21` 推 `v0.1.0+1.21.1`）即可自动构建并发布 GitHub Release；带 `-` 的 tag（如 `v0.1.0-beta.1+1.20.1`）会自动标记为预发布。

### 协议
MIT
