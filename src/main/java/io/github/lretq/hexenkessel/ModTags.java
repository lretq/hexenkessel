package io.github.lretq.hexenkessel;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {
	public static final TagKey<Item> CAULDRONS =
		TagKey.create(Registries.ITEM, HexenKessel.id("cauldrons"));
}
