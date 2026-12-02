package com.kestrel.optimizer;

import com.kestrel.config.KestrelConfig;
import com.kestrel.config.ParticleLevel;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.server.level.ParticleStatus;

import java.util.HashMap;
import java.util.Map;

/**
 * Temporarily forces vanilla video options to cheaper values while Kestrel is enabled,
 * and restores the player's own values when it is disabled or the game closes.
 */
public final class KestrelOptionOverrides {
    private KestrelOptionOverrides() {}

    private static final Map<String, Runnable> RESTORERS = new HashMap<>();
    private static int timer = 0;

    public static void tick(Minecraft mc) {
        if (++timer < 10) return;
        timer = 0;

        Options o = mc.options;
        if (o == null) return;
        KestrelConfig c = KestrelConfig.get();
        boolean on = c.enabled;

        ParticleStatus ps = switch (c.forceParticles) {
            case DECREASED -> ParticleStatus.DECREASED;
            case MINIMAL -> ParticleStatus.MINIMAL;
            default -> ParticleStatus.ALL;
        };
        force("particles", o.particles(), ps, on && c.forceParticles != ParticleLevel.DEFAULT);
        force("clouds", o.cloudStatus(), CloudStatus.OFF, on && c.disableClouds);
        force("shadows", o.entityShadows(), Boolean.FALSE, on && c.disableEntityShadows);

        int blend = Math.max(0, Math.min(7, c.biomeBlend));
        force("biomeBlend", o.biomeBlendRadius(), blend, on && c.biomeBlend >= 0);

        double scale = Math.round(Math.max(50, Math.min(500, c.entityDistancePercent)) / 25.0) * 0.25;
        force("entityDistance", o.entityDistanceScaling(), scale, on && c.entityDistancePercent > 0);

        Integer cap = null;
        if (on) {
            if (!mc.isWindowActive() && c.unfocusedFpsCap > 0) {
                cap = Math.max(10, c.unfocusedFpsCap);
            } else if (mc.level == null && c.menuFpsCap > 0) {
                cap = Math.max(10, c.menuFpsCap);
            }
        }
        force("fpsCap", o.framerateLimit(), cap == null ? 0 : cap, cap != null);
    }

    private static <T> void force(String key, OptionInstance<T> opt, T desired, boolean active) {
        if (active) {
            T current = opt.get();
            if (!current.equals(desired)) {
                RESTORERS.putIfAbsent(key, () -> opt.set(current));
                opt.set(desired);
            }
        } else {
            Runnable r = RESTORERS.remove(key);
            if (r != null) r.run();
        }
    }

    public static void restoreAll() {
        for (Runnable r : RESTORERS.values()) {
            try {
                r.run();
            } catch (Exception ignored) {
            }
        }
        RESTORERS.clear();
    }
}
