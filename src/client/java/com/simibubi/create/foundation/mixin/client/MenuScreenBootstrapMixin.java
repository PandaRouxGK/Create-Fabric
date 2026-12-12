package com.simibubi.create.foundation.mixin.client;

import com.simibubi.create.CreateClient;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** 26.4 builds the menu screens from a client registry, so Create adds its screens to that registry. */
@Mixin(MenuScreens.class)
abstract class MenuScreenBootstrapMixin {
    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void create$registerScreens(WritableRegistry<MenuScreens.ScreenConstructor<?, ?>> registry, CallbackInfo ci) {
        CreateClient.bootstrapMenuScreens(registry);
    }
}
