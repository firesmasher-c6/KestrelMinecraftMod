package com.kestrel.command;

import com.kestrel.config.KestrelConfig;
import com.kestrel.config.KestrelPreset;
import com.kestrel.culling.KestrelCategory;
import com.kestrel.culling.KestrelCulling;
import com.kestrel.optimizer.KestrelFrames;
import com.kestrel.stats.KestrelStats;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;

public final class KestrelCommands {
    private KestrelCommands() {}

    private static boolean openConfig = false;

    public static boolean consumeOpenConfig() {
        boolean b = openConfig;
        openConfig = false;
        return b;
    }

    private static void say(CommandContext<FabricClientCommandSource> ctx, String s) {
        ctx.getSource().sendFeedback(Component.literal(s));
    }

    public static void register() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            LiteralArgumentBuilder<FabricClientCommandSource> root = ClientCommandManager.literal("kestrel");

            root.then(ClientCommandManager.literal("stats").executes(ctx -> {
                say(ctx, "Kestrel | FPS " + KestrelFrames.fps() + " | entities " + KestrelStats.total
                        + " | hidden " + KestrelStats.hidden
                        + " | particles blocked " + KestrelStats.particlesBlocked);
                for (KestrelCategory k : KestrelCategory.values()) {
                    int n = KestrelStats.byCategory[k.ordinal()];
                    if (n > 0) say(ctx, "  " + k.label + ": " + n + " hidden");
                }
                return 1;
            }));

            root.then(ClientCommandManager.literal("toggle").executes(ctx -> {
                KestrelConfig cfg = KestrelConfig.get();
                cfg.enabled = !cfg.enabled;
                KestrelConfig.save();
                if (!cfg.enabled) KestrelCulling.clear();
                say(ctx, cfg.enabled ? "Kestrel: ON" : "Kestrel: OFF");
                return 1;
            }));

            root.then(ClientCommandManager.literal("reload").executes(ctx -> {
                KestrelConfig.load();
                KestrelCulling.clear();
                say(ctx, "Kestrel config reloaded.");
                return 1;
            }));

            root.then(ClientCommandManager.literal("config").executes(ctx -> {
                openConfig = true;
                return 1;
            }));

            LiteralArgumentBuilder<FabricClientCommandSource> preset = ClientCommandManager.literal("preset");
            for (KestrelPreset p : KestrelPreset.values()) {
                if (p == KestrelPreset.CUSTOM) continue;
                preset.then(ClientCommandManager.literal(p.name().toLowerCase()).executes(ctx -> {
                    p.apply(KestrelConfig.get());
                    KestrelConfig.save();
                    KestrelCulling.clear();
                    say(ctx, "Kestrel preset applied: " + p.name().toLowerCase());
                    return 1;
                }));
            }
            root.then(preset);

            dispatcher.register(root);
        });
    }
}
