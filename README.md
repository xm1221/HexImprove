# HexImprove (1.21.1)

Hex Casting（咒法学）性能优化与体验改进模组。

## 特性与设计原则

- **零额外硬前置**：仅硬性依赖 Hex Casting 本体（以及咒法学本身所需的 Kotlin 运行时）；不依赖 Architectury API、Cloth Config、MieLib。
- **直连 CI 拉取未发布前置**：1.21.1 的 Hex Casting（`ci.blamejared.com/job/petrakat/job/Hexcasting/job/1.21/`）与 PAUCAL（`ci.blamejared.com/job/petrakat/job/PAUCAL/job/1.21/`）均通过 Gradle Ivy 仓库直接拉取，无需往仓库塞大体积本地 jar。
- **服务端单边友好**：不引入自定义网络包协议，纯服务端安装即可生效，客户端无需强制安装。
- **可选联动隔离**：针对 Hexal 等附属模组的修复以可选联动实现，通过 `HexImproveMixinPlugin` 在类加载前按 `modid` 自动开关，未安装对应附属时零加载、零崩溃。
- **统一配置**：使用 `config/heximprove.json`（Gson，4 端格式完全一致），支持 JVM `-D` 启动参数覆盖与 `/heximprove reload` 热重载。

## 分支说明

| 分支 | Minecraft 版本 | 支持加载器 | Gradle JDK |
|---|---|---|---|
| `main` | `1.20.1` | Fabric + Forge | JDK 17 |
| `1.21`（当前） | `1.21.1` | Fabric + NeoForge | JDK 21 |

## 本地构建

```bash
# 确保使用 JDK 21 运行 Gradle（1.21.1 / Loom 1.13）
./gradlew build
```

如需升级 1.21.1 Hex Casting / PAUCAL 的 CI 构建号，修改 `gradle.properties` 中的 `hexcastingCiBuild` / `paucalCiBuild` 以及 `gradle/libs.versions.toml` 中的对应版本号即可。

构建产物位于：
- `fabric/build/libs/heximprove-fabric-*.jar`
- `neoforge/build/libs/heximprove-neoforge-*.jar`
- `build/ciArtifacts/`
