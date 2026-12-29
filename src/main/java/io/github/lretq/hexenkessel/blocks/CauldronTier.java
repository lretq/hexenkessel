package io.github.lretq.hexenkessel.blocks;

import io.github.lretq.hexenkessel.ModBlockIds;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;

import java.util.Locale;

public enum CauldronTier implements StringRepresentable {
	NONE, COPPER, GOLD, DIAMOND, NETHERITE;

	@Override
	public String getSerializedName() {
		return name().toLowerCase(Locale.ROOT);
	}

	public static CauldronTier of(ItemStack stack) {
		if (stack.is(ModBlockIds.COPPER_CAULDRON.item())) return COPPER;
		if (stack.is(ModBlockIds.GOLD_CAULDRON.item())) return GOLD;
		if (stack.is(ModBlockIds.DIAMOND_CAULDRON.item())) return DIAMOND;
		if (stack.is(ModBlockIds.NETHERITE_CAULDRON.item())) return NETHERITE;
		return NONE;
	}
}
