package com.simibubi.create.content.fluids;

import net.minecraft.core.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.material.*;

/** Native Minecraft implementation of Create's paired source/flowing fluids. */
public abstract class CreateFlowingFluid extends FlowingFluid {
    public static final class Family {
        public final boolean virtual;
        public final int viscosity;
        public final CreateFlowingFluid source,flowing;
        public Block block=Blocks.AIR;
        public Item bucket=Items.AIR;
        public Family(boolean virtual,int viscosity){this.virtual=virtual;this.viscosity=viscosity;source=new Source(this);flowing=new Flowing(this);}
    }
    protected final Family family;
    private CreateFlowingFluid(Family family){super(Fluid.Properties.of());this.family=family;}
    @Override public ResourceKey<Item> getBucket(){return family.bucket==Items.AIR?null:BuiltInRegistries.ITEM.getResourceKey(family.bucket).orElse(null);}
    @Override protected BlockState createLegacyBlock(FluidState state){return family.virtual?Blocks.AIR.defaultBlockState():family.block.defaultBlockState().setValue(LiquidBlock.LEVEL,getLegacyLevel(state));}
    @Override protected boolean canConvertToSource(ServerLevel level){return false;}
    @Override protected int getSlopeFindDistance(LevelReader level){return 3;}
    @Override protected int getDropOff(LevelReader level){return 2;}
    @Override public int getTickDelay(LevelReader level){return 25;}
    @Override protected float getExplosionResistance(){return 100;}
    @Override protected boolean canBeReplacedWith(FluidState state,BlockGetter level,BlockPos pos,FluidState fluid,Direction side){return false;}
    @Override protected void beforeDestroyingBlock(LevelAccessor level,BlockPos pos,BlockState state){
        Block.dropResources(state,level,pos,state.hasBlockEntity()?level.getBlockEntity(pos):null);
    }
    @Override public java.util.Optional<net.minecraft.sounds.SoundEvent> getPickupSound(){return java.util.Optional.of(SoundEvents.BUCKET_FILL);}
    public static Fluid still(Fluid fluid){return fluid instanceof CreateFlowingFluid create?create.family.source:fluid;}
    public static Fluid flowing(Fluid fluid){return fluid instanceof CreateFlowingFluid create?create.family.flowing:fluid;}
    /** 26.4 keeps the source and flowing states of one vanilla fluid in a single Fluid, so only the paired Create families need a family-wide comparison. */
    public static boolean isSame(Fluid first,Fluid second){
        if(first==second)return true;
        if(first instanceof CreateFlowingFluid create)return create.family.source==second||create.family.flowing==second;
        if(second instanceof CreateFlowingFluid create)return create.family.source==first||create.family.flowing==first;
        return false;
    }
    private static final class Source extends CreateFlowingFluid {
        Source(Family family){super(family);}
        @Override public boolean isSource(FluidState state){return true;}
        @Override public int getAmount(FluidState state){return family.virtual?0:8;}
    }
    private static final class Flowing extends CreateFlowingFluid {
        Flowing(Family family){super(family);registerDefaultState(defaultFluidState().setValue(LEVEL,7));}
        @Override public boolean isSource(FluidState state){return false;}
        @Override public int getAmount(FluidState state){return family.virtual?0:state.getValue(LEVEL);}
    }
}
