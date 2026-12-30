package io.github.lretq.hexenkessel.datagen;

import io.github.lretq.hexenkessel.ModBlockIds;
import io.github.lretq.hexenkessel.ModBlocks;
import io.github.lretq.hexenkessel.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
	public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider registries) {
		builder(BlockTags.MINEABLE_WITH_AXE).add(ModBlockIds.CAMPFIRE_MOUNT);

		builder(BlockTags.MINEABLE_WITH_PICKAXE).addTag(ModTags.CAULDRON_BLOCKS);

		ModBlocks.CAULDRON_BLOCKS.forEach(block -> {
			var key = BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow();
			tag(ModTags.CAULDRON_BLOCKS).add(key);
		});
	}
}
