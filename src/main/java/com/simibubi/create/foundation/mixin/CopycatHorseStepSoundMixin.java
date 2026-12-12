package com.simibubi.create.foundation.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import com.simibubi.create.content.decoration.copycat.CopycatMaterialHooks;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** A horse asks for the holder of the step sound set, so the copycat material resolves there. */
@Mixin(AbstractHorse.class)
abstract class CopycatHorseStepSoundMixin {
    @WrapOperation(method="playStepSound",at=@At(value="INVOKE",target="Lnet/minecraft/world/level/block/state/BlockState;getSoundsAsHolder(Lnet/minecraft/world/level/LevelReader;)Ljava/util/Optional;"))
    private Optional<Holder<BlockSoundSet>> create$materialStep(BlockState queried,LevelReader levelReader,Operation<Optional<Holder<BlockSoundSet>>> original,BlockPos pos,BlockState floor){return original.call(CopycatMaterialHooks.material(((Entity)(Object)this).level(),pos,queried),levelReader);}
}
