package net.mcreator.butchery.compat.neoforgeapi.neoforge.registries;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

/** Maps registry keys to the built-in registries without depending on vanilla field names. */
final class BuiltInRegistryAccess {
	private static final Map<ResourceKey<? extends Registry<?>>, Registry<?>> REGISTRIES = new HashMap<>();

	private BuiltInRegistryAccess() {
	}

	static void put(ResourceKey<? extends Registry<?>> key, Registry<?> registry) {
		REGISTRIES.put(key, registry);
	}

	static Registry<?> registry(ResourceKey<? extends Registry<?>> key) {
		Registry<?> registry = REGISTRIES.get(key);
		if (registry == null) {
			throw new IllegalStateException("Unknown registry " + key);
		}
		return registry;
	}
}
