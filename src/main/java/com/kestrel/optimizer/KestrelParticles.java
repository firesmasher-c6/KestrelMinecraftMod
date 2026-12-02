package com.kestrel.optimizer;

import com.kestrel.config.KestrelConfig;
import com.kestrel.stats.KestrelStats;
import net.minecraft.client.Minecraft;

public final class KestrelParticles {
    private KestrelParticles() {}

    private static int budget = 0;

    public static void tick() {
        budget = 0;
    }

    public static boolean shouldBlock(double x, double y, double z) {
        KestrelConfig cfg = KestrelConfig.get();
        if (!cfg.enabled || !cfg.particleCulling) return false;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return false;

        if (cfg.particleMaxDistance > 0) {
            double dx = x - mc.player.getX();
            double dy = y - mc.player.getY();
            double dz = z - mc.player.getZ();
            double max = cfg.particleMaxDistance;
            if (dx * dx + dy * dy + dz * dz > max * max) {
                KestrelStats.particlesBlocked++;
                return true;
            }
        }
        if (cfg.particleMaxPerTick > 0 && ++budget > cfg.particleMaxPerTick) {
            KestrelStats.particlesBlocked++;
            return true;
        }
        return false;
    }
}
