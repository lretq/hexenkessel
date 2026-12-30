package io.github.lretq.hexenkessel.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(DoublePlantBlock.class)
public interface DoublePlantBlockInvoker {
	@Invoker("preventDropFromBottomPart")
	static void hexenkessel$preventDropFromBottomPart(final Level level, final BlockPos pos, final BlockState state, final Player player) {
		throw new AssertionError();
	}
}
