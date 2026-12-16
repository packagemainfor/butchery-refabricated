package net.mcreator.butchery.compat.neoforgeapi.neoforge.registries;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

public final class NeoForgeRegistries {
	public static final Object FLUID_TYPES = new Object();

	private NeoForgeRegistries() {
	}

	public static final class Keys {
		public static final ResourceKey<Registry<Object>> INGREDIENT_TYPES = ResourceKey.create(ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath("neoforge", "ingredient_type")), Identifier.fromNamespaceAndPath("neoforge", "ingredient_type"));
		public static final ResourceKey<Registry<Object>> ATTACHMENT_TYPES = ResourceKey.create(ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath("neoforge", "attachment_type")), Identifier.fromNamespaceAndPath("neoforge", "attachment_type"));

		private Keys() {
		}
	}
}
