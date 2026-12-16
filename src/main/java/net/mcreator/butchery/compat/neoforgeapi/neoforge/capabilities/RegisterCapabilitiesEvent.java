package net.mcreator.butchery.compat.neoforgeapi.neoforge.capabilities;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class RegisterCapabilitiesEvent extends Event {
	public RegisterCapabilitiesEvent() {
	}

	public <T, C, E extends BlockEntity> void registerBlockEntity(Capabilities.Capability<T> capability, BlockEntityType<E> type, CapabilityProvider<E, C, T> provider) {
		CapabilityRegistry.registerBlockEntity(capability, type, provider);
	}

	public <T, C> void registerItem(Capabilities.Capability<T> capability, CapabilityProvider<ItemStack, C, T> provider, Item... items) {
		for (Item item : items) {
			CapabilityRegistry.registerItem(capability, item, provider);
		}
	}

	@FunctionalInterface
	public interface CapabilityProvider<E, C, T> {
		T create(E target, C context);
	}
}
