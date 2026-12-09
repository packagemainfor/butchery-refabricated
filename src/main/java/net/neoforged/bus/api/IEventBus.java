package net.neoforged.bus.api;

/** Only the registration methods MCreator code calls. */
public interface IEventBus {
	void register(Object target);

	default void addListener(EventPriority priority, Object listener) {
		register(listener);
	}
}
