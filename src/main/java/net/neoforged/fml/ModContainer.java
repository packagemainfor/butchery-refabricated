package net.neoforged.fml;

/** Thin wrapper so NeoForge-style code keeps compiling. */
public class ModContainer {
	private final net.fabricmc.loader.api.ModContainer handle;

	public ModContainer(net.fabricmc.loader.api.ModContainer handle) {
		this.handle = handle;
	}

	public net.fabricmc.loader.api.ModContainer handle() {
		return handle;
	}

	public void registerConfig(net.neoforged.fml.config.ModConfig.Type type, Object spec, String fileName) {
		// Config handling for the port lives in net.mcreator.butchery.configuration.
	}

	public <T> void registerExtensionPoint(Class<T> point, T extension) {
	}

	public net.neoforged.bus.api.IEventBus getEventBus() {
		return new net.neoforged.bus.api.IEventBus() {
			@Override
			public void register(Object target) {
				net.mcreator.butchery.compat.EventBus.register(target);
			}
		};
	}
}
