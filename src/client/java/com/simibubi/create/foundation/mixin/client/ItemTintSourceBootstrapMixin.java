package com.simibubi.create.foundation.mixin.client;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.foundation.render.ClientModelRegistries;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.color.item.ItemTintSources;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** 26.4 reads the item tint sources from a client registry, so Create adds its codec to that registry. */
@Mixin(ItemTintSources.class)
abstract class ItemTintSourceBootstrapMixin {
    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void create$registerTintSources(WritableRegistry<MapCodec<? extends ItemTintSource>> registry, CallbackInfo ci) {
        ClientModelRegistries.applyItemTintSources(registry);
    }
}
