package com.kestrel.stats;

import com.kestrel.culling.KestrelCategory;

public final class KestrelStats {
    private KestrelStats() {}

    public static volatile int total;
    public static volatile int hidden;
    public static final int[] byCategory = new int[KestrelCategory.values().length];
    public static volatile long particlesBlocked;

    public static void update(int totalEntities, int hiddenEntities, int[] perCategory) {
        total = totalEntities;
        hidden = hiddenEntities;
        System.arraycopy(perCategory, 0, byCategory, 0, byCategory.length);
    }

    public static void reset() {
        total = 0;
        hidden = 0;
        java.util.Arrays.fill(byCategory, 0);
    }
}
