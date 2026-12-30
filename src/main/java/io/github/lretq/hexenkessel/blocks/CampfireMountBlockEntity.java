package io.github.lretq.hexenkessel.blocks;

import io.github.lretq.hexenkessel.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class CampfireMountBlockEntity extends BlockEntity {
	private ItemStack cauldron = ItemStack.EMPTY;

	public CampfireMountBlockEntity(BlockPos worldPosition, BlockState blockState) {
		super(ModBlockEntities.CAMPFIRE_MOUNT_ENTITY, worldPosition, blockState);
	}

	public static void clientTick(Level level, BlockPos pos, BlockState state, CampfireMountBlockEntity be) {
		if (level.getGameTime() % 4 == 0) {
			level.sendBlockUpdated(pos, state, state, Block.UPDATE_IMMEDIATE);
		}
	}

	public ItemStack swapCauldron(ItemStack newCauldron) {
		var old = cauldron;
		cauldron = newCauldron.isEmpty() ? ItemStack.EMPTY : newCauldron;
        setChanged();
		return old.isEmpty() ? ItemStack.EMPTY : old;
	}

	@Override
	public void preRemoveSideEffects(BlockPos pos, BlockState state) {
		if (this.level != null && !cauldron.isEmpty()) {
			Containers.dropItemStack(this.level,
				pos.getX(), pos.getY(), pos.getZ(), cauldron);
		}
	}

    @Override
    public void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        if (!cauldron.isEmpty()) {
            output.store("cauldron", ItemStack.CODEC, cauldron);
        }
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        cauldron = input.read("cauldron", ItemStack.CODEC).orElse(ItemStack.EMPTY);
    }
}
