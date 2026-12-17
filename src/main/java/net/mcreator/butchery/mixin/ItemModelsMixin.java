package net.mcreator.butchery.mixin;

import com.mojang.serialization.MapCodec;

import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModels;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.mcreator.butchery.client.renderer.item.LegacyOverrideSelectItemModel;

@Mixin(ItemModels.class)
public class ItemModelsMixin {
	@Inject(method = "bootstrap", at = @At("RETURN"))
	private static void butchery$registerItemModels(WritableRegistry<MapCodec<? extends ItemModel.Unbaked>> registry, CallbackInfo info) {
		Registry.register(registry, Identifier.fromNamespaceAndPath("butchery", "legacy_overrides"), LegacyOverrideSelectItemModel.Unbaked.MAP_CODEC);
	}
}
