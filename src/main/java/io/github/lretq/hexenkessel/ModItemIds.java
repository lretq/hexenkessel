package io.github.lretq.hexenkessel;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {
	public static final ResourceKey<Item> WOODEN_SPOON = create("wooden_spoon");

	public static final ResourceKey<Item> COPPER_CAULDRON = create("copper_cauldron");
	public static final ResourceKey<Item> GOLD_CAULDRON = create("gold_cauldron");
	public static final ResourceKey<Item> DIAMOND_CAULDRON = create("diamond_cauldron");
	public static final ResourceKey<Item> NETHERITE_CAULDRON = create("netherite_cauldron");

	public static ResourceKey<Item> create(String name) {
		// Create the item key.
		return ResourceKey.create(Registries.ITEM, HexenKessel.id(name));
	}
}
