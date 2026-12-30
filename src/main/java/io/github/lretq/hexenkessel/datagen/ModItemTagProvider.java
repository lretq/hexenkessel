package io.github.lretq.hexenkessel.datagen;

import io.github.lretq.hexenkessel.ModBlockIds;
import io.github.lretq.hexenkessel.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {

	public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider registries) {
		builder(ModTags.CAULDRON_ITEMS)
			.add(ModBlockIds.COPPER_CAULDRON.item())
			.add(ModBlockIds.DIAMOND_CAULDRON.item())
			.add(ModBlockIds.GOLD_CAULDRON.item())
			.add(ModBlockIds.NETHERITE_CAULDRON.item())
			.setReplace(true);
	}
}
