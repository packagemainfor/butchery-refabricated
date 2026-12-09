package net.neoforged.neoforge.network.event;

import net.neoforged.bus.api.Event;

public class RegisterPayloadHandlersEvent extends Event {
	private final String modId;

	public RegisterPayloadHandlersEvent(String modId) {
		this.modId = modId;
	}

	public net.neoforged.neoforge.network.registration.PayloadRegistrar registrar(String namespace) {
		return new net.neoforged.neoforge.network.registration.PayloadRegistrar(namespace);
	}
}
