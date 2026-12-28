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

Reduces outbound network spam from looping or high-frequency hex casts. **Server-side only** — clients do not need to install it.

Download jars from [Releases](https://github.com/xm1221/HexImprove/releases).

> Branches: **`1.21`** (`1.21.1` Fabric + NeoForge) | **`main`** (`1.20.1` Fabric + Forge)

---

## Features

| What | Effect |
| --- | --- |
| Cast particles | Per-dimension, per-tick cap (default `32`) |
| Note (`OpBeep`) | Per-dimension, per-tick cap (default `16`; still triggers sculk sensors) |
| Cast & spell circle sounds | Per-dimension, per-tick cap (default `16`) |
| Floating patterns | Skips empty packets; caps non-empty packets per tick (default `32`) |
| Sentinel / Pigment / Altiora | Batches repeated syncs to once per player per tick |

---

## Requirements

| Loader | Required |
| --- | --- |
| **Fabric** | Fabric Loader `>=0.19.5`, Fabric Language Kotlin `>=1.13.7+kotlin.2.2.21`, Architectury API `>=13.0.8`, Hex Casting `>=0.12.0-devel` |
| **NeoForge** | NeoForge `>=21.1`, Kotlin for Forge `>=5`, Architectury API `>=13.0.8`, Hex Casting `>=0.12.0-devel` |

---

## Configuration

Edit `config/heximprove.json` and run `/heximprove reload` (OP level 2). Use `/heximprove status` to check active values.

- Negative value = unlimited
- `0` = drop all packets of that type

Optional JVM `-D` flags override the config file:

```text
-Dhexcasting.particlePacketsPerTick=32
-Dhexcasting.beepPacketsPerTick=16
-Dhexcasting.soundPacketsPerTick=16
-Dhexcasting.patternPacketsPerTick=32
```

---

## License

MIT
