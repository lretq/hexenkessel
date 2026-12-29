package io.github.lretq.hexenkessel.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

// Don't reuse AbstractCauldronBlock behaviours: We don't want lava nor the other fancy cauldron stuff
public class BaseCauldronBlock extends Block {
	// water level
	public static final IntegerProperty LEVEL = IntegerProperty.create("level", 0, 3);

	// cauldron tier:
	// copper, gold, diamond, netherite
	// from lowest to highest
	private final int tier;

	public BaseCauldronBlock(int tier, BlockBehaviour.Properties properties) {
		super(properties);
		this.tier = tier;
		registerDefaultState(stateDefinition.any().setValue(LEVEL, 0));
	}

	public static BlockBehaviour.Properties getDefaultProperties() {
		return BlockBehaviour.Properties.of();
	}

	public int getTier() {
		return tier;
	}


	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(LEVEL);
	}



	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level,
										  BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
		if (!stack.is(Items.WATER_BUCKET) || state.getValue(LEVEL) == 3) {
			return super.useItemOn(stack, state, level, pos, player, hand, hit);
		}

		if (!level.isClientSide()) {
			level.setBlockAndUpdate(pos, state.setValue(LEVEL, 3));
			player.setItemInHand(hand,
				ItemUtils.createFilledResult(stack, player, new ItemStack(Items.BUCKET)));
			level.playSound(null, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
		}
		return InteractionResult.SUCCESS;
	}
}
