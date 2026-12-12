package com.simibubi.create.foundation.utility;

import java.util.Optional;
import java.util.function.Function;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.sounds.BlockSoundCollection;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.state.BlockState;

/**
 * In 26.4 the sound type of a block is the data-driven {@link BlockSoundSet} registry. A sound set
 * keeps one optional event per action, so the former SoundType getters now pick an action out of a
 * {@link BlockSoundCollection} or out of the sound set of a block state.
 */
public final class BlockSoundCompat {
	private static final Holder<SoundEvent> FALLBACK = Holder.direct(SoundEvents.ITEM_PICKUP);

	public static Holder<SoundEvent> breakSound(BlockSoundCollection<Optional<Holder<SoundEvent>>> sounds) {
		return sounds.breakSound().orElse(FALLBACK);
	}

	public static Holder<SoundEvent> stepSound(BlockSoundCollection<Optional<Holder<SoundEvent>>> sounds) {
		return sounds.stepSound().orElse(FALLBACK);
	}

	public static Holder<SoundEvent> placeSound(BlockSoundCollection<Optional<Holder<SoundEvent>>> sounds) {
		return sounds.placeSound().orElse(FALLBACK);
	}

	public static Holder<SoundEvent> hitSound(BlockSoundCollection<Optional<Holder<SoundEvent>>> sounds) {
		return sounds.hitSound().orElse(FALLBACK);
	}

	public static Holder<SoundEvent> fallSound(BlockSoundCollection<Optional<Holder<SoundEvent>>> sounds) {
		return sounds.fallSound().orElse(FALLBACK);
	}

	public static BlockSoundSet of(BlockState state, LevelReader level) {
		return state.getSounds(level);
	}

	public static Holder<SoundEvent> placeSound(BlockState state, LevelReader level) {
		return of(state, level).placeSound().orElse(FALLBACK);
	}

	public static Holder<SoundEvent> placeSound(BlockSoundSet sounds) {
		return sounds.placeSound().orElse(FALLBACK);
	}

	public static Holder<SoundEvent> hitSound(BlockSoundSet sounds) {
		return sounds.hitSound().orElse(FALLBACK);
	}

	public static Holder<SoundEvent> breakSound(BlockSoundSet sounds) {
		return sounds.breakSound().orElse(FALLBACK);
	}

	public static Holder<SoundEvent> hitSound(BlockState state, LevelReader level) {
		return of(state, level).hitSound().orElse(FALLBACK);
	}

	public static Holder<SoundEvent> breakSound(BlockState state, LevelReader level) {
		return of(state, level).breakSound().orElse(FALLBACK);
	}

	/** For callers that need the raw event, such as an entity sound field. */
	public static SoundEvent event(Optional<Holder<SoundEvent>> sound) {
		return sound.orElse(FALLBACK).value();
	}

	public static SoundEvent event(Function<BlockSoundCollection<Optional<Holder<SoundEvent>>>, Optional<Holder<SoundEvent>>> action,
		BlockSoundCollection<Optional<Holder<SoundEvent>>> sounds) {
		return event(action.apply(sounds));
	}

	private BlockSoundCompat() {}
}
