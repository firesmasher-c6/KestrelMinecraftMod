package com.kestrel;

import com.kestrel.command.KestrelCommands;
import com.kestrel.config.KestrelConfig;
import com.kestrel.culling.KestrelCulling;
import com.kestrel.gui.KestrelConfigScreen;
import com.kestrel.optimizer.KestrelAdaptive;
import com.kestrel.optimizer.KestrelOptionOverrides;
import com.kestrel.optimizer.KestrelParticles;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class KestrelMod implements ClientModInitializer {

    private static KeyMapping toggleKey;
    private static KeyMapping configKey;

    @Override
    public void onInitializeClient() {
        KestrelConfig.load();
        KestrelCommands.register();

        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.kestrel.toggle", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, KeyMapping.Category.MISC));
        configKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.kestrel.config", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.consumeClick()) {
                KestrelConfig cfg = KestrelConfig.get();
                cfg.enabled = !cfg.enabled;
                KestrelConfig.save();
                if (!cfg.enabled) KestrelCulling.clear();
                if (client.player != null) {
                    client.player.displayClientMessage(
                            Component.translatable(cfg.enabled ? "kestrel.msg.on" : "kestrel.msg.off"), true);
                }
            }
            while (configKey.consumeClick()) {
                client.setScreen(KestrelConfigScreen.create(client.screen));
            }
            if (KestrelCommands.consumeOpenConfig()) {
                client.setScreen(KestrelConfigScreen.create(null));
            }

            KestrelParticles.tick();
            KestrelCulling.update(client);
            KestrelOptionOverrides.tick(client);
            KestrelAdaptive.tick(client);
        });

        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            KestrelOptionOverrides.restoreAll();
            KestrelAdaptive.restore(client);
            if (client.options != null) client.options.save();
        });
    }
}
