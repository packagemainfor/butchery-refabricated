package net.mcreator.butchery.compat.neoforgeapi.fml;

import net.fabricmc.loader.api.FabricLoader;

public final class ModList {
	private static final ModList INSTANCE = new ModList();

	public static ModList get() {
		return INSTANCE;
	}

	public boolean isLoaded(String modId) {
		return FabricLoader.getInstance().isModLoaded(modId);
	}

	public java.util.Optional<ModContainer> getModContainerById(String modId) {
		return FabricLoader.getInstance().getModContainer(modId).map(ModContainer::new);
	}
}
