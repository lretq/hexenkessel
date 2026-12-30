package io.github.lretq.hexenkessel.blocks;

import io.github.lretq.hexenkessel.ModBlockEntities;
import io.github.lretq.hexenkessel.ModTags;
import io.github.lretq.hexenkessel.mixin.DoublePlantBlockInvoker;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Prediction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.function.ToIntFunction;

public class CampfireMountBlock extends BaseEntityBlock {
    // fluid level
    public static final IntegerProperty LEVEL = IntegerProperty.create("level", 0, 4);

    // cauldron mounted
    public static final EnumProperty<CauldronTier> TIER = EnumProperty.create("tier", CauldronTier.class);

    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;

    // render like a door
    public static final EnumProperty<DoubleBlockHalf> HALF = BlockStateProperties.DOUBLE_BLOCK_HALF;

    // cauldron on top => less light comes through
    public static final ToIntFunction<BlockState> LIGHT_EMISSION = (state) ->
            state.getValue(TIER) != CauldronTier.NONE ? 10 : 12;

    private static final Map<Direction, VoxelShape> MOUNT_SHAPES = Shapes.rotateHorizontal(
            Shapes.or(Block.box(5, 0, 0, 11, 1, 16), Block.box(0, 3, 1, 16, 7, 5), Block.box(11, 0, 0, 15, 4, 16),
                      Block.box(0, 3, 11, 16, 7, 15), Block.box(1, 0, 0, 5, 4, 16), Block.box(1, 0, 0, 5, 4, 16),
                      Block.box(0, 3, 11, 16, 7, 15), Block.box(11, 0, 0, 15, 4, 16), Block.box(0, 3, 1, 16, 7, 5),
                      Block.box(5, 0, 0, 11, 1, 16), Block.box(5.2, 27.9, 7, 17, 29.9, 9),
                      Block.box(-1.6, 28, 7.1, 5.2, 29.8, 8.9)));

    private static final Map<Direction, VoxelShape> CAULDRON_SHAPES = Shapes.rotateHorizontal(
            Shapes.or(Block.box(1, 0, 0, 5, 4, 16), Block.box(0, 3, 11, 16, 7, 15), Block.box(11, 0, 0, 15, 4, 16),
                      Block.box(0, 3, 1, 16, 7, 5), Block.box(5, 0, 0, 11, 1, 16), Block.box(12, 12, 3, 13, 21, 4),
                      Block.box(4, 12, 2, 12, 21, 4), Block.box(2, 12, 4, 4, 21, 12), Block.box(4, 12, 12, 12, 21, 14),
                      Block.box(12, 12, 4, 14, 21, 12), Block.box(4, 10, 4, 12, 12, 12),
                      Block.box(12, 12, 12, 13, 21, 13), Block.box(3, 12, 12, 4, 21, 13), Block.box(3, 12, 3, 4, 21, 4),
                      Block.box(3, 11, 4, 4, 12, 12), Block.box(12, 11, 4, 13, 12, 12), Block.box(4, 11, 3, 12, 12, 4),
                      Block.box(4, 11, 12, 12, 12, 13), Block.box(11, 12, 4, 12, 21, 5),
                      Block.box(11, 12, 11, 12, 21, 12), Block.box(4, 12, 11, 5, 21, 12), Block.box(4, 12, 4, 5, 21, 5),
                      Block.box(12, 21, 9.5, 13, 22, 10.5), Block.box(12, 21, 5.5, 13, 22, 6.5),
                      Block.box(3, 22, 6.5, 4, 23, 9.5), Block.box(3, 21, 5.5, 4, 22, 6.5),
                      Block.box(12, 22, 6.5, 13, 23, 9.5), Block.box(3, 21, 9.5, 4, 22, 10.5),
                      Block.box(-1.6, 28, 7.1, 5.2, 29.8, 8.9), Block.box(5.2, 27.9, 7, 17, 29.9, 9)));

