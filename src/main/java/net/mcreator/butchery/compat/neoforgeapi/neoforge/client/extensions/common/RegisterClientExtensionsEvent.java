package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.extensions.common;

import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.FluidType;

public class RegisterClientExtensionsEvent extends Event {
	public RegisterClientExtensionsEvent() {
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void registerItem(IClientItemExtensions extensions, Item... items) {
		for (Item item : items) {
			ArmorRenderer.register((poseStack, collector, stack, renderState, slot, light, original) -> {
				net.minecraft.client.model.HumanoidModel armorModel = extensions.getHumanoidArmorModel(stack, null, original);
				if (armorModel == null) {
					return;
				}
				Identifier texture = extensions.getArmorTexture(stack, null, null, null);
				armorModel.setupAnim(renderState);
				collector.submitModel(armorModel, renderState, poseStack, RenderTypes.armorCutoutNoCull(texture), light, OverlayTexture.NO_OVERLAY, -1, null);
			}, item);
		}
	}

	public void registerFluidType(IClientFluidTypeExtensions extensions, FluidType... fluidTypes) {
		net.mcreator.butchery.compat.ClientExtensions.registerFluidType(extensions, fluidTypes);
	}
}
