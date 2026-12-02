<div align="center">

# 🦅 Kestrel

**A client-side Fabric mod that boosts your FPS by rendering less of what you don't need to see.**

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.11-62B47A?style=for-the-badge&logo=minecraft&logoColor=white)](https://www.minecraft.net/)
[![Fabric](https://img.shields.io/badge/Mod%20Loader-Fabric-DBD0B4?style=for-the-badge)](https://fabricmc.net/)
[![Environment](https://img.shields.io/badge/Environment-Client--side-blue?style=for-the-badge)](#-what-is-kestrel)
[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://adoptium.net/)

[![Build](https://img.shields.io/github/actions/workflow/status/firesmasher-c6/KestrelMinecraftMod/build.yml?branch=main&style=flat-square&logo=githubactions&logoColor=white&label=build)](https://github.com/firesmasher-c6/KestrelMinecraftMod/actions/workflows/build.yml)
[![Release](https://img.shields.io/github/v/release/firesmasher-c6/KestrelMinecraftMod?style=flat-square&logo=github)](https://github.com/firesmasher-c6/KestrelMinecraftMod/releases)
[![Downloads](https://img.shields.io/github/downloads/firesmasher-c6/KestrelMinecraftMod/total?style=flat-square&logo=github)](https://github.com/firesmasher-c6/KestrelMinecraftMod/releases)
[![Issues](https://img.shields.io/github/issues/firesmasher-c6/KestrelMinecraftMod?style=flat-square)](https://github.com/firesmasher-c6/KestrelMinecraftMod/issues)
[![Stars](https://img.shields.io/github/stars/firesmasher-c6/KestrelMinecraftMod?style=flat-square)](https://github.com/firesmasher-c6/KestrelMinecraftMod/stargazers)
[![License](https://img.shields.io/github/license/firesmasher-c6/KestrelMinecraftMod?style=flat-square)](LICENSE)
[![Last commit](https://img.shields.io/github/last-commit/firesmasher-c6/KestrelMinecraftMod?style=flat-square)](https://github.com/firesmasher-c6/KestrelMinecraftMod/commits)

[Features](#-features) · [Installation](#-installation) · [Quick start](#-quick-start) · [Configuration](#-configuration) · [FAQ](#-faq) · [Developers](#-developer-guide) · [Changelog](CHANGELOG.md)

</div>

---

## 📖 Table of contents

- [What is Kestrel?](#-what-is-kestrel)
- [Features](#-features)
- [Requirements](#-requirements)
- [Installation](#-installation)
- [Quick start](#-quick-start)
- [Configuration](#-configuration)
  - [General](#general)
  - [Entity categories](#entity-categories)
  - [Item stacking](#item-stacking)
  - [Smart culling](#smart-culling)
  - [Particles](#particles)
  - [Video overrides](#video-overrides)
  - [FPS limiter](#fps-limiter)
  - [Adaptive render distance](#adaptive-render-distance)
  - [Presets](#presets)
  - [Commands](#commands)
  - [Config file](#config-file)
- [Recommended presets](#-recommended-presets)
- [Keybinds](#-keybinds)
- [How it works](#-how-it-works)
- [Compatibility](#-compatibility)
- [FAQ](#-faq)
- [Troubleshooting](#-troubleshooting)
- [Developer guide](#-developer-guide)
- [Contributing](#-contributing)
- [Acknowledgements](#-acknowledgements)
- [License](#-license)

---

## 🦅 What is Kestrel?

Minecraft spends a large part of every frame drawing entities: other players, mobs, dropped items, XP orbs, armor stands, minecarts and more. On busy servers, in big farms, at spawn, or at events with lots of players, that cost adds up quickly and your FPS falls off a cliff.

**Kestrel lets you decide what your client is willing to draw.** You can cap how many players you see, only render entities within a few chunks of you, collapse piles of identical dropped items into a single item, and much more. Every option is purely client-side.

- ✅ **Client-side only.** Nothing is installed on the server and the server is never told anything.
- ✅ **Safe for multiplayer.** Kestrel only changes what *your game draws*. Entities still exist, still tick and still take part in gameplay normally.
- ✅ **Fully configurable** in-game through a clean Cloth Config screen.

> [!NOTE]
> Hidden entities are only hidden *visually*. A mob you can't see can still hit you, and a player you can't see is still in the world. Choose your limits with that in mind, especially for hostile mobs.

---

## ✨ Features

| Feature | What it does |
| --- | --- |
| 👥 **Player limiting** | Cap how many other players are rendered (nearest first) and/or only render players within N chunks. |
| 🐾 **Entity limiting** | Same controls for hostile mobs, passive mobs, XP orbs and everything else. |
| 📏 **Chunk-radius rendering** | Only render entities within a configurable number of chunks around you. |
| 🔢 **Max rendered count** | Keep only the *N* nearest entities of a category; the rest are skipped. |
| 🧱 **Dropped item stacking** | Identical items lying close together render as a **single** item instead of a whole pile. |
| 🙈 **Hide completely** | Switch off an entire category (for example XP orbs or armor stands) with one toggle. |
| 🏷️ **Smart exemptions** | Named entities and your vehicle / riding companions are never hidden (optional). |
| ⏱️ **Update interval** | Trade a little culling responsiveness for even less CPU overhead. |
| 🎛️ **In-game config UI** | Cloth Config screen via Mod Menu or a keybind, with sensible defaults and reset buttons. |
| ⌨️ **Keybinds** | Quickly toggle Kestrel on or off, or open the config screen. |
| 🐄 **Crowd culling** | Limit how many entities of the same type render inside one block (farms, mob grinders, animal pens). |
| 🔟 **Per-type limit** | Render at most *N* entities of the same type overall, nearest first. |
| 🐁 **Small entity distance** | Hide tiny mobs (bats, chickens, silverfish, ...) beyond a set distance. |
| 🧰 **Block entity distance** | Limit rendering of block entities such as chests, signs and banners by chunk distance. |
| ✨ **Particle culling** | Drop far-away particles and cap particles per tick. |
| 🎚️ **Video overrides** | Force cheaper particles, no clouds, no entity shadows, lower biome blend and entity distance. Restored automatically. |
| 🌙 **FPS limiter** | Separate FPS caps for an unfocused window and for menus / the title screen. |
| 📉 **Adaptive render distance** | Optional governor that lowers render distance when FPS drops under your target. |
| 🧩 **Presets** | One-click Balanced / Performance / Maximum FPS profiles. |
| 💬 **Commands** | `/kestrel stats`, `toggle`, `reload`, `config`, `preset`. |

### Entity categories at a glance

| Category | Includes |
| --- | --- |
| **Players** | Every other player (remote players). |
| **Hostile Mobs** | Mobs in the monster spawn category: zombies, skeletons, creepers, and so on. |
| **Passive Mobs** | Animals, villagers, water creatures, ambient mobs and other non-hostile living entities. |
| **Dropped Items** | Item entities on the ground. |
| **XP Orbs** | Experience orbs. |
| **Projectiles** | Arrows, tridents, fireballs, snowballs, ender pearls and other projectiles. |
| **Armor Stands & Frames** | Armor stands, item frames, glow item frames and paintings. |
| **Other Entities** | Boats, minecarts and any other entity that doesn't fit the categories above. |

---

## 📦 Requirements

| Requirement | Version | Required? |
| --- | --- | --- |
| Minecraft | **1.21.11** | ✅ Yes |
| [Fabric Loader](https://fabricmc.net/use/installer/) | 0.18.2 or newer | ✅ Yes |
| [Fabric API](https://modrinth.com/mod/fabric-api) | Any version for 1.21.11 | ✅ Yes |
| [Cloth Config API](https://modrinth.com/mod/cloth-config) | 21.11.x for 1.21.11 | ✅ Yes |
| [Mod Menu](https://modrinth.com/mod/modmenu) | 17.0.0 or newer | ➕ Recommended |
| Java | 21 or newer | ✅ Yes |

> [!IMPORTANT]
> Kestrel targets **1.21.11 only**. It will not load on 1.21.1 or any other version.

---

## 🚀 Installation

1. **Install Fabric Loader** for Minecraft 1.21.11 using the [official installer](https://fabricmc.net/use/installer/) (or through your launcher of choice such as Prism, MultiMC, or the official Minecraft Launcher).
2. **Download the dependencies** and place them in your `mods` folder:
   - Fabric API
   - Cloth Config API
   - Mod Menu *(recommended, gives you the config button)*
3. **Download Kestrel** from the [Releases page](https://github.com/firesmasher-c6/KestrelMinecraftMod/releases) and drop the `kestrel-<version>.jar` into the same `mods` folder. Do **not** use the `-sources` jar.
4. **Launch the game** with the Fabric 1.21.11 profile.

Your `mods` folder should look something like this:

```
mods/
├── fabric-api-<version>+1.21.11.jar
├── cloth-config-<version>-fabric.jar
├── modmenu-<version>.jar
└── kestrel-1.0.0.jar
```

---

## ⚡ Quick start

1. Join a world or server.
2. Open **Mod Menu** from the title screen or pause menu, find **Kestrel** and click the config button. (Alternatively, bind **Open Kestrel Config** in *Options → Controls → Key Binds*.)
3. Open the **Players** tab and lower **Max distance (chunks)** and/or **Max rendered** until your FPS is where you like it.
4. Leave **Dropped Items** and **Item Stacking** enabled to flatten item piles.
5. Click **Save** and you're done. Changes apply immediately.

> [!TIP]
> Not sure where to start? Try the **Balanced** preset below, then tighten from there while watching your FPS counter (`F3`).

---

## 🛠️ Configuration

Open the settings through **Mod Menu → Kestrel → Config**, or with the *Open Kestrel Config* keybind.

### General

| Option | Default | Description |
| --- | --- | --- |
| **Enable Kestrel** | `On` | Master switch. When off, nothing is culled. |
| **Update interval (ticks)** | `2` | How often visibility is recalculated (1-20 ticks, 20 ticks = 1 second). Higher means less CPU use, but culling reacts a little slower as you move. |
| **Always show named entities** | `On` | Entities with a custom name (name tag) are never hidden. |
| **Always show riding / vehicle entities** | `On` | The entity you ride and anything riding with you is never hidden. |

### Entity categories

Players, Hostile Mobs, Passive Mobs, Dropped Items, XP Orbs, Projectiles, Armor Stands & Frames and Other Entities each have the same four options:

| Option | Description |
| --- | --- |
| **Limit this category** | If off, Kestrel ignores the whole category and renders it normally. |
| **Hide completely** | Never render anything in this category. Overrides the two settings below. |
| **Max distance (chunks, 0 = unlimited)** | Entities further than this many chunks away (square radius around you) are not rendered. |
| **Max rendered (0 = unlimited)** | At most this many entities of the category are rendered. The nearest ones are kept. |

Default values:

| Category | Limited | Distance (chunks) | Max rendered |
| --- | :---: | :---: | :---: |
| Players | ✅ | 16 | 24 |
| Hostile Mobs | ✅ | 10 | 32 |
| Passive Mobs | ✅ | 8 | 32 |
| Dropped Items | ✅ | 6 | 64 |
| XP Orbs | ✅ | 6 | 16 |
| Projectiles | ✅ | 12 | 64 |
| Armor Stands & Frames | ✅ | 8 | 64 |
| Other Entities | ✅ | 12 | 64 |

### Item stacking

| Option | Default | Description |
| --- | --- | --- |
| **Merge identical dropped items** | `On` | Identical items (same item and same data) that are close together render as one item. The nearest one to you is shown. |
| **Merge radius (blocks)** | `2` | Size of the area used to decide whether items are "close together" (1-8). A larger radius merges more aggressively. |

> [!NOTE]
> Stacking is visual only. You still pick up every item as normal.

### Smart culling

| Option | Default | Description |
| --- | --- | --- |
| **Crowd limit per block** | `4` | At most this many entities of the same type are rendered inside a single block. `0` disables it. Ideal for cow/chicken farms and mob grinders. |
| **Max per entity type** | `0` (off) | At most this many entities of the same type are rendered overall, nearest first. |
| **Small entity distance** | `0` (off) | Small entities (smaller than roughly 0.8 blocks) are hidden beyond this many blocks. |
| **Always show glowing entities** | `On` | Entities with the glowing effect are never hidden. |

### Block entities

| Option | Default | Description |
| --- | --- | --- |
| **Max render distance (chunks)** | `0` (vanilla) | Hides block entities such as chests, signs and banners beyond this distance. `0` keeps vanilla behavior. |

### Particles

| Option | Default | Description |
| --- | --- | --- |
| **Particle culling** | `On` | Master switch for the particle limiter. |
| **Max distance (blocks)** | `32` | Particles spawning further away than this are dropped. `0` disables the distance check. |
| **Max particles per tick** | `150` | Extra particles beyond this budget in a single tick are dropped. `0` disables the budget. |

### Video overrides

Kestrel can force cheaper vanilla video options **while it is enabled**. Your own values are remembered and put back when you disable Kestrel or close the game.

| Option | Default | Description |
| --- | --- | --- |
| **Particle level** | `DEFAULT` | `DEFAULT` leaves your setting alone, `DECREASED` / `MINIMAL` force fewer vanilla particles. |
| **Disable clouds** | `Off` | Turns clouds off. |
| **Disable entity shadows** | `Off` | Turns entity shadows off. |
| **Biome blend radius** | `-1` | `-1` leaves your setting alone, `0-7` forces a value. Lower is cheaper. |
| **Entity distance %** | `0` | `0` leaves your setting alone, `50-500` forces vanilla *Entity Distance*. |

> [!NOTE]
> While an override is active, changing that same option in the vanilla Video Settings screen will be reverted within a second. Turn the override off in Kestrel instead.

### FPS limiter

| Option | Default | Description |
| --- | --- | --- |
| **Unfocused FPS cap** | `30` | FPS cap while the game window is in the background. `0` disables it. |
| **Menu FPS cap** | `60` | FPS cap on the title screen or anywhere outside a world. `0` disables it. |

### Adaptive render distance

An optional governor, **off by default**.

| Option | Default | Description |
| --- | --- | --- |
| **Adaptive render distance** | `Off` | Lowers render distance by 1 when FPS stays below 90% of the target, and raises it again when FPS is above 140% of the target. |
| **Target FPS** | `60` | The FPS you want to stay above. |
| **Minimum render distance** | `6` | It will never go below this. |
| **Seconds between adjustments** | `10` | Cooldown between changes. |

> [!WARNING]
> Changing render distance reloads chunks, which can cause a brief hitch. Use a generous cooldown.

### Presets

Pick a preset under **General → Apply preset on save**, or use `/kestrel preset <name>`. Presets overwrite your tuning values, so use **CUSTOM** to keep your own.

| Preset | Summary |
| --- | --- |
| `balanced` | Gentle limits, hardly noticeable. |
| `performance` | The defaults. |
| `maximum` | Aggressive limits, minimal particles, no clouds or entity shadows, hidden XP orbs. |

### Commands

| Command | Description |
| --- | --- |
| `/kestrel stats` | Shows FPS, how many entities were seen / hidden (per category) and particles blocked. |
| `/kestrel toggle` | Toggles Kestrel on or off. |
| `/kestrel reload` | Reloads `config/kestrel.json` from disk. |
| `/kestrel config` | Opens the config screen. |
| `/kestrel preset <balanced\|performance\|maximum>` | Applies a preset. |

### Config file

Settings are stored in `config/kestrel.json` inside your game directory. You can edit it by hand while the game is closed:

```json
{
  "enabled": true,
  "updateIntervalTicks": 2,
  "keepNamed": true,
  "keepRiding": true,
  "keepGlowing": true,
  "players":     { "enabled": true, "hideAll": false, "distanceChunks": 16, "maxCount": 24 },
  "hostiles":    { "enabled": true, "hideAll": false, "distanceChunks": 10, "maxCount": 32 },
  "passives":    { "enabled": true, "hideAll": false, "distanceChunks": 8,  "maxCount": 32 },
  "items":       { "enabled": true, "hideAll": false, "distanceChunks": 6,  "maxCount": 64 },
  "xpOrbs":      { "enabled": true, "hideAll": false, "distanceChunks": 6,  "maxCount": 16 },
  "projectiles": { "enabled": true, "hideAll": false, "distanceChunks": 12, "maxCount": 64 },
  "decor":       { "enabled": true, "hideAll": false, "distanceChunks": 8,  "maxCount": 64 },
  "misc":        { "enabled": true, "hideAll": false, "distanceChunks": 12, "maxCount": 64 },
  "stackItems": true,
  "stackRadius": 2,
  "crowdMax": 4,
  "perTypeMax": 0,
  "smallEntityDistance": 0,
  "particleCulling": true,
  "particleMaxDistance": 32,
  "particleMaxPerTick": 150,
  "forceParticles": "DEFAULT",
  "disableClouds": false,
  "disableEntityShadows": false,
  "biomeBlend": -1,
  "entityDistancePercent": 0,
  "unfocusedFpsCap": 30,
  "menuFpsCap": 60,
  "adaptiveEnabled": false,
  "adaptiveTargetFps": 60,
  "adaptiveMinRenderDistance": 6,
  "adaptiveCooldownSeconds": 10
}
```

Delete the file to restore defaults.

---

## 🎯 Recommended presets

Select one under **General → Apply preset on save**, run `/kestrel preset <name>`, or copy the values manually into the config screen or JSON file.

### 🟢 Balanced

Good for everyday survival and multiplayer. Barely noticeable, solid gains in crowded areas.

| Category | Distance (chunks) | Max rendered |
| --- | :---: | :---: |
| Players | 16 | 32 |
| Hostile Mobs | 12 | 48 |
| Passive Mobs | 10 | 48 |
| Dropped Items | 8 | 96 |
| XP Orbs | 8 | 32 |
| Other Entities | 16 | 96 |

Item stacking: **On**, radius **2**.

### 🟡 Performance (default)

The defaults. A good fit for busy servers and mid-range hardware.

### 🔴 Maximum FPS

For spawn areas, events and low-end machines. You will clearly notice fewer entities.

| Category | Distance (chunks) | Max rendered |
| --- | :---: | :---: |
| Players | 6 | 8 |
| Hostile Mobs | 6 | 12 |
| Passive Mobs | 4 | 12 |
| Dropped Items | 3 | 24 |
| XP Orbs | **Hide completely** | n/a |
| Other Entities | 8 | 24 |

Item stacking: **On**, radius **4**. Update interval: **4**.

---

## ⌨️ Keybinds

All keybinds are **unbound by default** so Kestrel never clashes with your setup. Bind them in *Options → Controls → Key Binds → Miscellaneous*.

| Keybind | Action |
| --- | --- |
| **Toggle Kestrel** | Turns culling on or off instantly. A short message is shown above your hotbar. |
| **Open Kestrel Config** | Opens the Kestrel configuration screen. |

---

## 🔬 How it works

Kestrel runs a lightweight pass on the client every few ticks (see *Update interval*):

1. It walks every entity the client currently knows about and sorts each into a category.
2. Entities beyond the category's **chunk distance** are marked hidden.
3. For the rest, the **nearest** are kept up to the category's **max count**; the remainder are marked hidden.
4. For dropped items, identical items in the same small area collapse to the nearest one before the cap is applied.
5. A single, very cheap check inside the entity render path skips drawing any entity on the hidden list.
6. Crowd, per-type and small-entity limits are applied to what is left, so packed farms collapse to a handful of rendered mobs.
7. Separately, a particle hook drops far or excessive particles, and a light option manager applies (and later restores) your chosen video overrides and FPS caps.

Because entities are skipped *before* any model, texture or animation work happens, the savings grow with the number of entities in view. Nothing is sent to the server, and entity data and behaviour are untouched.

---

## 🤝 Compatibility

- **Servers:** Works on any server (vanilla, Paper, Purpur, Spigot, proxies, and so on), since Kestrel never communicates with the server.
- **Anti-cheat:** Kestrel changes rendering only. It does not alter packets, hitboxes, reach or any gameplay values.
- **Other mods:** Should work alongside Sodium, Lithium-style optimizers, Iris and similar mods. Mods that replace the entity render dispatch entirely may bypass Kestrel's hook.
- **Singleplayer:** Fully supported.

---

## ❓ FAQ

**Does Kestrel need to be installed on the server?**
No. It is a client-side mod. Do not install it on the server.

**Can I get banned for using it?**
Kestrel only reduces what your own game draws and does not give you any gameplay advantage, but server rules differ. If in doubt, check your server's modification policy.

**Why can I still be hit by a mob I can't see?**
Hidden entities are only hidden visually. They still exist and behave normally. For hostile mobs, keep the distance generous.

**An item I walked over wasn't picked up, is that Kestrel?**
No. Item stacking is purely visual and does not change pickup behaviour.

**Will it help on a low-player server?**
The gains scale with the number of entities. On an empty world you will see little difference. It shines at spawns, farms, events and busy servers.

**Where is the config button?**
Install Mod Menu and open it from the title screen or pause menu, or bind the *Open Kestrel Config* key.

**Will Kestrel permanently change my video settings?**
No. Video overrides are temporary and your own values are restored when you disable Kestrel or close the game. If the game ever crashes while overrides are active, just check *Options → Video Settings* once.

**Does it support other Minecraft versions?**
Not at this time. Kestrel is built specifically for **1.21.11**.

---

## 🩹 Troubleshooting

| Problem | Fix |
| --- | --- |
| Game crashes on startup mentioning `cloth-config` | Install Cloth Config API for 1.21.11 in your `mods` folder. |
| Game crashes on startup mentioning `fabric-api` | Install Fabric API for 1.21.11. |
| No config button in the mods list | Install Mod Menu, or bind the *Open Kestrel Config* keybind. |
| Players pop in and out as I move | Increase **Max distance** or **Update interval** to a lower value. |
| Nothing seems different | Make sure **Enable Kestrel** is on, the category's **Limit this category** is on, and your limits are low enough to matter. |
| Config seems broken | Close the game and delete `config/kestrel.json` to reset it. |

Still stuck? [Open an issue](https://github.com/firesmasher-c6/KestrelMinecraftMod/issues) with your `latest.log` and a list of your mods.

---

## 🧑‍💻 Developer guide

Everything below is for people who want to build, modify or contribute to Kestrel.

### Tech stack

| Component | Version |
| --- | --- |
| Minecraft | 1.21.11 |
| Mappings | Official Mojang mappings |
| Fabric Loader | 0.18.2 |
| Fabric Loom | 1.14-SNAPSHOT |
| Fabric API | 0.139.4+1.21.11 |
| Cloth Config API | 21.11.153 |
| Mod Menu | 17.0.0 |
| Gradle | 9.2.1 or newer |
| Java | 21 |

Versions are controlled in [`gradle.properties`](gradle.properties).

### Prerequisites

- **JDK 21** (for example [Temurin](https://adoptium.net/))
- **Gradle 9.2.1+** installed, or generate the wrapper as shown below
- Git
- Any IDE with Gradle support (IntelliJ IDEA is recommended)

### Getting the source

```bash
git clone https://github.com/firesmasher-c6/KestrelMinecraftMod.git
cd KestrelMinecraftMod
```

### Optional: generate the Gradle wrapper

The repository does not ship the wrapper jar. If you want `./gradlew`, generate it once:

```bash
gradle wrapper --gradle-version 9.2.1
```

The commands below use `gradle`; replace it with `./gradlew` if you generated the wrapper.

### Building

```bash
gradle build
```

The mod jar is written to `build/libs/`:

- `kestrel-<version>.jar`: the file to put in `mods/`
- `kestrel-<version>-sources.jar`: sources only, not for the `mods` folder

### Running a dev client

```bash
gradle runClient
```

This starts Minecraft 1.21.11 with Kestrel, Fabric API, Cloth Config and Mod Menu loaded. Saves and settings live in the `run/` directory (git-ignored).

### IDE setup

**IntelliJ IDEA**
1. *File → Open* and select the project folder (or `build.gradle`).
2. Let Gradle import finish.
3. Run the generated **Minecraft Client** run configuration.

**VS Code / GitHub Codespaces**
1. Install the *Extension Pack for Java* and *Gradle for Java*.
2. Open the folder and let the Java projects import.
3. Run `gradle genSources` once if you want decompiled Minecraft sources for navigation, then `gradle runClient` where a display is available.

> [!NOTE]
> Codespaces and other headless environments have no display, so `runClient` will not work there. Use `gradle build` and test the jar locally.

### Useful Gradle tasks

| Task | Purpose |
| --- | --- |
| `gradle build` | Compile and package the mod. |
| `gradle clean` | Delete build output. |
| `gradle runClient` | Launch a development client. |
| `gradle genSources` | Generate decompiled Minecraft sources for IDE browsing. |
| `gradle --refresh-dependencies` | Re-resolve dependencies if something looks stale. |

### Project structure

```
KestrelMinecraftMod/
├── .github/workflows/
│   ├── build.yml                  # CI: build on push / PR
│   └── release.yml                # Build and publish a release on v* tags
├── src/main/java/com/kestrel/
│   ├── KestrelMod.java                    # Client entrypoint, keybinds, tick + shutdown hooks
│   ├── config/
│   │   ├── KestrelConfig.java             # Config model, defaults, JSON load/save, sanitizing
│   │   ├── KestrelPreset.java             # Balanced / Performance / Maximum presets
│   │   └── ParticleLevel.java             # Particle override levels
│   ├── culling/
│   │   ├── KestrelCategory.java           # Entity classification into categories
│   │   └── KestrelCulling.java            # Core logic: decides which entities are hidden
│   ├── optimizer/
│   │   ├── KestrelParticles.java          # Particle distance / per-tick budget
│   │   ├── KestrelOptionOverrides.java    # Temporary video option + FPS cap overrides
│   │   ├── KestrelAdaptive.java           # Adaptive render distance governor
│   │   └── KestrelFrames.java             # Per-frame FPS counter
│   ├── gui/
│   │   ├── KestrelConfigScreen.java       # Cloth Config screen (all tabs)
│   │   └── KestrelModMenu.java            # Mod Menu integration
│   ├── command/
│   │   └── KestrelCommands.java           # /kestrel client commands
│   ├── stats/
│   │   └── KestrelStats.java              # Live counters for /kestrel stats
│   └── mixin/
│       ├── EntityRenderDispatcherMixin.java   # Skips rendering hidden entities
│       ├── ParticleEngineMixin.java           # Hooks particle creation
│       └── MinecraftMixin.java                # Per-frame hook for the FPS counter
├── src/main/resources/
│   ├── fabric.mod.json
│   ├── kestrel.mixins.json
│   └── assets/kestrel/lang/en_us.json
├── build.gradle
├── gradle.properties
├── settings.gradle
├── CHANGELOG.md
├── LICENSE
└── README.md
```

### Architecture

- **`KestrelCulling`** holds an `IntOpenHashSet` of hidden entity IDs. `update()` runs from `END_CLIENT_TICK` (throttled by the update interval), categorizes entities, applies distance and count limits, merges dropped items, and swaps in the new set.
- **`EntityRenderDispatcherMixin`** injects at the head of `EntityRenderDispatcher#shouldRender` and returns `false` for any entity in the hidden set. This is the only hot-path code, and it is a single hash lookup.
- **`KestrelCategory`** maps an entity to one of eight categories and returns that category's settings.
- **`ParticleEngineMixin`** and **`KestrelParticles`** drop particles by distance and per-tick budget. The mixin is optional (`require = 0`).
- **`MinecraftMixin`** and **`KestrelFrames`** count rendered frames so the adaptive governor and `/kestrel stats` know the real FPS.
- **`KestrelOptionOverrides`** forces vanilla options and remembers the originals so they can be restored on disable or shutdown.
- **`KestrelAdaptive`** adjusts render distance step by step with a cooldown.
- **`KestrelConfig`** is a plain Gson-serialized object. Add a field there, expose it in `KestrelConfigScreen`, and use it in `KestrelCulling`.

### Adding a new option

1. Add the field (with a default) to `KestrelConfig`.
2. If it needs validation, clamp it in `sanitize()`.
3. Add an entry for it in `KestrelConfigScreen`.
4. Use it in `KestrelCulling` (or a new mixin).
5. Document it in this README and in `CHANGELOG.md`.

### Adding a new entity category

1. Add a `Cat` field to `KestrelConfig` (plus `copyFrom` handling in `copyTuningFrom` and a `null` check in `sanitize()`).
2. Add a value to `KestrelCategory`, a branch in `KestrelCategory#of` and a case in `KestrelCategory#cfg`.
3. Add a `cat(...)` call for it in `KestrelConfigScreen`. `KestrelCulling` picks it up automatically.

### Continuous integration

Two GitHub Actions workflows are included:

| Workflow | Trigger | What it does |
| --- | --- | --- |
| [`build.yml`](.github/workflows/build.yml) | Push to `main` / `master`, pull requests, manual | Sets up JDK 21 and Gradle 9.2.1, runs `gradle build`, uploads the jar as an artifact. |
| [`release.yml`](.github/workflows/release.yml) | Tags matching `v*`, manual | Builds the mod and publishes a GitHub Release with the jars attached and generated release notes. |

### Releasing a new version

1. Update `mod_version` in `gradle.properties`.
2. Move the relevant entries from *Unreleased* to a new version section in `CHANGELOG.md` and update the compare links.
3. Commit, then tag and push:

```bash
git commit -am "Release v1.0.1"
git tag v1.0.1
git push origin main --tags
```

4. The **Release** workflow builds the jar and creates the GitHub Release automatically.

### Code style

- Java 21, 4-space indentation, no tabs.
- Keep the render path allocation-free. Heavy work belongs in the tick-time update, never in the mixin.
- Prefer small, focused classes and comment *why* rather than *what*.

---

## 🤲 Contributing

Contributions are welcome.

1. Fork the repository.
2. Create a branch: `git checkout -b feature/my-feature`.
3. Make your change and make sure `gradle build` passes.
4. Update `README.md` and `CHANGELOG.md` where relevant.
5. Open a pull request describing what changed and why.

Bug reports and feature requests go to the [issue tracker](https://github.com/firesmasher-c6/KestrelMinecraftMod/issues). Please include your Minecraft, Fabric Loader and Kestrel versions, and attach `latest.log` for crashes.

---

## 🙏 Acknowledgements

Development assistance: **GitHub Copilot** and **Claude**.

---

## 📜 License

Kestrel is released under the [MIT License](LICENSE).

<div align="center">

Made with ❤️ by [**firesmasher-c6**](https://github.com/firesmasher-c6)

[⬆ Back to top](#-kestrel)

</div>
