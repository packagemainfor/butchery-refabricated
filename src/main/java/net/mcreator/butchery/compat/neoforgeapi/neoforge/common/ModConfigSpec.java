package net.mcreator.butchery.compat.neoforgeapi.neoforge.common;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.Map;

/** Small config-spec stand-in whose values are backed by a JSON file. */
public class ModConfigSpec {
	private final Map<String, ConfigValue<?>> values;

	private ModConfigSpec(Map<String, ConfigValue<?>> values) {
		this.values = values;
	}

	public Map<String, ConfigValue<?>> getValues() {
		return values;
	}

	public static class Builder {
		private final Deque<String> path = new ArrayDeque<>();
		private final Map<String, ConfigValue<?>> values = new LinkedHashMap<>();

		public Builder push(String section) {
			path.addLast(section);
			return this;
		}

		public Builder pop() {
			path.removeLast();
			return this;
		}

		public Builder comment(String comment) {
			return this;
		}

		public <T> ConfigValue<T> define(String key, T defaultValue) {
			String fullKey = path.isEmpty() ? key : String.join(".", path) + "." + key;
			ConfigValue<T> value = new ConfigValue<>(fullKey, defaultValue);
			values.put(fullKey, value);
			return value;
		}

		public ModConfigSpec build() {
			return new ModConfigSpec(values);
		}
	}

	public static class ConfigValue<T> {
		private final String key;
		private final T defaultValue;

		ConfigValue(String key, T defaultValue) {
			this.key = key;
			this.defaultValue = defaultValue;
		}

		public String getKey() {
			return key;
		}

		public T get() {
			return ConfigStore.get(key, defaultValue);
		}

		public void set(T value) {
			ConfigStore.set(key, value);
		}

		public T getDefault() {
			return defaultValue;
		}
	}
}
