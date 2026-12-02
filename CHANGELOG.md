# Changelog

All notable changes to **Kestrel** are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added
- Configurable block entity render distance limit, with Balanced, Performance and Maximum preset values.

### Planned
- Per-entity-type allow/deny lists.
- Optional line-of-sight (behind-walls) culling.
- Optional count label on merged dropped items.

## [1.0.0] - 2026-12-02

### Added
- Initial release for Minecraft **1.21.11** (Fabric, Java 21, Mojang mappings).
- Client-side entity culling hooked into `EntityRenderDispatcher#shouldRender`.
- Eight entity categories, each with independent settings: **Players**, **Hostile Mobs**,
  **Passive Mobs**, **Dropped Items**, **XP Orbs**, **Projectiles**, **Armor Stands & Frames**, **Other Entities**.
- Per-category **max distance in chunks**, **max rendered count** (nearest first) and **hide completely** switch.
- **Dropped item stacking**: identical nearby items are merged into a single rendered item.
- **Smart culling**: crowd limit per block, per-type limit and small-entity distance.
- **Particle culling**: drops far-away particles and enforces a per-tick particle budget.
- **Video overrides** (restored automatically when Kestrel is disabled or the game closes):
  particle level, clouds, entity shadows, biome blend radius, entity distance scaling.
- **FPS limiter**: separate FPS caps for an unfocused window and for the title screen / menus.
- **Adaptive render distance** (opt-in): lowers render distance when FPS drops under a target, restores it when there is headroom.
- **Presets**: Balanced, Performance and Maximum FPS.
- **Client commands**: `/kestrel stats`, `/kestrel toggle`, `/kestrel reload`, `/kestrel config`, `/kestrel preset <balanced|performance|maximum>`.
- Live stats (entities seen / hidden per category, particles blocked, FPS).
- Exemptions: named entities, glowing entities, and vehicles / riding companions.
- Configurable culling update interval (1-20 ticks).
- Cloth Config screen with multiple tabs, reachable through Mod Menu or a keybind.
- Keybinds (unbound by default): toggle Kestrel, open config.
- JSON config at `config/kestrel.json`.
- Optional mixins (particles, frame counter) use `require = 0`, so a mapping mismatch disables only that feature.
- GitHub Actions workflows for build verification and tagged releases.

[Unreleased]: https://github.com/firesmasher-c6/KestrelMinecraftMod/compare/v1.0.0...HEAD
[1.0.0]: https://github.com/firesmasher-c6/KestrelMinecraftMod/releases/tag/v1.0.0
