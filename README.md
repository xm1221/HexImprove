# HexImprove

Hex Casting（咒法学）性能优化与体验改进模组。

## 特性与设计原则

- **零额外硬前置**：仅硬性依赖 Hex Casting 本体（以及咒法学本身所需的 Kotlin 运行时）；不依赖 Architectury API、Cloth Config、MieLib。
- **服务端单边友好**：不引入自定义网络包协议，纯服务端安装即可生效，客户端无需强制安装。
- **可选联动隔离**：针对 Hexal 等附属模组的修复以可选联动实现，通过 `HexImproveMixinPlugin` 在类加载前按 `modid` 自动开关，未安装对应附属时零加载、零崩溃。
- **统一配置**：使用 `config/heximprove.json`（Gson，4 端格式完全一致），支持 JVM `-D` 启动参数覆盖与 `/heximprove reload` 热重载。

## 分支说明

| 分支 | Minecraft 版本 | 支持加载器 | Gradle JDK |
|---|---|---|---|
| `main`（当前） | `1.20.1` | Fabric + Forge | JDK 17 |
| `1.21` | `1.21.1` | Fabric + NeoForge | JDK 21 |

## 本地构建

```bash
# 确保使用 JDK 17 运行 Gradle（1.20.1 / Loom 1.9）
./gradlew build
```

构建产物位于：
- `fabric/build/libs/heximprove-fabric-*.jar`
- `forge/build/libs/heximprove-forge-*.jar`
- `build/ciArtifacts/`

## 配置与 JVM 参数覆盖

配置文件位于 `config/heximprove.json`。若设置了同名 JVM `-D` 参数，则 `-D` 参数优先（兼容 `修复补丁` 的启动参数习惯）：

```text
-Dhexcasting.particlePacketsPerTick=32
-Dhexcasting.beepPacketsPerTick=16
-Dhexal.particleLineMaxPoints=256
-Dhexal.particleLinePacketsPerTick=8
-Dhexal.singleParticlePacketsPerTick=32
```

游戏内管理命令（OP 权限 2 级）：
- `/heximprove status` — 查看当前生效配置与已启用联动模块
- `/heximprove reload` — 重新读取 `config/heximprove.json`（仍保留 `-D` 覆盖）
