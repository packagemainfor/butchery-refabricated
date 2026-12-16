/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.butchery.init;

import net.mcreator.butchery.compat.neoforgeapi.neoforge.registries.DeferredRegister;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.registries.DeferredHolder;
import net.mcreator.butchery.compat.neoforgeapi.fml.event.lifecycle.FMLClientSetupEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;
import net.mcreator.butchery.compat.neoforgeapi.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.resources.Identifier;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;

import net.mcreator.butchery.fluid.InfectedBloodFluid;
import net.mcreator.butchery.fluid.BloodFluid;
import net.mcreator.butchery.ButcheryMod;

public class ButcheryModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(BuiltInRegistries.FLUID, ButcheryMod.MODID);
	public static final DeferredHolder<Fluid, FlowingFluid> BLOOD = REGISTRY.register("blood", () -> new BloodFluid.Source());
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_BLOOD = REGISTRY.register("flowing_blood", () -> new BloodFluid.Flowing());
	public static final DeferredHolder<Fluid, FlowingFluid> INFECTED_BLOOD = REGISTRY.register("infected_blood", () -> new InfectedBloodFluid.Source());
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_INFECTED_BLOOD = REGISTRY.register("flowing_infected_blood", () -> new InfectedBloodFluid.Flowing());

	@EventBusSubscriber(Dist.CLIENT)
	public static class FluidsClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			FluidRenderingRegistry.register(BLOOD.get(), FLOWING_BLOOD.get(), bloodModel("blood"));
			FluidRenderingRegistry.register(INFECTED_BLOOD.get(), FLOWING_INFECTED_BLOOD.get(), bloodModel("infected_blood"));
			FluidRenderingRegistry.setBlockTransparency(ButcheryModBlocks.BLOOD.get(), true);
			FluidRenderingRegistry.setBlockTransparency(ButcheryModBlocks.INFECTED_BLOOD.get(), true);
		}

		private static FluidModel.Unbaked bloodModel(String name) {
			return new FluidModel.Unbaked(
					new Material(Identifier.fromNamespaceAndPath("butchery", "block/" + name + "_still")),
					new Material(Identifier.fromNamespaceAndPath("butchery", "block/" + name + "_flow")),
					null,
					BlockTintSources.constant(-1));
		}
	}
}
