package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class RegisterItemModelsEvent extends Event {
	public RegisterItemModelsEvent() {
	}

	public void register(net.minecraft.resources.Identifier id, com.mojang.serialization.MapCodec<? extends net.minecraft.client.renderer.item.ItemModel.Unbaked> codec) {
		// Custom item model types are registered by vanilla's ItemModels bootstrap; the port keeps the codec for later wiring.
		net.mcreator.butchery.compat.ClientExtensions.registerItemModel(id, codec);
	}
}
