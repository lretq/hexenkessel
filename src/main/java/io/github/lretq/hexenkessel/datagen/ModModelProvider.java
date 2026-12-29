package io.github.lretq.hexenkessel.datagen;

import io.github.lretq.hexenkessel.HexenKessel;
import io.github.lretq.hexenkessel.ModBlocks;
import io.github.lretq.hexenkessel.blocks.CampfireMountBlock;
import io.github.lretq.hexenkessel.blocks.CauldronTier;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;

import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {
	private static final TextureSlot CAULDRON = TextureSlot.create("3");

	public ModModelProvider(FabricPackOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(BlockModelGenerators generator) {
		generator.blockStateOutput.accept(
			MultiVariantGenerator.dispatch(ModBlocks.CAMPFIRE_MOUNT)
				.with(PropertyDispatch.initial(CampfireMountBlock.TIER, CampfireMountBlock.LEVEL)
					.generate((tier, level) -> BlockModelGenerators.plainVariant(
						model(generator, tier, level)
					)))
		);
	}

	private static Identifier model(BlockModelGenerators generator, CauldronTier tier, int level) {
		if (tier == CauldronTier.NONE) {
			return HexenKessel.id("block/campfire_mount");
		}

		ModelTemplate template = new ModelTemplate(
			Optional.of(HexenKessel.id("block/campfire_mount_cauldron_"+level)),
			Optional.empty(),
			CAULDRON);

		Identifier texture = HexenKessel.id("block/" + tier.getSerializedName() + "_cauldron");

		return template.create(
			HexenKessel.id("block/campfire_mount_" + tier.getSerializedName() + "_" + level),
			new TextureMapping().put(CAULDRON, new Material(texture)),
			generator.modelOutput);
	}

	@Override
	public void generateItemModels(ItemModelGenerators generator) {}

	@Override
	public String getName() {
		return "HexenKesselModelProvider";
	}
}
