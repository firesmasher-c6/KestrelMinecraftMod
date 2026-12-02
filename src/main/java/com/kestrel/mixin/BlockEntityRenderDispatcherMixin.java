package com.kestrel.mixin;

import com.kestrel.config.KestrelConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityRenderDispatcher.class)
public class BlockEntityRenderDispatcherMixin {

    @Inject(method = "tryExtractRenderState", at = @At("HEAD"), cancellable = true, require = 1)
    private <E extends BlockEntity> void kestrel$limitBlockEntityDistance(
            E blockEntity, float partialTick,
            ModelFeatureRenderer.CrumblingOverlay breakProgress,
            CallbackInfoReturnable<BlockEntityRenderState> cir) {
        KestrelConfig config = KestrelConfig.get();
        int distanceChunks = config.enabled ? config.blockEntityDistanceChunks : 0;
        if (distanceChunks <= 0) return;

        Vec3 cameraPosition = Minecraft.getInstance().gameRenderer.getMainCamera().position();
        double maxDistance = distanceChunks * 16.0;
        if (blockEntity.getBlockPos().distToCenterSqr(cameraPosition) > maxDistance * maxDistance) {
            cir.setReturnValue(null);
        }
    }
}
