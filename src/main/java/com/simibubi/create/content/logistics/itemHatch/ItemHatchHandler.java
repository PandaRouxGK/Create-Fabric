package com.simibubi.create.content.logistics.itemHatch;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringSettings;
import com.simibubi.create.foundation.utility.LoadedLevelAccess;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.world.InteractionResult;
/** Source forced block interaction while sneaking, without bypassing the actual filter/protection path. */
public final class ItemHatchHandler {
 public static void register(){com.simibubi.create.foundation.utility.CoreUseBlockCallbacks.register((player,level,hand,hit)->{var pos=hit.getBlockPos();var state=LoadedLevelAccess.blockState(level,pos);if(!(state.getBlock() instanceof ItemHatchBlock hatch))return InteractionResult.PASS;var filtering=FilteringSettings.interact(level,player,hand,hit);return filtering!=InteractionResult.PASS?filtering:hatch.deposit(player.getItemInHand(hand),state,level,pos,player);});}
 private ItemHatchHandler(){}
}
