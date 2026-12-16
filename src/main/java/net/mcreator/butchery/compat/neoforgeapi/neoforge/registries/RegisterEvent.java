package net.mcreator.butchery.compat.neoforgeapi.neoforge.registries;

import net.minecraft.resources.ResourceKey;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class RegisterEvent extends Event {
	private final ResourceKey<?> registryKey;

	public RegisterEvent(ResourceKey<?> registryKey) {
		this.registryKey = registryKey;
	}

	public ResourceKey<?> getRegistryKey() {
		return registryKey;
	}

	public <T> void register(ResourceKey<?> registryKey, Object id, java.util.function.Supplier<T> supplier) {
	}
}
