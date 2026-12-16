package net.mcreator.butchery.compat.neoforgeapi.neoforge.common;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import net.fabricmc.loader.api.FabricLoader;

/** Persists config values to config/butchery.json. */
final class ConfigStore {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static Map<String, JsonElement> values;
	private static Path path;

	private ConfigStore() {
	}

	private static void load() {
		if (values != null) {
			return;
		}
		values = new HashMap<>();
		path = FabricLoader.getInstance().getConfigDir().resolve("butchery.json");
		if (Files.isRegularFile(path)) {
			try (Reader reader = Files.newBufferedReader(path)) {
				JsonElement root = GSON.fromJson(reader, JsonElement.class);
				if (root != null && root.isJsonObject()) {
					for (Map.Entry<String, JsonElement> entry : root.getAsJsonObject().entrySet()) {
						values.put(entry.getKey(), entry.getValue());
					}
				}
			} catch (IOException ignored) {
			}
		}
	}

	@SuppressWarnings("unchecked")
	static <T> T get(String key, T defaultValue) {
		load();
		JsonElement element = values.get(key);
		if (element == null || !element.isJsonPrimitive()) {
			return defaultValue;
		}
		JsonPrimitive primitive = element.getAsJsonPrimitive();
		Object result;
		if (defaultValue instanceof Boolean) {
			result = primitive.getAsBoolean();
		} else if (defaultValue instanceof Integer) {
			result = primitive.getAsInt();
		} else if (defaultValue instanceof Double) {
			result = primitive.getAsDouble();
		} else if (defaultValue instanceof Float) {
			result = primitive.getAsFloat();
		} else if (defaultValue instanceof Long) {
			result = primitive.getAsLong();
		} else {
			result = primitive.getAsString();
		}
		return (T) result;
	}

	static <T> void set(String key, T value) {
		load();
		values.put(key, GSON.toJsonTree(value));
		try (Writer writer = Files.newBufferedWriter(path)) {
			GSON.toJson(GSON.toJsonTree(values), writer);
		} catch (IOException ignored) {
		}
	}
}
