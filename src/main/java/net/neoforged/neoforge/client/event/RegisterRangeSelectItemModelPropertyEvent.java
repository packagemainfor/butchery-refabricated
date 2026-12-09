package net.neoforged.neoforge.client.event;

import net.neoforged.bus.api.Event;

public class RegisterRangeSelectItemModelPropertyEvent extends Event {
	public RegisterRangeSelectItemModelPropertyEvent() {
	}

	public void register(net.minecraft.resources.Identifier id, com.mojang.serialization.MapCodec<? extends net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty> codec) {
		net.mcreator.butchery.compat.ClientExtensions.registerRangeProperty(id, codec);
	}
}
