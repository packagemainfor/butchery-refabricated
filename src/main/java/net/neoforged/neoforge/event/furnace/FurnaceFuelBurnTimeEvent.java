package net.neoforged.neoforge.event.furnace;

import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;

public class FurnaceFuelBurnTimeEvent extends Event {
	private final ItemStack itemStack;
	private int burnTime = -1;

	public FurnaceFuelBurnTimeEvent(ItemStack itemStack) {
		this.itemStack = itemStack;
	}

	public ItemStack getItemStack() {
		return itemStack;
	}

	public int getBurnTime() {
		return burnTime;
	}

	public void setBurnTime(int burnTime) {
		this.burnTime = burnTime;
	}
}
