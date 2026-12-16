package net.mcreator.butchery.compat.neoforgeapi.neoforge.items.wrapper;

import net.minecraft.core.Direction;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.IItemHandlerModifiable;

public class SidedInvWrapper implements IItemHandlerModifiable {
	private final WorldlyContainer inventory;
	private final Direction side;

	public SidedInvWrapper(WorldlyContainer inventory, Direction side) {
		this.inventory = inventory;
		this.side = side;
	}

	private int[] slots() {
		return side == null ? allSlots() : inventory.getSlotsForFace(side);
	}

	private int[] allSlots() {
		int[] result = new int[inventory.getContainerSize()];
		for (int i = 0; i < result.length; i++) {
			result[i] = i;
		}
		return result;
	}

	@Override
	public int getSlots() {
		return slots().length;
	}

	@Override
	public ItemStack getStackInSlot(int slot) {
		return inventory.getItem(slots()[slot]);
	}

	@Override
	public void setStackInSlot(int slot, ItemStack stack) {
		inventory.setItem(slots()[slot], stack);
	}

	@Override
	public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
		int index = slots()[slot];
		if (stack.isEmpty() || !inventory.canPlaceItemThroughFace(index, stack, side)) {
			return stack;
		}
		ItemStack existing = inventory.getItem(index);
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
				inventory.setItem(index, reachedLimit ? stack.copyWithCount(limit) : stack);
			} else {
				existing.grow(reachedLimit ? limit : stack.getCount());
			}
			inventory.setChanged();
		}
		return reachedLimit ? stack.copyWithCount(stack.getCount() - limit) : ItemStack.EMPTY;
	}

	@Override
	public ItemStack extractItem(int slot, int amount, boolean simulate) {
		int index = slots()[slot];
		if (amount == 0) {
			return ItemStack.EMPTY;
		}
		ItemStack existing = inventory.getItem(index);
		if (existing.isEmpty() || !inventory.canTakeItemThroughFace(index, existing, side)) {
			return ItemStack.EMPTY;
		}
		int toExtract = Math.min(amount, existing.getMaxStackSize());
		if (existing.getCount() <= toExtract) {
			if (!simulate) {
				inventory.setItem(index, ItemStack.EMPTY);
				inventory.setChanged();
				return existing;
			}
			return existing.copy();
		}
		if (!simulate) {
			inventory.setItem(index, existing.copyWithCount(existing.getCount() - toExtract));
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
		return inventory.canPlaceItemThroughFace(slots()[slot], stack, side);
	}
}
