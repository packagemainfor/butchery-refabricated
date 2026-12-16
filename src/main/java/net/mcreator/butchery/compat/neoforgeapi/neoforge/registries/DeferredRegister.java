package net.mcreator.butchery.compat.neoforgeapi.neoforge.registries;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.IEventBus;

/**
 * Fabric-side stand-in for NeoForge's DeferredRegister. Entries are registered
 * lazily on first {@link DeferredHolder#get()} and eagerly by {@link #register()}.
 */
public class DeferredRegister<T> {
	protected final Registry<T> registry;
	protected final String modid;
	protected final List<DeferredHolder<T, ?>> entries = new ArrayList<>();

	protected DeferredRegister(Registry<T> registry, String modid) {
		this.registry = registry;
		this.modid = modid;
	}

	public static <T> DeferredRegister<T> create(Registry<T> registry, String modid) {
		return new DeferredRegister<>(registry, modid);
	}

	/** Accepts either a Registry, a ResourceKey for a built-in registry, or a NeoForge-only registry marker. */
	@SuppressWarnings("unchecked")
	public static <T> DeferredRegister<T> create(Object registry, String modid) {
		return new DeferredRegister<>((Registry<T>) resolve(registry), modid);
	}

	private static Registry<?> resolve(Object registry) {
		if (registry instanceof Registry<?> realRegistry) {
			return realRegistry;
		}
		if (registry instanceof ResourceKey<?> key) {
			if (key.equals(Registries.ENTITY_TYPE)) return BuiltInRegistries.ENTITY_TYPE;
			if (key.equals(Registries.SOUND_EVENT)) return BuiltInRegistries.SOUND_EVENT;
			if (key.equals(Registries.CREATIVE_MODE_TAB)) return BuiltInRegistries.CREATIVE_MODE_TAB;
			if (key.equals(Registries.FEATURE)) return BuiltInRegistries.FEATURE;
			if (key.equals(Registries.MOB_EFFECT)) return BuiltInRegistries.MOB_EFFECT;
			if (key.equals(Registries.MENU)) return BuiltInRegistries.MENU;
			if (key.equals(Registries.PARTICLE_TYPE)) return BuiltInRegistries.PARTICLE_TYPE;
			if (key.equals(Registries.RECIPE_TYPE)) return BuiltInRegistries.RECIPE_TYPE;
			if (key.equals(Registries.RECIPE_SERIALIZER)) return BuiltInRegistries.RECIPE_SERIALIZER;
			if (key.equals(Registries.FLUID)) return BuiltInRegistries.FLUID;
			if (key.equals(Registries.BLOCK)) return BuiltInRegistries.BLOCK;
			if (key.equals(Registries.ITEM)) return BuiltInRegistries.ITEM;
			if (key.equals(Registries.BLOCK_ENTITY_TYPE)) return BuiltInRegistries.BLOCK_ENTITY_TYPE;
		}
		return null;
	}

	public static Blocks createBlocks(String modid) {
		return new Blocks(BuiltInRegistries.BLOCK, modid);
	}

	public static Items createItems(String modid) {
		return new Items(BuiltInRegistries.ITEM, modid);
	}

	public Identifier id(String name) {
		return Identifier.fromNamespaceAndPath(modid, name);
	}

	public <V extends T> DeferredHolder<T, V> register(String name, Supplier<V> supplier) {
		DeferredHolder<T, V> holder = new DeferredHolder<>(id(name), registry, supplier);
		entries.add(holder);
		return holder;
	}

	public void register() {
		entries.forEach(DeferredHolder::get);
	}

	public void register(IEventBus bus) {
		register();
	}

	public Collection<DeferredHolder<T, ?>> getEntries() {
		return entries;
	}

	public static class Blocks extends DeferredRegister<Block> {
		protected Blocks(Registry<Block> registry, String modid) {
			super(registry, modid);
		}

		public <B extends Block> DeferredBlock<B> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends B> factory) {
			Identifier id = id(name);
			DeferredBlock<B> holder = new DeferredBlock<>(id, registry, () -> {
				BlockBehaviour.Properties properties = BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, id));
				return factory.apply(properties);
			});
			entries.add(holder);
			return holder;
		}
	}

	public static class Items extends DeferredRegister<Item> {
		protected Items(Registry<Item> registry, String modid) {
			super(registry, modid);
		}

		public <I extends Item> DeferredItem<I> registerItem(String name, Function<Item.Properties, ? extends I> factory, Item.Properties properties) {
			Identifier id = id(name);
			properties.setId(ResourceKey.create(Registries.ITEM, id));
			DeferredItem<I> holder = new DeferredItem<>(id, registry, () -> factory.apply(properties));
			entries.add(holder);
			return holder;
		}
	}
}
