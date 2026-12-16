package net.mcreator.butchery.compat;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.ClientPlayerNetworkEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.ClientTickEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.RenderGuiEvent;

/** Wires NeoForge-style client events to Fabric API callbacks. */
public final class FabricClientEventBridge {
	private FabricClientEventBridge() {
	}

	public static void register() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> EventBus.post(new ClientTickEvent.Post()));
		ClientTickEvents.START_CLIENT_TICK.register(client -> EventBus.post(new ClientTickEvent.Pre()));
		HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("butchery", "gui_overlay"),
				(gui, deltaTracker) -> EventBus.post(new RenderGuiEvent.Pre(gui)));
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
			if (Minecraft.getInstance().player != null) {
				EventBus.post(new ClientPlayerNetworkEvent.LoggingOut(Minecraft.getInstance().player));
			}
		});
	}
}
