package net.mcreator.butchery.compat;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

/** Fabric replacement for the neoforge:add_features biome modifiers. */
public final class ButcheryWorldgen {
	private ButcheryWorldgen() {
	}

	public static void register() {
		add("deepslate_sulfur_ore", GenerationStep.Decoration.UNDERGROUND_ORES);
		add("sulfuroregeneration", GenerationStep.Decoration.UNDERGROUND_ORES);
		add("saltdiscgeneration", GenerationStep.Decoration.SURFACE_STRUCTURES);
	}

	private static void add(String name, GenerationStep.Decoration step) {
		BiomeModifications.addFeature(BiomeSelectors.all(), step,
				ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath("butchery", name)));
	}
}
