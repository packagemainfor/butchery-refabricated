package net.mcreator.butchery.compat.neoforgeapi.neoforge.common;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.IEventBus;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;
import net.mcreator.butchery.compat.EventBus;

public final class NeoForge {
	public static final IEventBus EVENT_BUS = new IEventBus() {
		@Override
		public void register(Object target) {
			EventBus.register(target);
		}
	};

	private NeoForge() {
	}

	public static <T extends Event> T post(T event) {
		return EventBus.post(event);
	}
}
