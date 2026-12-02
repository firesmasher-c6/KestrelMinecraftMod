package com.kestrel.gui;

import com.kestrel.config.KestrelConfig;
import com.kestrel.config.KestrelPreset;
import com.kestrel.config.ParticleLevel;
import com.kestrel.culling.KestrelCategory;
import com.kestrel.culling.KestrelCulling;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public final class KestrelConfigScreen {

    private KestrelConfigScreen() {}

    public static Screen create(Screen parent) {
        KestrelConfig cfg = KestrelConfig.get();
        KestrelConfig def = new KestrelConfig();
        KestrelPreset[] chosen = {KestrelPreset.CUSTOM};

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.literal("Kestrel"))
                .setSavingRunnable(() -> {
                    if (chosen[0] != KestrelPreset.CUSTOM) chosen[0].apply(cfg);
                    KestrelConfig.save();
                    KestrelCulling.clear();
                });

        ConfigEntryBuilder eb = builder.entryBuilder();

        // ---- General -------------------------------------------------
        ConfigCategory general = builder.getOrCreateCategory(Component.literal("General"));
        bool(general, eb, "Enable Kestrel", "Master switch. Also restores your own video options when off.",
                cfg.enabled, def.enabled, v -> cfg.enabled = v);
        en(general, eb, "Apply preset on save", "Overwrites the tuning values with a preset when you save. CUSTOM keeps your values.",
                KestrelPreset.class, KestrelPreset.CUSTOM, KestrelPreset.CUSTOM, v -> chosen[0] = v);
        slider(general, eb, "Update interval (ticks)", "How often visibility is recalculated. Higher = less CPU, slightly laggier culling.",
                cfg.updateIntervalTicks, def.updateIntervalTicks, 1, 20, v -> cfg.updateIntervalTicks = v);
        bool(general, eb, "Always show named entities", null, cfg.keepNamed, def.keepNamed, v -> cfg.keepNamed = v);
        bool(general, eb, "Always show riding / vehicle entities", null, cfg.keepRiding, def.keepRiding, v -> cfg.keepRiding = v);
        bool(general, eb, "Always show glowing entities", null, cfg.keepGlowing, def.keepGlowing, v -> cfg.keepGlowing = v);

        // ---- Entity categories ---------------------------------------
        cat(builder, eb, KestrelCategory.PLAYER.label, cfg.players, def.players);
        cat(builder, eb, KestrelCategory.HOSTILE.label, cfg.hostiles, def.hostiles);
        cat(builder, eb, KestrelCategory.PASSIVE.label, cfg.passives, def.passives);
        cat(builder, eb, KestrelCategory.ITEM.label, cfg.items, def.items);
        cat(builder, eb, KestrelCategory.XP.label, cfg.xpOrbs, def.xpOrbs);
        cat(builder, eb, KestrelCategory.PROJECTILE.label, cfg.projectiles, def.projectiles);
        cat(builder, eb, KestrelCategory.DECOR.label, cfg.decor, def.decor);
        cat(builder, eb, KestrelCategory.MISC.label, cfg.misc, def.misc);

        // ---- Items ---------------------------------------------------
        ConfigCategory items = builder.getOrCreateCategory(Component.literal("Item Stacking"));
        bool(items, eb, "Merge identical dropped items", "Identical items close together render as a single item.",
                cfg.stackItems, def.stackItems, v -> cfg.stackItems = v);
        slider(items, eb, "Merge radius (blocks)", null, cfg.stackRadius, def.stackRadius, 1, 8, v -> cfg.stackRadius = v);

        // ---- Extra culling -------------------------------------------
        ConfigCategory extra = builder.getOrCreateCategory(Component.literal("Smart Culling"));
        slider(extra, eb, "Crowd limit per block (0 = off)", "Max entities of the same type rendered inside one block. Great for farms and pens.",
                cfg.crowdMax, def.crowdMax, 0, 64, v -> cfg.crowdMax = v);
        slider(extra, eb, "Max per entity type (0 = off)", "Max entities of the same type rendered overall (nearest first).",
                cfg.perTypeMax, def.perTypeMax, 0, 500, v -> cfg.perTypeMax = v);
        slider(extra, eb, "Small entity distance (blocks, 0 = off)", "Small mobs (bats, chickens, silverfish...) are hidden beyond this distance.",
                cfg.smallEntityDistance, def.smallEntityDistance, 0, 256, v -> cfg.smallEntityDistance = v);

        // ---- Block entities ------------------------------------------
        ConfigCategory blockEntities = builder.getOrCreateCategory(Component.literal("Block Entities"));
        slider(blockEntities, eb, "Max render distance (chunks, 0 = vanilla)",
                "Hides block entities such as chests, signs and banners beyond this distance.",
                cfg.blockEntityDistanceChunks, def.blockEntityDistanceChunks, 0, 64,
                v -> cfg.blockEntityDistanceChunks = v);

        // ---- Particles -----------------------------------------------
        ConfigCategory particles = builder.getOrCreateCategory(Component.literal("Particles"));
        bool(particles, eb, "Particle culling", "Drops particles that are far away or exceed the per-tick budget.",
                cfg.particleCulling, def.particleCulling, v -> cfg.particleCulling = v);
        slider(particles, eb, "Max distance (blocks, 0 = off)", null,
                cfg.particleMaxDistance, def.particleMaxDistance, 0, 256, v -> cfg.particleMaxDistance = v);
        slider(particles, eb, "Max particles per tick (0 = off)", null,
                cfg.particleMaxPerTick, def.particleMaxPerTick, 0, 2000, v -> cfg.particleMaxPerTick = v);

        // ---- Client options ------------------------------------------
        ConfigCategory video = builder.getOrCreateCategory(Component.literal("Video Overrides"));
        en(video, eb, "Particle level", "Forces the vanilla Particles option while Kestrel is on.",
                ParticleLevel.class, cfg.forceParticles, def.forceParticles, v -> cfg.forceParticles = v);
        bool(video, eb, "Disable clouds", null, cfg.disableClouds, def.disableClouds, v -> cfg.disableClouds = v);
        bool(video, eb, "Disable entity shadows", null, cfg.disableEntityShadows, def.disableEntityShadows, v -> cfg.disableEntityShadows = v);
        slider(video, eb, "Biome blend radius (-1 = don't touch)", null,
                cfg.biomeBlend, def.biomeBlend, -1, 7, v -> cfg.biomeBlend = v);
        slider(video, eb, "Entity distance % (0 = don't touch)", "Overrides vanilla Entity Distance (50-500%).",
                cfg.entityDistancePercent, def.entityDistancePercent, 0, 500, v -> cfg.entityDistancePercent = v);

        // ---- FPS limiter ---------------------------------------------
        ConfigCategory limiter = builder.getOrCreateCategory(Component.literal("FPS Limiter"));
        slider(limiter, eb, "Unfocused FPS cap (0 = off)", "Saves GPU/CPU while the game window is in the background.",
                cfg.unfocusedFpsCap, def.unfocusedFpsCap, 0, 260, v -> cfg.unfocusedFpsCap = v);
        slider(limiter, eb, "Menu FPS cap (0 = off)", "Applies on the title screen / outside a world.",
                cfg.menuFpsCap, def.menuFpsCap, 0, 260, v -> cfg.menuFpsCap = v);

        // ---- Adaptive -------------------------------------------------
        ConfigCategory adaptive = builder.getOrCreateCategory(Component.literal("Adaptive Distance"));
        bool(adaptive, eb, "Adaptive render distance", "Lowers render distance when FPS drops below the target and restores it later. Reloading chunks can cause brief hitches.",
                cfg.adaptiveEnabled, def.adaptiveEnabled, v -> cfg.adaptiveEnabled = v);
        slider(adaptive, eb, "Target FPS", null, cfg.adaptiveTargetFps, def.adaptiveTargetFps, 20, 360, v -> cfg.adaptiveTargetFps = v);
        slider(adaptive, eb, "Minimum render distance", null,
                cfg.adaptiveMinRenderDistance, def.adaptiveMinRenderDistance, 2, 32, v -> cfg.adaptiveMinRenderDistance = v);
        slider(adaptive, eb, "Seconds between adjustments", null,
                cfg.adaptiveCooldownSeconds, def.adaptiveCooldownSeconds, 2, 120, v -> cfg.adaptiveCooldownSeconds = v);

        return builder.build();
    }

    private static void cat(ConfigBuilder builder, ConfigEntryBuilder eb, String name,
                            KestrelConfig.Cat c, KestrelConfig.Cat d) {
        ConfigCategory cc = builder.getOrCreateCategory(Component.literal(name));
        bool(cc, eb, "Limit this category", null, c.enabled, d.enabled, v -> c.enabled = v);
        bool(cc, eb, "Hide completely", null, c.hideAll, d.hideAll, v -> c.hideAll = v);
        slider(cc, eb, "Max distance (chunks, 0 = unlimited)", null, c.distanceChunks, d.distanceChunks, 0, 64, v -> c.distanceChunks = v);
        slider(cc, eb, "Max rendered (0 = unlimited)", null, c.maxCount, d.maxCount, 0, 500, v -> c.maxCount = v);
    }

    private static void bool(ConfigCategory c, ConfigEntryBuilder eb, String label, String tip,
                             boolean val, boolean def, Consumer<Boolean> set) {
        var b = eb.startBooleanToggle(Component.literal(label), val).setDefaultValue(def).setSaveConsumer(set);
        if (tip != null) b.setTooltip(Component.literal(tip));
        c.addEntry(b.build());
    }

    private static void slider(ConfigCategory c, ConfigEntryBuilder eb, String label, String tip,
                               int val, int def, int min, int max, Consumer<Integer> set) {
        var b = eb.startIntSlider(Component.literal(label), val, min, max).setDefaultValue(def).setSaveConsumer(set);
        if (tip != null) b.setTooltip(Component.literal(tip));
        c.addEntry(b.build());
    }

    private static <E extends Enum<?>> void en(ConfigCategory c, ConfigEntryBuilder eb, String label, String tip,
                                               Class<E> cls, E val, E def, Consumer<E> set) {
        var b = eb.startEnumSelector(Component.literal(label), cls, val).setDefaultValue(def).setSaveConsumer(set);
        if (tip != null) b.setTooltip(Component.literal(tip));
        c.addEntry(b.build());
    }
}
