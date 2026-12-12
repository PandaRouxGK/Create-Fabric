package com.simibubi.create.foundation.mixin.client;

import com.simibubi.create.foundation.render.ClientModelRegistries;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** 26.4 reads the item model properties from a client registry, so Create adds its type to that registry. */
@Mixin(SelectItemModelProperties.class)
abstract class SelectItemModelPropertyBootstrapMixin {
    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void create$registerModelProperties(WritableRegistry<SelectItemModelProperty.Type<?, ?>> registry, CallbackInfo ci) {
        ClientModelRegistries.applyItemModelProperties(registry);
    }
}
