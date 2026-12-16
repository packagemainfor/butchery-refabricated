package net.mcreator.butchery.compat.neoforgeapi.neoforge.registries;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public class DeferredItem<T extends net.minecraft.world.item.Item> extends DeferredHolder<net.minecraft.world.item.Item, T> {
	public DeferredItem(Identifier id, Registry<net.minecraft.world.item.Item> registry, java.util.function.Supplier<T> factory) {
		super(id, registry, factory);
	}
}
