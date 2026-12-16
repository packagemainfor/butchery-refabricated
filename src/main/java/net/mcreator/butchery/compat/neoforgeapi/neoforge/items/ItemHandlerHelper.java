package net.mcreator.butchery.compat.neoforgeapi.neoforge.items;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class ItemHandlerHelper {
	private ItemHandlerHelper() {
	}

	public static void giveItemToPlayer(Player player, ItemStack stack) {
		if (!stack.isEmpty()) {
			player.getInventory().placeItemBackInInventory(stack, net.minecraft.util.Prediction.SERVER_ONLY);
		}
	}

	public static ItemStack insertItemStacked(IItemHandler inventory, ItemStack stack, boolean simulate) {
		if (stack.isEmpty()) {
			return ItemStack.EMPTY;
		}
		ItemStack remainder = stack;
		for (int i = 0; i < inventory.getSlots() && !remainder.isEmpty(); i++) {
			remainder = inventory.insertItem(i, remainder, simulate);
		}
		return remainder;
	}
}
