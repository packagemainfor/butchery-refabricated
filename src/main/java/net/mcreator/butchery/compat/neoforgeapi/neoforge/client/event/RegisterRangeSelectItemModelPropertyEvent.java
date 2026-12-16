package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class RegisterRangeSelectItemModelPropertyEvent extends Event {
	public RegisterRangeSelectItemModelPropertyEvent() {
	}

	public void register(net.minecraft.resources.Identifier id, com.mojang.serialization.MapCodec<? extends net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty> codec) {
		net.mcreator.butchery.compat.ClientExtensions.registerRangeProperty(id, codec);
	}
}
