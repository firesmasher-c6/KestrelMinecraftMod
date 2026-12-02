# Kestrel

**A client-side Fabric performance mod that lets you control what your game renders.**

Kestrel helps reduce rendering work in busy areas by letting you limit visible entities, dropped items, particles, and block entities. Tune each option to suit your setup, or choose a preset and get playing.

## Features

- **Entity controls:** Set render-distance and visible-count limits for players, hostile and passive mobs, dropped items, XP orbs, projectiles, decorations, and other entities.
- **Smart culling:** Limit crowds and duplicate entity types, or hide small entities beyond a chosen distance.
- **Dropped-item stacking:** Visually merge identical nearby item stacks. Pickup behavior and item counts are unchanged.
- **Block-entity distance:** Limit rendering of chests, signs, banners, and other block entities.
- **Particle controls:** Cull distant particles and set a per-tick particle budget.
- **Video overrides:** Optionally lower particle detail, disable clouds or entity shadows, and adjust biome blend and entity distance. Kestrel restores your original settings when disabled or when the game closes normally.
- **FPS options:** Set separate FPS caps for menus and an unfocused game window.
- **Adaptive render distance:** Optionally lower render distance when FPS falls below your target, then raise it again when performance recovers.
- **Presets and configuration:** Choose Balanced, Performance, or Maximum, or configure options in the Cloth Config screen.
- **Live stats and commands:** Check FPS and culling counts, toggle Kestrel, reload configuration, open settings, or apply a preset.

## Client-side behavior

Kestrel is a client-side mod; it does not need to be installed on a server. Culling only affects what your client draws. Hidden entities still exist, tick, and behave normally, so a hidden mob can still attack you and hidden players remain present in the world. Server rules can vary, so check the rules of servers you play on.

## Requirements

- Minecraft **1.21.11**
- Fabric Loader **0.18.2 or newer**
- Fabric API for Minecraft 1.21.11
- Cloth Config API for Minecraft 1.21.11
- Java **21 or newer**
- Mod Menu **17.0.0 or newer** *(optional; recommended for an in-game config button)*

Kestrel currently targets Minecraft 1.21.11.

## Installation

1. Install Fabric for Minecraft 1.21.11.
2. Download Kestrel and the required dependencies.
3. Place the Kestrel JAR, Fabric API, and Cloth Config API in your Minecraft `mods` folder.
4. Launch the Fabric 1.21.11 profile.

Install Mod Menu as well if you want to open Kestrel's configuration from the Mods screen. You can also use the config keybind or run `/kestrel config`.

## Getting started

Open the configuration screen and choose **Balanced**, **Performance**, or **Maximum** under **Apply preset on save**. To tune settings yourself, adjust the limits for the entity categories that matter most to you. Changes are saved to `config/kestrel.json`.

Available commands:

- `/kestrel stats` — view FPS, entity counts, and particles blocked.
- `/kestrel toggle` — enable or disable Kestrel.
- `/kestrel reload` — reload `config/kestrel.json`.
- `/kestrel config` — open the configuration screen.
- `/kestrel preset <balanced|performance|maximum>` — apply a preset.

Performance gains depend on your hardware, settings, and the number of entities and particles being rendered. Scenes with few entities may see little difference. Start with gentle settings and increase culling gradually, especially for hostile mobs.

## Links

- [Source code and issue tracker](https://github.com/firesmasher-c6/KestrelMinecraftMod)
- [Changelog](CHANGELOG.md)
