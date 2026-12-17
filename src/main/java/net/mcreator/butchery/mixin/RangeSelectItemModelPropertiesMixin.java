package net.mcreator.butchery.mixin;

import com.mojang.serialization.MapCodec;

import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.mcreator.butchery.item.*;

@Mixin(RangeSelectItemModelProperties.class)
public class RangeSelectItemModelPropertiesMixin {
	@Inject(method = "bootstrap", at = @At("RETURN"))
	private static void butchery$registerProperties(WritableRegistry<MapCodec<? extends RangeSelectItemModelProperty>> registry, CallbackInfo info) {
		Registry.register(registry, Identifier.fromNamespaceAndPath("butchery", "sponge/wetness"), SpongeItem.WetnessProperty.MAP_CODEC);
		Registry.register(registry, Identifier.fromNamespaceAndPath("butchery", "rag/wetness"), RagItem.WetnessProperty.MAP_CODEC);
		Registry.register(registry, Identifier.fromNamespaceAndPath("butchery", "raw_silverfish_chunks/multiple"), RawsilverfishchunksItem.MultipleProperty.MAP_CODEC);
		Registry.register(registry, Identifier.fromNamespaceAndPath("butchery", "cooked_silverfish_chunks/multiple"), CookedSilverfishchunksItem.MultipleProperty.MAP_CODEC);
		Registry.register(registry, Identifier.fromNamespaceAndPath("butchery", "slime_chunks/multiple"), SlimechunksItem.MultipleProperty.MAP_CODEC);
		Registry.register(registry, Identifier.fromNamespaceAndPath("butchery", "magma_chunks/multiple"), MagmachunksItem.MultipleProperty.MAP_CODEC);
		Registry.register(registry, Identifier.fromNamespaceAndPath("butchery", "coin/amount"), CoinItem.AmountProperty.MAP_CODEC);
		Registry.register(registry, Identifier.fromNamespaceAndPath("butchery", "raw_endermite_chunks/multiple"), RawendermitechunksItem.MultipleProperty.MAP_CODEC);
		Registry.register(registry, Identifier.fromNamespaceAndPath("butchery", "cooked_endermite_chunks/multiple"), CookedendermitechunksItem.MultipleProperty.MAP_CODEC);
	}
}
