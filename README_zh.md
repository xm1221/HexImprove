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

限制循环施法与高频施法产生的冗余视觉/音效包，并合并重复的玩家状态同步。**只需安装在服务端**，客户端无需安装。

前往 [Releases](https://github.com/xm1221/HexImprove/releases) 下载对应版本。

> 分支：**`1.21`**（`1.21.1` Fabric + NeoForge） | **`main`**（`1.20.1` Fabric + Forge）

---

## 功能

| 项目 | 效果 |
| --- | --- |
| 粒子效果 | 按维度每 tick 限流（默认 `32`） |
| 弹奏音符 | 按维度每 tick 限流（默认 `16`，仍正常触发幽匿感测体） |
| 施法与法术环音效 | 按维度每 tick 限流（默认 `16`） |
| 悬浮图案 | 跳过空包；非空包按维度每 tick 限流（默认 `32`） |
| 哨卫 / 染色剂 / 翱翔 | 合并为每玩家每 tick 同步一次 |

---

## 前置依赖

| 加载器 | 必选前置 |
| --- | --- |
| **Fabric** | Fabric Loader `>=0.19.5`、Fabric Language Kotlin `>=1.13.7+kotlin.2.2.21`、Architectury API `>=13.0.8`、Hex Casting `>=0.12.0-devel` |
| **NeoForge** | NeoForge `>=21.1`、Kotlin for Forge `>=5`、Architectury API `>=13.0.8`、Hex Casting `>=0.12.0-devel` |

---

## 配置与命令

修改 `config/heximprove.json` 后执行 `/heximprove reload`（OP 2 级）即可热重载，`/heximprove status` 查看当前生效值。

- 负数：不限制
- `0`：完全拦截该类发包

也支持用 JVM `-D` 参数覆盖配置文件：

```text
-Dhexcasting.particlePacketsPerTick=32
-Dhexcasting.beepPacketsPerTick=16
-Dhexcasting.soundPacketsPerTick=16
-Dhexcasting.patternPacketsPerTick=32
```

---

## License

MIT
