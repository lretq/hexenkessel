package io.github.lretq.hexenkessel;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

public class ModBlockIds {
	public static final ResourceKey<Block> COPPER_CAULDRON = create("copper_cauldron");
	public static final ResourceKey<Block> GOLD_CAULDRON = create("gold_cauldron");
	public static final ResourceKey<Block> DIAMOND_CAULDRON = create("diamond_cauldron");
	public static final ResourceKey<Block> NETHERITE_CAULDRON = create("netherite_cauldron");

	public static ResourceKey<Block> create(String name) {
		// Create the item key.
		return ResourceKey.create(Registries.BLOCK, HexenKessel.id(name));
	}
}
