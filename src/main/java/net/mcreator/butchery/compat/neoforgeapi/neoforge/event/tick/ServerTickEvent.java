package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.tick;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public abstract class ServerTickEvent extends Event {
	protected ServerTickEvent() {
	}

	public static class Pre extends ServerTickEvent {
	}

	public static class Post extends ServerTickEvent {
	}
}
