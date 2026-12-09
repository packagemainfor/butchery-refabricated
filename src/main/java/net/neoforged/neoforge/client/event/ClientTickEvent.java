package net.neoforged.neoforge.client.event;

import net.neoforged.bus.api.Event;

public class ClientTickEvent extends Event {
	public ClientTickEvent() {
	}

	public static class Pre extends ClientTickEvent {
	}

	public static class Post extends ClientTickEvent {
	}
}
