package net.mcreator.butchery.mixin;

import com.mojang.serialization.MapCodec;

import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ExtraCodecs;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.mcreator.butchery.item.*;

@Mixin(RangeSelectItemModelProperties.class)
public class RangeSelectItemModelPropertiesMixin {
	@Shadow
	private static ExtraCodecs.LateBoundIdMapper<Identifier, MapCodec<? extends RangeSelectItemModelProperty>> ID_MAPPER;

	@Inject(method = "bootstrap", at = @At("RETURN"))
	private static void butchery$registerProperties(CallbackInfo info) {
		ID_MAPPER.put(Identifier.fromNamespaceAndPath("butchery", "sponge/wetness"), SpongeItem.WetnessProperty.MAP_CODEC);
		ID_MAPPER.put(Identifier.fromNamespaceAndPath("butchery", "rag/wetness"), RagItem.WetnessProperty.MAP_CODEC);
		ID_MAPPER.put(Identifier.fromNamespaceAndPath("butchery", "raw_silverfish_chunks/multiple"), RawsilverfishchunksItem.MultipleProperty.MAP_CODEC);
		ID_MAPPER.put(Identifier.fromNamespaceAndPath("butchery", "cooked_silverfish_chunks/multiple"), CookedSilverfishchunksItem.MultipleProperty.MAP_CODEC);
		ID_MAPPER.put(Identifier.fromNamespaceAndPath("butchery", "slime_chunks/multiple"), SlimechunksItem.MultipleProperty.MAP_CODEC);
		ID_MAPPER.put(Identifier.fromNamespaceAndPath("butchery", "magma_chunks/multiple"), MagmachunksItem.MultipleProperty.MAP_CODEC);
		ID_MAPPER.put(Identifier.fromNamespaceAndPath("butchery", "coin/amount"), CoinItem.AmountProperty.MAP_CODEC);
		ID_MAPPER.put(Identifier.fromNamespaceAndPath("butchery", "raw_endermite_chunks/multiple"), RawendermitechunksItem.MultipleProperty.MAP_CODEC);
		ID_MAPPER.put(Identifier.fromNamespaceAndPath("butchery", "cooked_endermite_chunks/multiple"), CookedendermitechunksItem.MultipleProperty.MAP_CODEC);
	}
}
