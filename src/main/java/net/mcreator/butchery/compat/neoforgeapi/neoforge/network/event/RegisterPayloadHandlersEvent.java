package net.mcreator.butchery.compat.neoforgeapi.neoforge.network.event;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class RegisterPayloadHandlersEvent extends Event {
	private final String modId;

	public RegisterPayloadHandlersEvent(String modId) {
		this.modId = modId;
	}

	public net.mcreator.butchery.compat.neoforgeapi.neoforge.network.registration.PayloadRegistrar registrar(String namespace) {
		return new net.mcreator.butchery.compat.neoforgeapi.neoforge.network.registration.PayloadRegistrar(namespace);
	}
}
