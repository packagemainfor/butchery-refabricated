package net.mcreator.butchery.compat.neoforgeapi.neoforge.common.extensions;

import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public interface IMenuTypeExtension {
	static <T extends AbstractContainerMenu> MenuType<T> create(IContainerFactory<T> factory) {
		return new ExtendedMenuType<>((id, inventory, pos) -> factory.create(id, inventory, new FriendlyByteBuf(Unpooled.buffer()).writeBlockPos(pos)), BlockPos.STREAM_CODEC);
	}

	interface IContainerFactory<T extends AbstractContainerMenu> {
		T create(int id, Inventory inventory, FriendlyByteBuf data);
	}
}
