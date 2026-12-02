package com.kestrel.culling;

import com.kestrel.config.KestrelConfig;
import com.kestrel.stats.KestrelStats;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class KestrelCulling {

    private KestrelCulling() {}

    private static IntOpenHashSet hidden = new IntOpenHashSet();
    private static IntOpenHashSet scratch = new IntOpenHashSet();
    private static final int[] counts = new int[KestrelCategory.values().length];
    private static int tickCounter = 0;

    private record Cand(Entity entity, KestrelCategory cat, double distSq) {}

    private record ItemKey(Item item, DataComponentMap comps, int x, int y, int z) {}

    private record CrowdKey(EntityType<?> type, int x, int y, int z) {}

    public static boolean isHidden(Entity entity) {
        return !hidden.isEmpty() && KestrelConfig.get().enabled && hidden.contains(entity.getId());
    }

    public static void clear() {
        hidden.clear();
        scratch.clear();
        KestrelStats.reset();
    }

    public static void update(Minecraft mc) {
        KestrelConfig cfg = KestrelConfig.get();
        if (!cfg.enabled || mc.level == null || mc.player == null) {
            if (!hidden.isEmpty()) clear();
            return;
        }
        if (++tickCounter < cfg.updateIntervalTicks) return;
        tickCounter = 0;

        scratch.clear();
        Arrays.fill(counts, 0);

        Entity cam = mc.getCameraEntity() != null ? mc.getCameraEntity() : mc.player;
        double cx = cam.getX(), cy = cam.getY(), cz = cam.getZ();
        int pcx = cam.getBlockX() >> 4;
        int pcz = cam.getBlockZ() >> 4;
        double smallLimitSq = (double) cfg.smallEntityDistance * cfg.smallEntityDistance;

        Map<KestrelCategory, List<Cand>> buckets = new EnumMap<>(KestrelCategory.class);
        for (KestrelCategory k : KestrelCategory.values()) buckets.put(k, new ArrayList<>());

        int total = 0;
        for (Entity e : mc.level.entitiesForRendering()) {
            total++;
            if (e == mc.player || e == cam) continue;
            if (cfg.keepNamed && e.hasCustomName()) continue;
            if (cfg.keepGlowing && e.isCurrentlyGlowing()) continue;
            if (cfg.keepRiding && (e.getVehicle() == mc.player || mc.player.getVehicle() == e
                    || (e.getVehicle() != null && e.getVehicle() == mc.player.getVehicle()))) continue;

            KestrelCategory kind = KestrelCategory.of(e);
            KestrelConfig.Cat cat = kind.cfg(cfg);
            if (!cat.enabled) continue;

            if (cat.hideAll) {
                hide(e, kind);
                continue;
            }

            if (cat.distanceChunks > 0) {
                int dx = Math.abs((e.getBlockX() >> 4) - pcx);
                int dz = Math.abs((e.getBlockZ() >> 4) - pcz);
                if (Math.max(dx, dz) > cat.distanceChunks) {
                    hide(e, kind);
                    continue;
                }
            }

            double ddx = e.getX() - cx, ddy = e.getY() - cy, ddz = e.getZ() - cz;
            double distSq = ddx * ddx + ddy * ddy + ddz * ddz;

            if (cfg.smallEntityDistance > 0 && kind != KestrelCategory.PLAYER && kind != KestrelCategory.ITEM
                    && kind != KestrelCategory.XP && Math.max(e.getBbWidth(), e.getBbHeight()) < 0.8f
                    && distSq > smallLimitSq) {
                hide(e, kind);
                continue;
            }

            buckets.get(kind).add(new Cand(e, kind, distSq));
        }

        // Per-category caps (items are handled separately below).
        for (KestrelCategory k : KestrelCategory.values()) {
            if (k == KestrelCategory.ITEM) continue;
            applyCap(buckets.get(k), k.cfg(cfg));
        }

        // Dropped items: nearest first, merge identical stacks in the same cell, then cap.
        List<Cand> items = buckets.get(KestrelCategory.ITEM);
        if (!items.isEmpty()) {
            items.sort(Comparator.comparingDouble(Cand::distSq));
            List<Cand> kept = items;
            if (cfg.stackItems) {
                kept = new ArrayList<>();
                Set<ItemKey> seen = new HashSet<>();
                double r = cfg.stackRadius;
                for (Cand c : items) {
                    Entity ent = c.entity();
                    ItemStack stack = ((ItemEntity) ent).getItem();
                    ItemKey key = new ItemKey(
                            stack.getItem(),
                            stack.getComponents(),
                            (int) Math.floor(ent.getX() / r),
                            (int) Math.floor(ent.getY() / r),
                            (int) Math.floor(ent.getZ() / r));
                    if (seen.add(key)) {
                        kept.add(c);
                    } else {
                        hide(ent, KestrelCategory.ITEM);
                    }
                }
            }
            applyCap(kept, cfg.items);
        }

        // Crowd + per-type limits on whatever survived (farms, mob grinders, animal pens).
        if (cfg.crowdMax > 0 || cfg.perTypeMax > 0) {
            List<Cand> survivors = new ArrayList<>();
            for (KestrelCategory k : new KestrelCategory[]{KestrelCategory.HOSTILE, KestrelCategory.PASSIVE,
                    KestrelCategory.PROJECTILE, KestrelCategory.DECOR, KestrelCategory.MISC}) {
                for (Cand c : buckets.get(k)) {
                    if (!scratch.contains(c.entity().getId())) survivors.add(c);
                }
            }
            survivors.sort(Comparator.comparingDouble(Cand::distSq));

            Map<EntityType<?>, int[]> perType = new HashMap<>();
            Map<CrowdKey, int[]> crowd = new HashMap<>();
            for (Cand c : survivors) {
                Entity e = c.entity();
                if (cfg.perTypeMax > 0) {
                    int[] n = perType.computeIfAbsent(e.getType(), t -> new int[1]);
                    if (++n[0] > cfg.perTypeMax) {
                        hide(e, c.cat());
                        continue;
                    }
                }
                if (cfg.crowdMax > 0) {
                    CrowdKey key = new CrowdKey(e.getType(), e.getBlockX(), e.getBlockY(), e.getBlockZ());
                    int[] n = crowd.computeIfAbsent(key, t -> new int[1]);
                    if (++n[0] > cfg.crowdMax) {
                        hide(e, c.cat());
                    }
                }
            }
        }

        IntOpenHashSet tmp = hidden;
        hidden = scratch;
        scratch = tmp;
        KestrelStats.update(total, hidden.size(), counts);
    }

    private static void hide(Entity e, KestrelCategory k) {
        if (scratch.add(e.getId())) counts[k.ordinal()]++;
    }

    private static void applyCap(List<Cand> list, KestrelConfig.Cat cat) {
        if (!cat.enabled || cat.maxCount <= 0 || list.size() <= cat.maxCount) return;
        list.sort(Comparator.comparingDouble(Cand::distSq));
        for (int i = cat.maxCount; i < list.size(); i++) {
            Cand c = list.get(i);
            hide(c.entity(), c.cat());
        }
    }
}
