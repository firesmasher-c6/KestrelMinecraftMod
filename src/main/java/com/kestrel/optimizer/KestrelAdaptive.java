package com.kestrel.optimizer;

import com.kestrel.config.KestrelConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;

/**
 * Optional governor: lowers render distance step by step while FPS is below target,
 * and gives it back when there is plenty of headroom.
 */
public final class KestrelAdaptive {
    private KestrelAdaptive() {}

    private static Integer originalRenderDistance = null;
    private static int cooldown = 0;

    public static void tick(Minecraft mc) {
        KestrelConfig cfg = KestrelConfig.get();
        if (mc.options == null) return;

        if (!cfg.enabled || !cfg.adaptiveEnabled || mc.level == null) {
            restore(mc);
            return;
        }
        if (!mc.isWindowActive()) return;
        if (cooldown > 0) {
            cooldown--;
            return;
        }

        int fps = KestrelFrames.fps();
        if (fps <= 0) return;

        OptionInstance<Integer> rd = mc.options.renderDistance();
        int current = rd.get();
        int cooldownTicks = Math.max(1, cfg.adaptiveCooldownSeconds) * 20;

        if (fps < cfg.adaptiveTargetFps * 0.9 && current > cfg.adaptiveMinRenderDistance) {
            if (originalRenderDistance == null) originalRenderDistance = current;
            rd.set(current - 1);
            cooldown = cooldownTicks;
        } else if (originalRenderDistance != null && fps > cfg.adaptiveTargetFps * 1.4
                && current < originalRenderDistance) {
            rd.set(current + 1);
            cooldown = cooldownTicks;
        }
    }

    public static void restore(Minecraft mc) {
        if (originalRenderDistance != null && mc.options != null) {
            mc.options.renderDistance().set(originalRenderDistance);
        }
        originalRenderDistance = null;
        cooldown = 0;
    }
}
