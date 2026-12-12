package com.simibubi.create.foundation.render;

import java.util.LinkedHashMap;
import java.util.Map;

import com.mojang.serialization.MapCodec;

import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

/**
 * 26.4 keeps the client item tint sources and item model properties in client registries that vanilla fills while
 * it bootstraps. Create queues its own entries here and the bootstrap mixins add them to the same registries.
 */
public final class ClientModelRegistries {
	private static final Map<Identifier, MapCodec<? extends ItemTintSource>> ITEM_TINT_SOURCES = new LinkedHashMap<>();
	private static final Map<Identifier, SelectItemModelProperty.Type<?, ?>> ITEM_MODEL_PROPERTIES = new LinkedHashMap<>();

	public static void itemTintSource(Identifier id, MapCodec<? extends ItemTintSource> codec) {
		ITEM_TINT_SOURCES.put(id, codec);
	}

	public static void itemModelProperty(Identifier id, SelectItemModelProperty.Type<?, ?> type) {
		ITEM_MODEL_PROPERTIES.put(id, type);
	}

	static {
		// Vanilla bootstraps these client registries before mod client init runs, so Create's own entries are
		// queued as soon as this class loads (the bootstrap mixins reference it).
		ITEM_TINT_SOURCES.put(com.simibubi.create.Create.asResource("chromatic_compound"),
			com.simibubi.create.content.legacy.ChromaticCompoundColor.MAP_CODEC);
		ITEM_MODEL_PROPERTIES.put(com.simibubi.create.content.equipment.clipboard.ClipboardOverrides.ClipboardType.ID,
			com.simibubi.create.content.equipment.clipboard.ClipboardClient.modelPropertyType());
	}

	public static void applyItemTintSources(WritableRegistry<MapCodec<? extends ItemTintSource>> registry) {
		ITEM_TINT_SOURCES.forEach((id, codec) -> Registry.register(registry,
			ResourceKey.create(ClientRegistries.ITEM_TINT_SOURCE_TYPE, id), codec));
	}

	public static void applyItemModelProperties(WritableRegistry<SelectItemModelProperty.Type<?, ?>> registry) {
		ITEM_MODEL_PROPERTIES.forEach((id, type) -> Registry.register(registry,
			ResourceKey.create(ClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE, id), type));
	}

	private ClientModelRegistries() {}
}
