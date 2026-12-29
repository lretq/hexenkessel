package io.github.lretq.hexenkessel;

import io.github.lretq.hexenkessel.blocks.BaseCauldronBlock;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
	public static final Block COPPER_CAULDRON = registerCauldron(
		ModItemIds.COPPER_CAULDRON,
		ModBlockIds.COPPER_CAULDRON,
		1, 3.0F, 6.0F
	);

	public static final Block GOLD_CAULDRON = registerCauldron(
		ModItemIds.GOLD_CAULDRON,
		ModBlockIds.GOLD_CAULDRON,
		2, 3.0F, 6.0F
	);

	public static final Block DIAMOND_CAULDRON = registerCauldron(
		ModItemIds.DIAMOND_CAULDRON,
		ModBlockIds.DIAMOND_CAULDRON,
		3, 5.0F, 6.0F
	);

	public static final Block NETHERITE_CAULDRON = registerCauldron(
		ModItemIds.NETHERITE_CAULDRON,
		ModBlockIds.NETHERITE_CAULDRON,
		4, 50.0F, 1200.0F
	);

	public static Block registerCauldron(ResourceKey<Item> itemKey, ResourceKey<Block> blockKey,
										int tier, float destroyTime, float explosionResistance) {
		BlockBehaviour.Properties settings = BlockBehaviour.Properties.of()
			.setId(blockKey)
			.strength(destroyTime, explosionResistance)
			.requiresCorrectToolForDrops()
			.sound(BlockSoundSets.METAL)
			.noOcclusion();

		Block block = new BaseCauldronBlock(tier, settings);
		Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

		Item.Properties properties = new Item.Properties()
			.setId(itemKey)
			.useBlockDescriptionPrefix();

		// netherite shouldnt burn
		if (tier == 4) properties.fireResistant();

		Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, properties));

		return block;
	}

	public static void initialize() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(tab -> {
			tab.accept(COPPER_CAULDRON);
			tab.accept(GOLD_CAULDRON);
			tab.accept(DIAMOND_CAULDRON);
			tab.accept(NETHERITE_CAULDRON);
		});
	}
}
