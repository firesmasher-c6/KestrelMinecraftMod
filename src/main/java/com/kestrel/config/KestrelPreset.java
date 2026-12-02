package com.kestrel.config;

public enum KestrelPreset {
    CUSTOM, BALANCED, PERFORMANCE, MAXIMUM;

    public void apply(KestrelConfig c) {
        if (this == CUSTOM) return;

        // Start from the defaults (= PERFORMANCE), keeping the master switch as is.
        c.copyTuningFrom(new KestrelConfig());

        switch (this) {
            case BALANCED -> {
                set(c.players, 16, 32);
                set(c.hostiles, 12, 48);
                set(c.passives, 10, 48);
                set(c.items, 8, 96);
                set(c.xpOrbs, 8, 32);
                set(c.projectiles, 14, 96);
                set(c.decor, 12, 96);
                set(c.misc, 16, 96);
                c.stackRadius = 2;
                c.crowdMax = 6;
                c.perTypeMax = 0;
                c.smallEntityDistance = 0;
                c.blockEntityDistanceChunks = 24;
                c.particleMaxDistance = 48;
                c.particleMaxPerTick = 300;
            }
            case MAXIMUM -> {
                set(c.players, 6, 8);
                set(c.hostiles, 6, 12);
                set(c.passives, 4, 12);
                set(c.items, 3, 24);
                c.xpOrbs.hideAll = true;
                set(c.projectiles, 6, 16);
                set(c.decor, 6, 16);
                set(c.misc, 8, 24);
                c.stackRadius = 4;
                c.crowdMax = 2;
                c.perTypeMax = 16;
                c.smallEntityDistance = 16;
                c.blockEntityDistanceChunks = 8;
                c.particleMaxDistance = 16;
                c.particleMaxPerTick = 60;
                c.forceParticles = ParticleLevel.MINIMAL;
                c.disableClouds = true;
                c.disableEntityShadows = true;
                c.biomeBlend = 1;
                c.entityDistancePercent = 75;
                c.unfocusedFpsCap = 15;
                c.updateIntervalTicks = 4;
            }
            default -> {
                c.blockEntityDistanceChunks = 16;
            }
        }
    }

    private static void set(KestrelConfig.Cat cat, int distance, int max) {
        cat.enabled = true;
        cat.hideAll = false;
        cat.distanceChunks = distance;
        cat.maxCount = max;
    }
}
