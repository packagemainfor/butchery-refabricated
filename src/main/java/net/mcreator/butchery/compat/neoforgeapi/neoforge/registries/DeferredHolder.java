package net.mcreator.butchery.compat.neoforgeapi.neoforge.registries;

import java.util.function.Supplier;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

public class DeferredHolder<T, V extends T> implements Supplier<V> {
	protected final Identifier id;
	protected final Registry<T> registry;
	private final Supplier<V> factory;
	private V value;

	public DeferredHolder(Identifier id, Registry<T> registry, Supplier<V> factory) {
		this.id = id;
		this.registry = registry;
		this.factory = factory;
	}

	@Override
	public V get() {
		if (value == null) {
			value = factory.get();
			if (registry != null && !registry.containsKey(id)) {
				Registry.register(registry, id, value);
			}
		}
		return value;
	}

	public Identifier getId() {
		return id;
	}

	public ResourceKey<T> getKey() {
		return ResourceKey.create(registry.key(), id);
	}

	@SuppressWarnings("unchecked")
	public static <T, V extends T> DeferredHolder<T, V> create(ResourceKey<? extends Registry<T>> registryKey, Identifier id) {
		Registry<T> registry = (Registry<T>) BuiltInRegistryAccess.registry(registryKey);
		return new DeferredHolder<>(id, registry, () -> {
			throw new IllegalStateException("Registry entry " + id + " was requested before it existed");
		}) {
			@Override
			public V get() {
				return (V) registry.getValue(id);
			}
		};
	}
}
