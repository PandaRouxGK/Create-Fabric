package com.simibubi.create.content.redstone.nixieTube;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.BlendFactor;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;

/** Native RenderPearl source glow: SRC_ALPHA/ONE, full bright, no diffuse shading or culling. */
public final class NixieSignalRenderTypes {
    // Native26.3 EYES is TRANSLUCENT and BlendFunction.ADDITIVE is ONE/ONE.
    // Neither has the original Create additive equation; retain its exact factors explicitly.
    private static final EntityRenderPipelineVariant ADDITIVE_VARIANT=new EntityRenderPipelineVariant(
        "create_nixie_signal_additive",
        new ColorTargetState(new BlendFunction(BlendFactor.SRC_ALPHA,BlendFactor.ONE)),
        DepthStencilState.DEFAULT,
        EntityRenderPipelineVariant.Lighting.NONE,
        true,false,false,false,false,true,false,false,true);
    private static final EntityRenderPipelineVariant CORE_VARIANT=new EntityRenderPipelineVariant(
        "create_nixie_signal_core",
        new ColorTargetState(BlendFunction.TRANSLUCENT),
        DepthStencilState.DEFAULT,
        EntityRenderPipelineVariant.Lighting.NONE,
        true,false,false,true,false,true,false,false,false);
    public static final RenderPipeline ADDITIVE_PIPELINE=RenderPipelines.entity(
        new RenderPipelines.EntityParameters(ADDITIVE_VARIANT,null));
    public static final RenderPipeline CORE_PIPELINE=RenderPipelines.entity(
        new RenderPipelines.EntityParameters(CORE_VARIANT,null));
    public static final RenderType ADDITIVE=create("create_nixie_signal_additive",ADDITIVE_VARIANT);
    public static final RenderType CORE=create("create_nixie_signal_core",CORE_VARIANT);
    private static RenderType create(String name,EntityRenderPipelineVariant variant){
        return RenderType.create(name,RenderSetup.builder(stage->RenderPipelines.entity(
                new RenderPipelines.EntityParameters(variant,stage)))
            .withTexture("Sampler0",TextureAtlas.LOCATION_BLOCKS).sortOnUpload().createRenderSetup());
    }
    /** Called by model registration during client initialization, before shader resource reload. */
    public static void register(){}
    private NixieSignalRenderTypes(){}
}
