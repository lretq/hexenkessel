package io.github.lretq.hexenkessel;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HexenKessel implements ModInitializer {
	public static final String ID = "hexenkessel";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	public static Identifier id(String name) {
		return Identifier.fromNamespaceAndPath(ID, name);
	}

	@Override
	public void onInitialize() {
		LOGGER.info("pretty pink princess ponies prancing perpendicular");
		ModItems.initialize();
		ModBlocks.initialize();
		ModBlockEntities.initialize();
	}
}
