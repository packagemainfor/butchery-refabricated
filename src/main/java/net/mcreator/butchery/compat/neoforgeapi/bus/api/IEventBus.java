package net.mcreator.butchery.compat.neoforgeapi.bus.api;

/** Only the registration methods MCreator code calls. */
public interface IEventBus {
	void register(Object target);

	default void addListener(EventPriority priority, Object listener) {
		register(listener);
	}
}
