package com.simibubi.create.content.kinetics;

import com.simibubi.create.AllBlockEntityTypes;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public final class NativeKineticsClient {
    public static void register() {
        com.simibubi.create.foundation.item.ItemTooltipModifiers.register();
        com.simibubi.create.content.kinetics.crank.ValveHandleSettingsClient.register();
        NativeKineticsCTModel.register();
        com.simibubi.create.CreateClient.blockEntityRenderer(AllBlockEntityTypes.ENCASED_SHAFT,NativeKineticsRenderer::new);
        com.simibubi.create.CreateClient.blockEntityRenderer(AllBlockEntityTypes.ENCASED_COGWHEEL,NativeKineticsRenderer::new);
        com.simibubi.create.CreateClient.blockEntityRenderer(AllBlockEntityTypes.ENCASED_LARGE_COGWHEEL,NativeKineticsRenderer::new);
        com.simibubi.create.CreateClient.blockEntityRenderer(AllBlockEntityTypes.VALVE_HANDLE,NativeKineticsRenderer::new);
        com.simibubi.create.CreateClient.blockEntityRenderer(AllBlockEntityTypes.TURNTABLE,NativeKineticsRenderer::new);
        com.simibubi.create.CreateClient.blockEntityRenderer(AllBlockEntityTypes.FLYWHEEL,NativeKineticsRenderer::new);
    }
    private NativeKineticsClient() {}
}
