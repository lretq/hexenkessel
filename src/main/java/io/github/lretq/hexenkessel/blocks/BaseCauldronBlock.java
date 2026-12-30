package io.github.lretq.hexenkessel.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BaseCauldronBlock extends Block {
	private static final VoxelShape CAULDRON_SHAPE = Shapes.or(
		Block.box(12, 2, 3, 13, 11, 4),
		Block.box(11, 2, 4, 12, 11, 5),
		Block.box(4, 2, 2, 12, 11, 4),
		Block.box(5, 3, 1, 11, 10, 2),
		Block.box(5, 3, 14, 11, 10, 15),
		Block.box(2, 2, 4, 4, 11, 12),
		Block.box(4, 2, 12, 12, 11, 14),
		Block.box(12, 2, 4, 14, 11, 12),
		Block.box(14, 3, 5, 15, 10, 11),
		Block.box(1, 3, 5, 2, 10, 11),
		Block.box(4, 0, 4, 12, 2, 12),
		Block.box(12, 2, 12, 13, 11, 13),
		Block.box(11, 2, 11, 12, 11, 12),
		Block.box(3, 2, 12, 4, 11, 13),
		Block.box(4, 2, 11, 5, 11, 12),
		Block.box(3, 2, 3, 4, 11, 4),
		Block.box(4, 2, 4, 5, 11, 5),
		Block.box(3, 1, 4, 4, 2, 12),
		Block.box(12, 1, 4, 13, 2, 12),
		Block.box(4, 1, 3, 12, 2, 4),
		Block.box(4, 1, 12, 12, 2, 13)
	);

	public BaseCauldronBlock(BlockBehaviour.Properties properties) {
		super(properties);

	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return CAULDRON_SHAPE;
	}
}
