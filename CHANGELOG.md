# Changelog

All notable changes to HexImprove will be documented in this file.

## [Unreleased]

### Added
- Initial multi-loader project skeleton for Minecraft 1.20.1 (Fabric & Forge).
- Unified Gson config (`config/heximprove.json`) with JVM `-D` system property overrides and `/heximprove reload|status` command.
- `HexImproveMixinPlugin` for automatic mod-presence gating of optional addon compatibility mixins (`mixin.compat.<modid>.*`).
- Isolated `HexImproveCompat` registry with `hexal` optional integration placeholder.

### Changed
- Adopted Architectury API (`Platform`, `CommandRegistrationEvent`, Forge `EventBuses`) across common/fabric/forge, replacing `HexImprovePlatform` (`ServiceLoader`) and `CommandsMixin`.
