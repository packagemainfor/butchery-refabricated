package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event;

import net.minecraft.client.KeyMapping;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class RegisterKeyMappingsEvent extends Event {
	public RegisterKeyMappingsEvent() {
	}

	public void register(KeyMapping mapping) {
		net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper.registerKeyMapping(mapping);
	}
}
