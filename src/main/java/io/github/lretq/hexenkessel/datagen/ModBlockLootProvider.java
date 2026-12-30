package io.github.lretq.hexenkessel.datagen;

import io.github.lretq.hexenkessel.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootProvider extends FabricBlockLootSubProvider {
	protected ModBlockLootProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(packOutput, registriesFuture);
	}

	@Override
	public void generate() {
		add(ModBlocks.CAMPFIRE_MOUNT, this::createDoorTable);
		ModBlocks.CAULDRON_BLOCKS.forEach(this::dropSelf);
	}
}
