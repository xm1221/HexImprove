<div align="center">

<img src="common/src/main/resources/assets/heximprove/icon.png" alt="HexImprove icon" width="128" />

# HexImprove

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-62B47A?style=flat-square)
![Loaders](https://img.shields.io/badge/Loaders-Fabric%20%7C%20NeoForge-4A90E2?style=flat-square)
![Hex Casting](https://img.shields.io/badge/Hex%20Casting-0.12.0--devel-8D6E63?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-lightgrey?style=flat-square)

**Lightweight server-side network optimization for Hex Casting.**

English | [简体中文](README_zh.md)

</div>

Caps high-frequency cosmetic/sound packets and coalesces repeated player state syncs during loop casts. No custom network protocol — clients do not need to install it.

> Branches: **`1.21`** (`1.21.1` Fabric + NeoForge, current) | **`main`** (`1.20.1` Fabric + Forge)

---

## What It Fixes

| Target | Mixin | Behavior |
| --- | --- | --- |
| `MsgCastParticleS2C` | `ParticleSprayMixin` | Per-dimension, per-tick cap |
| `MsgBeepS2C` | `OpBeepSpellMixin` | Per-dimension, per-tick cap (keeps `GameEvent.NOTE_BLOCK_PLAY`) |
| Cast & circle `playSound` | `StaffCastEnvMixin` / `CircleCastEnvMixin` | Per-dimension, per-tick cap |
| `MsgNewSpiralPatternsS2C` | `PlayerBasedSpiralEnvMixin` | Skips empty packets; per-dimension, per-tick cap for non-empty |
| `Sentinel` / `Pigment` / `Altiora` | `CapSyncersMixin` / Fabric CCA mixins | Coalesced to once per player per tick |

---

## Configuration & Commands

Config file: `config/heximprove.json` (shared format across all loaders). Negative = unlimited; `0` = drop all.

JVM `-D` overrides:

```text
-Dhexcasting.particlePacketsPerTick=32
-Dhexcasting.beepPacketsPerTick=16
-Dhexcasting.soundPacketsPerTick=16
-Dhexcasting.patternPacketsPerTick=32
```

Commands (OP level 2): `/heximprove status`, `/heximprove reload` (`-D` overrides still win).

---

## Dependencies

| Loader | Required |
| --- | --- |
| **Fabric** | Fabric Loader `>=0.19.5`, Fabric Language Kotlin `>=1.13.7+kotlin.2.2.21`, Architectury API `>=13.0.8`, Hex Casting `>=0.12.0-devel` |
| **NeoForge** | NeoForge `>=21.1`, Kotlin for Forge `>=5`, Architectury API `>=13.0.8`, Hex Casting `>=0.12.0-devel` |

---

## Build & Run

Requires **JDK 21**. Unreleased 1.21.1 Hex Casting & PAUCAL builds are fetched directly from BlameJared Jenkins CI.

```powershell
# Build common / fabric / neoforge
.\gradlew.bat :common:build :fabric:build :neoforge:build

# Launch dev client
.\gradlew.bat :fabric:runClient
.\gradlew.bat :neoforge:runClient
```

Release jars are written to `fabric/build/libs/heximprove-fabric-<version>.jar` and `neoforge/build/libs/heximprove-neoforge-<version>.jar`.

---

## Automated Releases

Pushing a `v*` tag (e.g. `v0.1.0+1.21.1`) triggers GitHub Actions to build both Fabric and NeoForge jars and publish a GitHub Release automatically.

---

## License

MIT
