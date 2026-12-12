package com.simibubi.create.foundation.mixin.accessor;

import java.util.List;

import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(DispenserBlock.class)
public interface DispenserBlockAccessor {
    @Invoker("getDispenseMethods")
    List<DispenseBehavior> create$callGetDispenseMethods(ServerLevel level, ItemStack stack);
}
