package io.github.lretq.hexenkessel;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
	public static final TagKey<Item> CAULDRON_ITEMS =
		TagKey.create(Registries.ITEM, HexenKessel.id("cauldrons"));

	public static final TagKey<Block> CAULDRON_BLOCKS =
		TagKey.create(Registries.BLOCK, HexenKessel.id("cauldrons"));
}
