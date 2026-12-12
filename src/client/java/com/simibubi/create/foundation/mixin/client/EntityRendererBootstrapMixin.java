package com.simibubi.create.foundation.mixin.client;

import com.simibubi.create.CreateClient;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** 26.4 builds the entity renderers from a client registry, so Create adds its renderers to that registry. */
@Mixin(EntityRenderers.class)
abstract class EntityRendererBootstrapMixin {
    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void create$registerRenderers(WritableRegistry<EntityRendererProvider<?>> registry, CallbackInfo ci) {
        CreateClient.bootstrapEntityRenderers(registry);
    }
}
