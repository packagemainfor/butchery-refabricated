package net.neoforged.neoforge.client.event;

import net.minecraft.client.KeyMapping;
import net.neoforged.bus.api.Event;

public class RegisterKeyMappingsEvent extends Event {
	public RegisterKeyMappingsEvent() {
	}

	public void register(KeyMapping mapping) {
		net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper.registerKeyMapping(mapping);
	}
}
