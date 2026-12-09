package net.mcreator.butchery.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterItemModelsEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.RegisterRangeSelectItemModelPropertyEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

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
