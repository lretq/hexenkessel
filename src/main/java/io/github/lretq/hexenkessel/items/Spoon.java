package io.github.lretq.hexenkessel.items;

import io.github.lretq.hexenkessel.HexenKessel;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class Spoon extends Item {
	// TODO: remove minecraft cauldron from list, was for testing
	private static final TagKey<Block> CAULDRONS = TagKey.create(Registries.BLOCK,
		HexenKessel.id("cauldrons"));

	public Spoon(Properties properties) {
		super(properties);
	}


	@Override
	public InteractionResult useOn(final UseOnContext context) {
		BlockState state = context.getClickedBlockState();

		if (!state.is(CAULDRONS)) return InteractionResult.PASS;

		if (context.getPlayer() != null) {
			// 10 ticks = 0.5s
			// NOTE: higher tier => faster stirring?
			context.getPlayer().getCooldowns()
				.addCooldown(context.getItemInHand(), 10);
		}

		HexenKessel.LOGGER.info("stir the pot");
		return InteractionResult.SUCCESS;
	}
}
