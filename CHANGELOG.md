# Changelog

All notable changes to HexImprove will be documented in this file.

## [Unreleased]

### Added
- Initial multi-loader project skeleton for Minecraft 1.21.1 (Fabric & NeoForge) with direct BlameJared Jenkins CI Ivy resolution for Hex Casting and PAUCAL.
- Zero extra runtime dependencies beyond Hex Casting.
- Unified Gson config (`config/heximprove.json`) with JVM `-D` system property overrides and `/heximprove reload|status` command.
- `HexImproveMixinPlugin` for automatic mod-presence gating of optional addon compatibility mixins (`mixin.compat.<modid>.*`).
- NeoForge build-time guard ensuring Fabric intermediary refmaps are stripped from the NeoForge jar.
