package net.mcreator.butchery.compat.neoforgeapi.neoforge.capabilities;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

/** Stores capability providers registered by the mod's init code. */
public final class CapabilityRegistry {
	private static final Map<BlockEntityType<?>, Map<Capabilities.Capability<?>, RegisterCapabilitiesEvent.CapabilityProvider<?, ?, ?>>> BLOCK_ENTITIES = new HashMap<>();
	private static final Map<Item, Map<Capabilities.Capability<?>, RegisterCapabilitiesEvent.CapabilityProvider<ItemStack, ?, ?>>> ITEMS = new HashMap<>();

	private CapabilityRegistry() {
	}

	public static <T, C, E extends BlockEntity> void registerBlockEntity(Capabilities.Capability<T> capability, BlockEntityType<E> type,
			RegisterCapabilitiesEvent.CapabilityProvider<E, C, T> provider) {
		BLOCK_ENTITIES.computeIfAbsent(type, key -> new HashMap<>()).put(capability, provider);
	}

	public static <T, C> void registerItem(Capabilities.Capability<T> capability, Item item, RegisterCapabilitiesEvent.CapabilityProvider<ItemStack, C, T> provider) {
		ITEMS.computeIfAbsent(item, key -> new HashMap<>()).put(capability, provider);
	}

	@SuppressWarnings("unchecked")
	public static <T, C> T getBlockEntityCapability(Capabilities.Capability<T> capability, BlockEntity blockEntity, C context) {
		Map<Capabilities.Capability<?>, RegisterCapabilitiesEvent.CapabilityProvider<?, ?, ?>> map = BLOCK_ENTITIES.get(blockEntity.getType());
		if (map == null) {
			return null;
		}
		RegisterCapabilitiesEvent.CapabilityProvider<BlockEntity, C, T> provider =
				(RegisterCapabilitiesEvent.CapabilityProvider<BlockEntity, C, T>) map.get(capability);
		return provider == null ? null : provider.create(blockEntity, context);
	}

	@SuppressWarnings("unchecked")
	public static <T, C> T getItemCapability(Capabilities.Capability<T> capability, ItemStack stack, C context) {
		Map<Capabilities.Capability<?>, RegisterCapabilitiesEvent.CapabilityProvider<ItemStack, ?, ?>> map = ITEMS.get(stack.getItem());
		if (map == null) {
			return null;
		}
		RegisterCapabilitiesEvent.CapabilityProvider<ItemStack, C, T> provider =
				(RegisterCapabilitiesEvent.CapabilityProvider<ItemStack, C, T>) map.get(capability);
		return provider == null ? null : provider.create(stack, context);
	}
}
