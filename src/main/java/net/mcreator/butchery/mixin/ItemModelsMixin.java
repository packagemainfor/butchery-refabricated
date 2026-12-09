package net.mcreator.butchery.mixin;

import com.mojang.serialization.MapCodec;

import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModels;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ExtraCodecs;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.mcreator.butchery.client.renderer.item.LegacyOverrideSelectItemModel;

@Mixin(ItemModels.class)
public class ItemModelsMixin {
	@Shadow
	private static ExtraCodecs.LateBoundIdMapper<Identifier, MapCodec<? extends ItemModel.Unbaked>> ID_MAPPER;

	@Inject(method = "bootstrap", at = @At("RETURN"))
	private static void butchery$registerItemModels(CallbackInfo info) {
		ID_MAPPER.put(Identifier.fromNamespaceAndPath("butchery", "legacy_overrides"), LegacyOverrideSelectItemModel.Unbaked.MAP_CODEC);
	}
}
