package io.github.lretq.hexenkessel;

import io.github.lretq.hexenkessel.blocks.CampfireMountBlock;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Brightness;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class HexenKessel implements ModInitializer, ClientModInitializer {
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

	@Override
	public void onInitializeClient() {
		LevelExtractionEvents.AFTER_BLOCK_OUTLINE_EXTRACTION.register(((context, result) -> {
			BlockOutlineRenderState outline = context.levelState().blockOutlineRenderState;
			if (outline == null) return;

			BlockState state = context.level().getBlockState(outline.pos());
			if (!(state.getBlock() instanceof CampfireMountBlock campfireMountBlock)) return;

			context.levelState().blockOutlineRenderState = new BlockOutlineRenderState(
				outline.pos(),
				outline.isTranslucent(),
				outline.highContrast(),
				campfireMountBlock.fullShape(state)
			);
		}));

		BlockColorRegistry.register(List.of(new BlockTintSource() {
			@Override
			public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
				int[] colors = {0xFF00FF, 0x00FF00, 0xFF0000}; // magenta, lime, red
				int ticksPerColor = 40; // 2 seconds per color

				var clientLevel = Minecraft.getInstance().level;
				long time = clientLevel == null ? 0 : clientLevel.getGameTime();

				int cycle = colors.length * ticksPerColor;
				int step = (int) Math.floorMod(time + (pos.getX() + pos.getZ()) * 5L, (long) cycle);
				int index = step / ticksPerColor;
				float t = (step % ticksPerColor) / (float) ticksPerColor;

				return ARGB.opaque(ARGB.srgbLerp(t, colors[index], colors[(index + 1) % colors.length]));
			}

			@Override
			public int color(BlockState state) {
				return ARGB.opaque(0xFFDAB9); // Color code in hex format
			}
		}), ModBlocks.CAMPFIRE_MOUNT);
	}
}
