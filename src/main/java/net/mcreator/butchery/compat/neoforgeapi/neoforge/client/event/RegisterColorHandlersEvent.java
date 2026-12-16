package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event;

import net.minecraft.core.BlockPos;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class RegisterColorHandlersEvent extends Event {
	public RegisterColorHandlersEvent() {
	}

	public static class Block extends RegisterColorHandlersEvent {
		public void register(BlockColor color, net.minecraft.world.level.block.Block... blocks) {
			net.mcreator.butchery.compat.ClientExtensions.registerBlockColor(color, blocks);
		}
	}

	@FunctionalInterface
	public interface BlockColor {
		int getColor(BlockState state, BlockAndTintGetter world, BlockPos pos, int tintIndex);
	}
}
