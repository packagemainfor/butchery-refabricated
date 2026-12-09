package net.neoforged.neoforge.event.tick;

import net.neoforged.bus.api.Event;

public abstract class ServerTickEvent extends Event {
	protected ServerTickEvent() {
	}

	public static class Pre extends ServerTickEvent {
	}

	public static class Post extends ServerTickEvent {
	}
}
