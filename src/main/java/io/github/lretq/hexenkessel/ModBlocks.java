package io.github.lretq.hexenkessel;

import io.github.lretq.hexenkessel.blocks.BaseCauldronBlock;
import io.github.lretq.hexenkessel.blocks.CampfireMountBlock;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.List;
import java.util.function.Function;

public class ModBlocks {
	public static final Block COPPER_CAULDRON = register(
		ModBlockIds.COPPER_CAULDRON,
		BaseCauldronBlock::new,
		cauldronProperties(3.0F, 6.0F)
	);

	public static final Block GOLD_CAULDRON = register(
		ModBlockIds.GOLD_CAULDRON,
		BaseCauldronBlock::new,
		cauldronProperties(3.0F, 6.0F)
	);

	public static final Block DIAMOND_CAULDRON = register(
		ModBlockIds.DIAMOND_CAULDRON,
		BaseCauldronBlock::new,
		cauldronProperties(5.0F, 6.0F)
	);

	public static final Block NETHERITE_CAULDRON = register(
		ModBlockIds.NETHERITE_CAULDRON,
		BaseCauldronBlock::new,
		cauldronProperties(50.0F, 1200.0F),
		new Item.Properties().fireResistant()
	);

	public static final List<Block> CAULDRON_BLOCKS = List.of(
		COPPER_CAULDRON,
		GOLD_CAULDRON,
		DIAMOND_CAULDRON,
		NETHERITE_CAULDRON
	);

	public static final Block CAMPFIRE_MOUNT = register(
		ModBlockIds.CAMPFIRE_MOUNT,
		CampfireMountBlock::new,
		BlockBehaviour.Properties.of()
			.noOcclusion()
			.lightLevel(CampfireMountBlock.LIGHT_EMISSION)
			.strength(1.5F)
	);

	private static BlockBehaviour.Properties cauldronProperties(float destroyTime, float explosionResistance) {
		return BlockBehaviour.Properties.of()
			.strength(destroyTime, explosionResistance)
			.requiresCorrectToolForDrops()
			.sound(BlockSoundSets.METAL)
			.noOcclusion();
	}

	private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
		return register(id, blockFactory, properties, new Item.Properties());
	}

	private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties blockProperties, Item.Properties itemProperties) {
		// Create the block instance
		Block block = register(id.block(), blockFactory, blockProperties);

		// Create the block item instance
		BlockItem blockItem = new BlockItem(block, itemProperties.useBlockDescriptionPrefix().setId(id.item()));
		Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

		return block;
	}

		private static Block register(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
		// Create the block instance
		Block block = blockFactory.apply(properties.setId(id));

		return Registry.register(BuiltInRegistries.BLOCK, id, block);
	}

	public static void initialize() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(tab -> {
			tab.accept(COPPER_CAULDRON);
			tab.accept(GOLD_CAULDRON);
			tab.accept(DIAMOND_CAULDRON);
			tab.accept(NETHERITE_CAULDRON);
			tab.accept(CAMPFIRE_MOUNT);
		});
	}
}
