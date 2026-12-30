package io.github.lretq.hexenkessel.blocks;

import io.github.lretq.hexenkessel.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class CampfireMountBlockEntity extends BlockEntity {
	public CampfireMountBlockEntity(BlockPos worldPosition, BlockState blockState) {
		super(ModBlockEntities.CAMPFIRE_MOUNT_ENTITY, worldPosition, blockState);
	}

	public static void clientTick(Level level, BlockPos pos, BlockState state, CampfireMountBlockEntity be) {
		if (level.getGameTime() % 4 == 0) {
			level.sendBlockUpdated(pos, state, state, Block.UPDATE_IMMEDIATE);
		}
	}
}
