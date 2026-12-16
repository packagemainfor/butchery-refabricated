package net.mcreator.butchery.compat.neoforgeapi.neoforge.registries;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public class DeferredBlock<T extends net.minecraft.world.level.block.Block> extends DeferredHolder<net.minecraft.world.level.block.Block, T> {
	public DeferredBlock(Identifier id, Registry<net.minecraft.world.level.block.Block> registry, java.util.function.Supplier<T> factory) {
		super(id, registry, factory);
	}
}
