package net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling;

import java.util.concurrent.CompletableFuture;

import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.world.entity.player.Player;

public interface IPayloadContext {
	PacketFlow flow();

	Player player();

	Connection connection();

	CompletableFuture<Void> enqueueWork(Runnable runnable);
}