    public CampfireMountBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any()
                                            .setValue(TIER, CauldronTier.NONE)
                                            .setValue(LEVEL, 0)
                                            .setValue(FACING, Direction.NORTH)
                                            .setValue(HALF, DoubleBlockHalf.LOWER));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(TIER, LEVEL, FACING, HALF);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player
            , InteractionHand hand, BlockHitResult hit) {
        if (state.getValue(HALF) == DoubleBlockHalf.UPPER) {
            pos = pos.below();
            state = level.getBlockState(pos);
            // debug stick can change HALF and cause a crash
            if (!state.is(this)) return InteractionResult.PASS;
        }

        if (!(level.getBlockEntity(pos) instanceof CampfireMountBlockEntity blockEntity)) {
            return InteractionResult.PASS;
        }

        // shifted right click should remove the cauldron
        if (player.isSecondaryUseActive()) {
            if (!level.isClientSide()) {
                ItemStack cauldron = blockEntity.swapCauldron(ItemStack.EMPTY);
                player.getInventory()
                      .placeItemBackInInventory(cauldron, Prediction.SERVER_ONLY);
                level.setBlockAndUpdate(pos, state.setValue(TIER, CauldronTier.NONE));
            }
            return InteractionResult.SUCCESS;
        }

        if (stack.is(ModTags.CAULDRON_ITEMS)) {
            CauldronTier tier = CauldronTier.of(stack);
            // shouldn't happen because of the tag
            if (tier == CauldronTier.NONE) {
                return InteractionResult.TRY_WITH_EMPTY_HAND;
            }

            if (level.isClientSide()) return InteractionResult.SUCCESS;

            ItemStack oldCauldron = blockEntity.swapCauldron(stack.copyWithCount(1));
            stack.consume(1, player);
            level.setBlockAndUpdate(pos, state.setValue(TIER, tier));

            player.getInventory()
                  .placeItemBackInInventory(oldCauldron, Prediction.SERVER_ONLY);

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }

    @Override
    public @Nullable BlockState getStateForPlacement(final BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos above = context.getClickedPos()
                                .above();
        if (above.getY() > level.getMaxY() || !level.getBlockState(above)
                                                    .canBeReplaced(context)) {
            return null;
        }

        return defaultBlockState().setValue(FACING, context.getHorizontalDirection()
                                                           .getOpposite());
    }

    @Override
    public void setPlacedBy(final Level level, final BlockPos pos, final BlockState state,
                            final @Nullable LivingEntity by, final ItemStack itemStack) {
        level.setBlockAndUpdate(pos.above(), state.setValue(HALF, DoubleBlockHalf.UPPER));
    }

    @Override
    @NonNull
    protected BlockState updateShape(final BlockState state, final LevelReader level, final ScheduledTickAccess ticks
            , final BlockPos pos, final Direction directionToNeighbour, final BlockPos neighbourPos,
                                     final BlockState neighbourState, final RandomSource random) {
        DoubleBlockHalf currentHalf = state.getValue(HALF);
        Direction other = currentHalf == DoubleBlockHalf.LOWER ? Direction.UP : Direction.DOWN;
        if (directionToNeighbour != other) return state;
        if (!neighbourState.is(this) || neighbourState.getValue(HALF) == currentHalf) {
            return Blocks.AIR.defaultBlockState();
        }
        // copy tier from other half
        return currentHalf == DoubleBlockHalf.UPPER ? state.setValue(TIER, neighbourState.getValue(TIER)) : state;
    }

    @Override
    @NonNull
    public BlockState playerWillDestroy(final Level level, final BlockPos pos, final BlockState state,
                                        final Player player) {
        if (!level.isClientSide() && (player.preventsBlockDrops() || !player.hasCorrectToolForDrops(state))) {
            DoublePlantBlockInvoker.hexenkessel$preventDropFromBottomPart(level, pos, state, player);
        }

        return super.playerWillDestroy(level, pos, state, player);
    }

    // unclipped shape
    public VoxelShape fullShape(BlockState state) {
        var shapes = state.getValue(TIER) == CauldronTier.NONE ? MOUNT_SHAPES : CAULDRON_SHAPES;
        VoxelShape shape = shapes.get(state.getValue(FACING));
        return state.getValue(HALF) == DoubleBlockHalf.UPPER ? shape.move(0, -1, 0) : shape;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.join(fullShape(state), Shapes.block(), BooleanOp.AND);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        // only create instance for the lower half
        return state.getValue(HALF) == DoubleBlockHalf.LOWER ? new CampfireMountBlockEntity(pos, state) : null;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!oldState.is(this)) return;
        int flags = Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE;

        DoubleBlockHalf half = oldState.getValue(HALF);
        if (state.getValue(HALF) != half) {
            state = state.setValue(HALF, half);
            level.setBlock(pos, state, flags | Block.UPDATE_SKIP_ON_PLACE);
        }

        BlockPos otherPos = half == DoubleBlockHalf.LOWER ? pos.above() : pos.below();
        BlockState other = level.getBlockState(otherPos);
        if (!other.is(this)) return;

        BlockState synced = state.setValue(HALF, other.getValue(HALF));
        if (synced != other) level.setBlock(otherPos, synced, flags);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state,
                                                                  BlockEntityType<T> type) {
        if (!level.isClientSide() || type != ModBlockEntities.CAMPFIRE_MOUNT_ENTITY) return null;
        return (lvl, pos, st, be) -> CampfireMountBlockEntity.clientTick(lvl, pos, st, (CampfireMountBlockEntity) be);
    }
}
