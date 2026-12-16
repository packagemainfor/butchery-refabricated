package net.mcreator.butchery.init;

import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.gui.IConfigScreenFactory;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.gui.ConfigurationScreen;
import net.mcreator.butchery.compat.neoforgeapi.fml.event.lifecycle.FMLConstructModEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.config.ModConfig;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.fml.ModList;
import net.mcreator.butchery.compat.neoforgeapi.fml.ModContainer;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;
import net.mcreator.butchery.compat.neoforgeapi.api.distmarker.Dist;

import net.mcreator.butchery.configuration.ButcheryconfigConfiguration;

public class ButcheryModConfigs {
	@EventBusSubscriber
	public static class CommonRegistry {
		@SubscribeEvent
		public static void register(FMLConstructModEvent event) {
			event.enqueueWork(() -> {
				ModContainer container = ModList.get().getModContainerById("butchery").get();
				container.registerConfig(ModConfig.Type.COMMON, ButcheryconfigConfiguration.SPEC, "Butchery.toml");
			});
		}
	}

	@EventBusSubscriber(value = Dist.CLIENT)
	public static class ClientRegistry {
		@SubscribeEvent
		public static void register(FMLConstructModEvent event) {
			event.enqueueWork(() -> {
				ModContainer container = ModList.get().getModContainerById("butchery").get();
				container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
			});
		}
	}
}