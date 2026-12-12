package com.simibubi.create.foundation.mixin.client;

import com.simibubi.create.CreateClient;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** 26.4 builds the block entity renderers from a client registry, so Create adds its renderers to that registry. */
@Mixin(BlockEntityRenderers.class)
abstract class BlockEntityRendererBootstrapMixin {
    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void create$registerRenderers(WritableRegistry<BlockEntityRendererProvider<?, ?>> registry, CallbackInfo ci) {
        CreateClient.bootstrapBlockEntityRenderers(registry);
    }
}
