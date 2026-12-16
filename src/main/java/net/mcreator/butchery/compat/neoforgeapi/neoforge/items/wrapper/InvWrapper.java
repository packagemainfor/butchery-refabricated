package net.mcreator.butchery.compat.neoforgeapi.neoforge.items.wrapper;

import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.IItemHandlerModifiable;

public class InvWrapper implements IItemHandlerModifiable {
	private final Container inventory;

	public InvWrapper(Container inventory) {
		this.inventory = inventory;
	}

	@Override
	public int getSlots() {
		return inventory.getContainerSize();
	}

	@Override
	public ItemStack getStackInSlot(int slot) {
		return inventory.getItem(slot);
	}

	@Override
	public void setStackInSlot(int slot, ItemStack stack) {
		inventory.setItem(slot, stack);
	}

	@Override
	public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
		if (stack.isEmpty()) {
			return ItemStack.EMPTY;
		}
		if (!inventory.canPlaceItem(slot, stack)) {
			return stack;
		}
		ItemStack existing = inventory.getItem(slot);
		int limit = Math.min(inventory.getMaxStackSize(), stack.getMaxStackSize());
		if (!existing.isEmpty()) {
			if (!ItemStack.isSameItemSameComponents(stack, existing)) {
				return stack;
			}
			limit -= existing.getCount();
		}
		if (limit <= 0) {
			return stack;
		}
		boolean reachedLimit = stack.getCount() > limit;
		if (!simulate) {
			if (existing.isEmpty()) {
				inventory.setItem(slot, reachedLimit ? stack.copyWithCount(limit) : stack);
			} else {
				existing.grow(reachedLimit ? limit : stack.getCount());
			}
			inventory.setChanged();
		}
		return reachedLimit ? stack.copyWithCount(stack.getCount() - limit) : ItemStack.EMPTY;
	}

	@Override
	public ItemStack extractItem(int slot, int amount, boolean simulate) {
		if (amount == 0) {
			return ItemStack.EMPTY;
		}
		ItemStack existing = inventory.getItem(slot);
		if (existing.isEmpty()) {
			return ItemStack.EMPTY;
		}
		int toExtract = Math.min(amount, existing.getMaxStackSize());
		if (existing.getCount() <= toExtract) {
			if (!simulate) {
				inventory.setItem(slot, ItemStack.EMPTY);
				inventory.setChanged();
				return existing;
			}
			return existing.copy();
		}
		if (!simulate) {
			inventory.setItem(slot, existing.copyWithCount(existing.getCount() - toExtract));
			inventory.setChanged();
		}
		return existing.copyWithCount(toExtract);
	}

	@Override
	public int getSlotLimit(int slot) {
		return inventory.getMaxStackSize();
	}

	@Override
	public boolean isItemValid(int slot, ItemStack stack) {
		return inventory.canPlaceItem(slot, stack);
	}
}
