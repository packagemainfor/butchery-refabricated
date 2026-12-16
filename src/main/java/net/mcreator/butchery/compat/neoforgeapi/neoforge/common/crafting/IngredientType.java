package net.mcreator.butchery.compat.neoforgeapi.neoforge.common.crafting;

import com.mojang.serialization.MapCodec;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

public class IngredientType<T extends ICustomIngredient> {
	private final MapCodec<T> codec;
	private final StreamCodec<RegistryFriendlyByteBuf, T> streamCodec;

	public IngredientType(MapCodec<T> codec, StreamCodec<RegistryFriendlyByteBuf, T> streamCodec) {
		this.codec = codec;
		this.streamCodec = streamCodec;
	}

	public MapCodec<T> codec() {
		return codec;
	}

	public StreamCodec<RegistryFriendlyByteBuf, T> streamCodec() {
		return streamCodec;
	}
}
