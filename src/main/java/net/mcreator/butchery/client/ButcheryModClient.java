package net.mcreator.butchery.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.mcreator.butchery.compat.neoforgeapi.fml.event.lifecycle.FMLClientSetupEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.ClientTickEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.EntityRenderersEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.RegisterColorHandlersEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.RegisterItemModelsEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.RegisterKeyMappingsEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.RegisterMenuScreensEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.RegisterParticleProvidersEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.RegisterRangeSelectItemModelPropertyEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

import net.mcreator.butchery.ButcheryMod;
import net.mcreator.butchery.compat.ClientRecipeLoader;
import net.mcreator.butchery.compat.EventBus;
import net.mcreator.butchery.compat.FabricClientEventBridge;
import net.mcreator.butchery.compat.NetworkBridgeClient;

public class ButcheryModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientRecipeLoader.register();
		EventBus.post(new FMLClientSetupEvent());

		EventBus.post(new RegisterKeyMappingsEvent());
		EventBus.post(new EntityRenderersEvent.RegisterLayerDefinitions());
		EventBus.post(new EntityRenderersEvent.RegisterRenderers());
		EventBus.post(new RegisterMenuScreensEvent());
		EventBus.post(new RegisterParticleProvidersEvent());
		EventBus.post(new RegisterClientExtensionsEvent());
		EventBus.post(new RegisterColorHandlersEvent.Block());
		net.mcreator.butchery.compat.ClientExtensions.applyBlockColors();
		EventBus.post(new RegisterItemModelsEvent());
		EventBus.post(new RegisterRangeSelectItemModelPropertyEvent());
		net.mcreator.butchery.compat.ClientExtensions.applyBlockColors();

		NetworkBridgeClient.registerClient();
		ClientTickEvents.END_CLIENT_TICK.register(client -> ButcheryMod.tick());
		FabricClientEventBridge.register();
	}
}
