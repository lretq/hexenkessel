package io.github.lretq.hexenkessel.blocks;

import io.github.lretq.hexenkessel.HexenKessel;
import io.github.lretq.hexenkessel.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;

import java.util.function.ToIntFunction;

public class CampfireMountBlock extends Block {
	// fluid level
	public static final IntegerProperty LEVEL = IntegerProperty.create("level", 0, 4);

	// cauldron mounted
	public static final EnumProperty<CauldronTier> TIER = EnumProperty.create("tier", CauldronTier.class);

	public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;

	// cauldron on top => less light comes through
	public static final ToIntFunction<BlockState> LIGHT_EMISSION =
		(state) -> state.getValue(TIER) != CauldronTier.NONE ? 10 : 12;

	public CampfireMountBlock(Properties properties) {
		super(properties);
		registerDefaultState(stateDefinition.any()
			.setValue(TIER, CauldronTier.NONE)
			.setValue(LEVEL, 0)
			.setValue(FACING, Direction.NORTH)
		);
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(TIER, LEVEL, FACING);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level,
										  BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
		if (state.getValue(TIER) == CauldronTier.NONE) {
			CauldronTier tier = CauldronTier.of(stack);
			if (tier == CauldronTier.NONE) {
				return InteractionResult.TRY_WITH_EMPTY_HAND;
			}
			if (!level.isClientSide()) {
				level.setBlockAndUpdate(pos, state.setValue(TIER, tier));
				stack.consume(1, player);
			}
			return InteractionResult.SUCCESS;
		}

		return InteractionResult.PASS;
	}

	@Override
	public @Nullable BlockState getStateForPlacement(final BlockPlaceContext context) {
		return defaultBlockState()
			.setValue(FACING, context.getHorizontalDirection().getOpposite());
	}
}
