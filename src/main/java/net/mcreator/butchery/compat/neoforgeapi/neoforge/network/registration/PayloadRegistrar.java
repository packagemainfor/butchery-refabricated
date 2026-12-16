package net.mcreator.butchery.compat.neoforgeapi.neoforge.network.registration;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling.IPayloadContext;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling.IPayloadHandler;

public class PayloadRegistrar {
	public PayloadRegistrar(String namespace) {
	}

	public <T extends CustomPacketPayload> PayloadRegistrar playBidirectional(CustomPacketPayload.Type<T> type, StreamCodec<? super RegistryFriendlyByteBuf, T> codec,
			IPayloadHandler<T> serverHandler, IPayloadHandler<T> clientHandler) {
		net.mcreator.butchery.compat.NetworkBridge.register(type, codec, serverHandler, clientHandler);
		return this;
	}
}
