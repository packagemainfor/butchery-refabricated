package net.mcreator.butchery.compat;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.protocol.PacketFlow;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling.IPayloadHandler;

/** Client-only half of the network bridge, kept out of the common class path. */
public final class NetworkBridgeClient {
	private NetworkBridgeClient() {
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void registerClient() {
		for (NetworkBridge.Entry entry : NetworkBridge.getEntries()) {
			ClientPlayNetworking.registerGlobalReceiver(entry.type(), (payload, context) -> {
				IPayloadHandler handler = entry.clientHandler();
				handler.handle(payload, new net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling.PayloadContext(
						PacketFlow.CLIENTBOUND, context.player(), context.player().connection.connection));
			});
		}
	}
}