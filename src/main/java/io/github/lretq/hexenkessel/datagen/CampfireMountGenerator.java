package io.github.lretq.hexenkessel.datagen;

import io.github.lretq.hexenkessel.HexenKessel;
import io.github.lretq.hexenkessel.ModBlocks;
import io.github.lretq.hexenkessel.blocks.CampfireMountBlock;
import io.github.lretq.hexenkessel.blocks.CauldronTier;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

import java.util.Optional;

public class CampfireMountGenerator {
	private static final TextureSlot CAULDRON = TextureSlot.create("3");

	private static ModelTemplate template(Block block, int level) {
		return new ModelTemplate(
			Optional.of(ModelLocationUtils.getModelLocation(block, "_cauldron_" + level)),
			Optional.empty(),
			CAULDRON);
	}

	private static TextureMapping textures(CauldronTier tier) {
		return new TextureMapping().put(CAULDRON,
			new Material(HexenKessel.id("block/" + tier.getSerializedName() + "_cauldron")));
	}

	private static Identifier model(BlockModelGenerators generator, Block block, CauldronTier tier, int level) {
		if (tier == CauldronTier.NONE) return ModelLocationUtils.getModelLocation(block);

		return template(block, level).create(
			ModelLocationUtils.getModelLocation(block, "_" + tier.getSerializedName() + "_" + level),
			textures(tier),
			generator.modelOutput);
	}

	private static BlockModelDefinitionGenerator blockStates(BlockModelGenerators generator, Block block) {
		return MultiVariantGenerator.dispatch(ModBlocks.CAMPFIRE_MOUNT)
			.with(PropertyDispatch.initial(CampfireMountBlock.TIER, CampfireMountBlock.LEVEL, CampfireMountBlock.HALF)
				.generate((tier, level, half) -> BlockModelGenerators.plainVariant(
					half == DoubleBlockHalf.UPPER ? HexenKessel.id("block/campfire_mount_upper")
						: model(generator, block, tier, level)
				)))
			.with(PropertyDispatch.modify(CampfireMountBlock.FACING)
				.select(Direction.NORTH, variant -> variant)
				.select(Direction.EAST, BlockModelGenerators.Y_ROT_90)
				.select(Direction.SOUTH, BlockModelGenerators.Y_ROT_180)
				.select(Direction.WEST, BlockModelGenerators.Y_ROT_270));

	}

	public static void register(BlockModelGenerators generator, Block block) {
		generator.blockStateOutput.accept(blockStates(generator, block));
	}
}
