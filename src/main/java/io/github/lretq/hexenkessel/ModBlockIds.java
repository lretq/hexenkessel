package io.github.lretq.hexenkessel;

import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

public class ModBlockIds {
	public static final BlockItemId COPPER_CAULDRON = create("copper_cauldron");
	public static final BlockItemId GOLD_CAULDRON = create("gold_cauldron");
	public static final BlockItemId DIAMOND_CAULDRON = create("diamond_cauldron");
	public static final BlockItemId NETHERITE_CAULDRON = create("netherite_cauldron");

	public static final BlockItemId CAMPFIRE_MOUNT = create("campfire_mount");

	public static BlockItemId create(String name) {
		// Create the item key.
		Identifier id = HexenKessel.id(name);
		return BlockItemId.create(id, id);
	}
}
