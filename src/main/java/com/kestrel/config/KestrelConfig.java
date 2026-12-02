package com.kestrel.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class KestrelConfig {

    public static class Cat {
        /** Apply limits to this category. */
        public boolean enabled;
        /** Never render this category at all. */
        public boolean hideAll;
        /** Max render distance in chunks (0 = unlimited). */
        public int distanceChunks;
        /** Max number rendered at once, nearest first (0 = unlimited). */
        public int maxCount;

        public Cat() {}

        public Cat(boolean enabled, int distanceChunks, int maxCount) {
            this.enabled = enabled;
            this.distanceChunks = distanceChunks;
            this.maxCount = maxCount;
        }

        public void copyFrom(Cat o) {
            enabled = o.enabled;
            hideAll = o.hideAll;
            distanceChunks = o.distanceChunks;
            maxCount = o.maxCount;
        }
    }

    // --- General -------------------------------------------------------
    public boolean enabled = true;
    /** Recompute visibility every N ticks (1-20). */
    public int updateIntervalTicks = 2;
    public boolean keepNamed = true;
    public boolean keepRiding = true;
    public boolean keepGlowing = true;

    // --- Entity categories --------------------------------------------
    public Cat players = new Cat(true, 16, 24);
    public Cat hostiles = new Cat(true, 10, 32);
    public Cat passives = new Cat(true, 8, 32);
    public Cat items = new Cat(true, 6, 64);
    public Cat xpOrbs = new Cat(true, 6, 16);
    public Cat projectiles = new Cat(true, 12, 64);
    public Cat decor = new Cat(true, 8, 64);
    public Cat misc = new Cat(true, 12, 64);

    // --- Items ---------------------------------------------------------
    public boolean stackItems = true;
    /** Merge radius in blocks (1-8). */
    public int stackRadius = 2;

    // --- Extra culling -------------------------------------------------
    /** Max rendered entities of the same type inside one block cell (0 = off). */
    public int crowdMax = 4;
    /** Max rendered entities of the same type overall, nearest first (0 = off). */
    public int perTypeMax = 0;
    /** Small entities (smaller than ~0.8 blocks) are hidden beyond this many blocks (0 = off). */
    public int smallEntityDistance = 0;

    // --- Block entities -----------------------------------------------
    /** Max block entity render distance in chunks (0 = vanilla). */
    public int blockEntityDistanceChunks = 0;

    // --- Particles -----------------------------------------------------
    public boolean particleCulling = true;
    /** Particles spawned further than this many blocks away are dropped (0 = off). */
    public int particleMaxDistance = 32;
    /** Max particles accepted per tick (0 = off). */
    public int particleMaxPerTick = 150;

    // --- Client option overrides --------------------------------------
    public ParticleLevel forceParticles = ParticleLevel.DEFAULT;
    public boolean disableClouds = false;
    public boolean disableEntityShadows = false;
    /** Biome blend radius override 0-7 (-1 = don't touch). */
    public int biomeBlend = -1;
    /** Entity distance scaling override in percent, 50-500 (0 = don't touch). */
    public int entityDistancePercent = 0;

    // --- FPS limiter ---------------------------------------------------
    /** FPS cap while the game window is not focused (0 = off). */
    public int unfocusedFpsCap = 30;
    /** FPS cap on the title screen / outside a world (0 = off). */
    public int menuFpsCap = 60;

    // --- Adaptive render distance --------------------------------------
    public boolean adaptiveEnabled = false;
    public int adaptiveTargetFps = 60;
    public int adaptiveMinRenderDistance = 6;
    public int adaptiveCooldownSeconds = 10;

    // ---------------------------------------------------------------

    /** Copies every tuning value from another config but keeps the master switch. */
    public void copyTuningFrom(KestrelConfig o) {
        updateIntervalTicks = o.updateIntervalTicks;
        keepNamed = o.keepNamed;
        keepRiding = o.keepRiding;
        keepGlowing = o.keepGlowing;
        players.copyFrom(o.players);
        hostiles.copyFrom(o.hostiles);
        passives.copyFrom(o.passives);
        items.copyFrom(o.items);
        xpOrbs.copyFrom(o.xpOrbs);
        projectiles.copyFrom(o.projectiles);
        decor.copyFrom(o.decor);
        misc.copyFrom(o.misc);
        stackItems = o.stackItems;
        stackRadius = o.stackRadius;
        crowdMax = o.crowdMax;
        perTypeMax = o.perTypeMax;
        smallEntityDistance = o.smallEntityDistance;
        blockEntityDistanceChunks = o.blockEntityDistanceChunks;
        particleCulling = o.particleCulling;
        particleMaxDistance = o.particleMaxDistance;
        particleMaxPerTick = o.particleMaxPerTick;
        forceParticles = o.forceParticles;
        disableClouds = o.disableClouds;
        disableEntityShadows = o.disableEntityShadows;
        biomeBlend = o.biomeBlend;
        entityDistancePercent = o.entityDistancePercent;
        unfocusedFpsCap = o.unfocusedFpsCap;
        menuFpsCap = o.menuFpsCap;
        adaptiveEnabled = o.adaptiveEnabled;
        adaptiveTargetFps = o.adaptiveTargetFps;
        adaptiveMinRenderDistance = o.adaptiveMinRenderDistance;
        adaptiveCooldownSeconds = o.adaptiveCooldownSeconds;
    }

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static KestrelConfig instance = new KestrelConfig();

    private static Path path() {
        return FabricLoader.getInstance().getConfigDir().resolve("kestrel.json");
    }

    public static KestrelConfig get() {
        return instance;
    }

    public static void load() {
        Path p = path();
        if (Files.exists(p)) {
            try {
                KestrelConfig loaded = GSON.fromJson(Files.readString(p), KestrelConfig.class);
                if (loaded != null) {
                    instance = loaded;
                    instance.sanitize();
                    save();
                    return;
                }
            } catch (Exception e) {
                System.err.println("[Kestrel] Failed to read config, using defaults: " + e);
            }
        }
        instance = new KestrelConfig();
        save();
    }

    public static void save() {
        try {
            instance.sanitize();
            Files.writeString(path(), GSON.toJson(instance));
        } catch (IOException e) {
            System.err.println("[Kestrel] Failed to save config: " + e);
        }
    }

    private void sanitize() {
        KestrelConfig d = new KestrelConfig();
        if (players == null) players = d.players;
        if (hostiles == null) hostiles = d.hostiles;
        if (passives == null) passives = d.passives;
        if (items == null) items = d.items;
        if (xpOrbs == null) xpOrbs = d.xpOrbs;
        if (projectiles == null) projectiles = d.projectiles;
        if (decor == null) decor = d.decor;
        if (misc == null) misc = d.misc;
        if (forceParticles == null) forceParticles = ParticleLevel.DEFAULT;
        updateIntervalTicks = clamp(updateIntervalTicks, 1, 20);
        stackRadius = clamp(stackRadius, 1, 8);
        crowdMax = clamp(crowdMax, 0, 64);
        perTypeMax = clamp(perTypeMax, 0, 500);
        smallEntityDistance = clamp(smallEntityDistance, 0, 256);
        blockEntityDistanceChunks = clamp(blockEntityDistanceChunks, 0, 64);
        particleMaxDistance = clamp(particleMaxDistance, 0, 256);
        particleMaxPerTick = clamp(particleMaxPerTick, 0, 5000);
        biomeBlend = clamp(biomeBlend, -1, 7);
        entityDistancePercent = entityDistancePercent <= 0 ? 0 : clamp(entityDistancePercent, 50, 500);
        unfocusedFpsCap = unfocusedFpsCap <= 0 ? 0 : clamp(unfocusedFpsCap, 10, 260);
        menuFpsCap = menuFpsCap <= 0 ? 0 : clamp(menuFpsCap, 10, 260);
        adaptiveTargetFps = clamp(adaptiveTargetFps, 20, 360);
        adaptiveMinRenderDistance = clamp(adaptiveMinRenderDistance, 2, 32);
        adaptiveCooldownSeconds = clamp(adaptiveCooldownSeconds, 2, 120);
    }

    private static int clamp(int v, int lo, int hi) {
        return Math.max(lo, Math.min(hi, v));
    }
}
