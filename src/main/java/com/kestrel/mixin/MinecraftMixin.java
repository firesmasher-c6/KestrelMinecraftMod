package com.kestrel.mixin;

import com.kestrel.optimizer.KestrelFrames;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {

    /** Called once per rendered frame; feeds the FPS counter used by the adaptive governor. */
    @Inject(method = "runTick", at = @At("HEAD"), require = 0)
    private void kestrel$onFrame(boolean renderLevel, CallbackInfo ci) {
        KestrelFrames.onFrame();
    }
}
