/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.butchery.init;

import com.mojang.serialization.MapCodec;

import net.mcreator.butchery.compat.neoforgeapi.neoforge.registries.DeferredRegister;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.butchery.world.features.SulfuroregenerationFeature;
import net.mcreator.butchery.world.features.SaltdiscgenerationFeature;
import net.mcreator.butchery.ButcheryMod;

public class ButcheryModFeatures {
	public static final DeferredRegister<MapCodec<? extends Feature>> REGISTRY = DeferredRegister.create(BuiltInRegistries.FEATURE_TYPE, ButcheryMod.MODID);
	public static final DeferredHolder<MapCodec<? extends Feature>, MapCodec<SaltdiscgenerationFeature>> SALTDISCGENERATION = REGISTRY.register("saltdiscgeneration", () -> SaltdiscgenerationFeature.CODEC);
	public static final DeferredHolder<MapCodec<? extends Feature>, MapCodec<SulfuroregenerationFeature>> SULFUROREGENERATION = REGISTRY.register("sulfuroregeneration", () -> SulfuroregenerationFeature.CODEC);
}
