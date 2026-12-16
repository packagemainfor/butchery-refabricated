package net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling;

import java.util.concurrent.CompletableFuture;

import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.world.entity.player.Player;

public class PayloadContext implements IPayloadContext {
	private final PacketFlow flow;
	private final Player player;
	private final Connection connection;

	public PayloadContext(PacketFlow flow, Player player, Connection connection) {
		this.flow = flow;
		this.player = player;
		this.connection = connection;
	}

	@Override
	public PacketFlow flow() {
		return flow;
	}

	@Override
	public Player player() {
		return player;
	}

	@Override
	public Connection connection() {
		return connection;
	}

	@Override
	public CompletableFuture<Void> enqueueWork(Runnable runnable) {
		runnable.run();
		return CompletableFuture.completedFuture(null);
	}
}
