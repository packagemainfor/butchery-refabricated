package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class ClientTickEvent extends Event {
	public ClientTickEvent() {
	}

	public static class Pre extends ClientTickEvent {
	}

	public static class Post extends ClientTickEvent {
	}
}
