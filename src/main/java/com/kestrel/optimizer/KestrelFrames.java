package com.kestrel.optimizer;

/** Tiny frame counter fed by {@code MinecraftMixin}. */
public final class KestrelFrames {
    private KestrelFrames() {}

    private static long windowStart = System.nanoTime();
    private static int frames = 0;
    private static volatile int fps = 0;

    public static void onFrame() {
        frames++;
        long now = System.nanoTime();
        long elapsed = now - windowStart;
        if (elapsed >= 1_000_000_000L) {
            fps = (int) Math.round(frames * 1_000_000_000.0 / elapsed);
            frames = 0;
            windowStart = now;
        }
    }

    public static int fps() {
        return fps;
    }
}
