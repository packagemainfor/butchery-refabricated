package net.mcreator.butchery.compat;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling.IPayloadContext;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling.IPayloadHandler;

/** Registers MCreator's CustomPacketPayload messages with Fabric networking. */
public final class NetworkBridge {
	private record Entry<T extends CustomPacketPayload>(CustomPacketPayload.Type<T> type,
			StreamCodec<? super RegistryFriendlyByteBuf, T> codec,
			IPayloadHandler<T> serverHandler,
			IPayloadHandler<T> clientHandler) {
	}

	private static final List<Entry<?>> ENTRIES = new ArrayList<>();

	private NetworkBridge() {
	}

	public static <T extends CustomPacketPayload> void register(CustomPacketPayload.Type<T> type,
			StreamCodec<? super RegistryFriendlyByteBuf, T> codec,
			IPayloadHandler<T> serverHandler,
			IPayloadHandler<T> clientHandler) {
		ENTRIES.add(new Entry<>(type, codec, serverHandler, clientHandler));
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void registerCommon() {
		for (Entry entry : ENTRIES) {
			PayloadTypeRegistry.serverboundPlay().register(entry.type(), entry.codec());
			PayloadTypeRegistry.clientboundPlay().register(entry.type(), entry.codec());
			ServerPlayNetworking.registerGlobalReceiver(entry.type(), (payload, context) -> {
				IPayloadHandler handler = entry.serverHandler();
				handler.handle(payload, new net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling.PayloadContext(
						PacketFlow.SERVERBOUND, context.player(), context.player().connection.connection));
			});
		}
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void registerClient() {
		if (FabricLoader.getInstance().getEnvironmentType() != EnvType.CLIENT) {
			return;
		}
		for (Entry entry : ENTRIES) {
			ClientPlayNetworking.registerGlobalReceiver(entry.type(), (payload, context) -> {
				IPayloadHandler handler = entry.clientHandler();
				handler.handle(payload, new net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling.PayloadContext(
						PacketFlow.CLIENTBOUND, context.player(), context.player().connection.connection));
			});
		}
	}
}
