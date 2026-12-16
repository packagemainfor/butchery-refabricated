package net.mcreator.butchery.compat;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.EventPriority;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;

/**
 * Tiny event bus used by the Fabric port in place of NeoForge's bus. Handlers are
 * discovered from @SubscribeEvent methods and invoked by runtime event class.
 */
public final class EventBus {
	private static final Map<Class<?>, List<Handler>> HANDLERS = new HashMap<>();

	private EventBus() {
	}

	public record Handler(Object target, Method method, EventPriority priority) {
		void invoke(Event event) {
			try {
				method.invoke(target, event);
			} catch (InvocationTargetException e) {
				throw new RuntimeException("Event handler " + method + " failed", e.getCause());
			} catch (ReflectiveOperationException e) {
				throw new RuntimeException("Event handler " + method + " failed", e);
			}
		}
	}

	public static int register(Object target) {
		int registered = 0;
		Class<?> type = target instanceof Class<?> clazz ? clazz : target.getClass();
		for (Method method : type.getMethods()) {
			SubscribeEvent annotation = method.getAnnotation(SubscribeEvent.class);
			if (annotation == null || method.getParameterCount() != 1) {
				continue;
			}
			method.setAccessible(true);
			boolean isStatic = java.lang.reflect.Modifier.isStatic(method.getModifiers());
			HANDLERS.computeIfAbsent(method.getParameterTypes()[0], key -> new ArrayList<>())
					.add(new Handler(isStatic ? null : target, method, annotation.priority()));
			registered++;
		}
		HANDLERS.values().forEach(list -> list.sort((a, b) -> a.priority().ordinal() - b.priority().ordinal()));
		return registered;
	}

	@SuppressWarnings("unchecked")
	public static <T extends Event> T post(T event) {
		for (Class<?> type = event.getClass(); type != null && Event.class.isAssignableFrom(type); type = type.getSuperclass()) {
			List<Handler> handlers = HANDLERS.get(type);
			if (handlers != null) {
				for (Handler handler : handlers) {
					handler.invoke(event);
				}
			}
		}
		return event;
	}
}
