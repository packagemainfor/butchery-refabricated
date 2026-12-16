package net.mcreator.butchery.network;

import com.mojang.serialization.Codec;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import net.mcreator.butchery.ButcheryMod;
import net.mcreator.butchery.compat.NetworkBridge;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.fml.event.lifecycle.FMLCommonSetupEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.common.util.ValueIOSerializable;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player.PlayerEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.tick.PlayerTickEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.network.PacketDistributor;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling.IPayloadContext;

@EventBusSubscriber
public class ButcheryModVariables {
	public static final AttachmentType<PlayerVariables> PLAYER_VARIABLES = AttachmentRegistry.createPersistent(Identifier.fromNamespaceAndPath(ButcheryMod.MODID, "player_variables"), PlayerVariables.CODEC);

	public static PlayerVariables get(net.minecraft.world.entity.Entity player) {
		return player.getAttachedOrCreate(PLAYER_VARIABLES, PlayerVariables::new);
	}

	public static void set(net.minecraft.world.entity.Entity player, PlayerVariables variables) {
		player.setAttached(PLAYER_VARIABLES, variables);
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		ButcheryMod.addNetworkMessage(PlayerVariablesSyncMessage.TYPE, PlayerVariablesSyncMessage.STREAM_CODEC, PlayerVariablesSyncMessage::handleData);
	}

	@SubscribeEvent
	public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
		if (event.getEntity() instanceof ServerPlayer player)
			PacketDistributor.sendToPlayer(player, new PlayerVariablesSyncMessage(get(player)));
	}

	@SubscribeEvent
	public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
		if (event.getEntity() instanceof ServerPlayer player)
			PacketDistributor.sendToPlayer(player, new PlayerVariablesSyncMessage(get(player)));
	}

	@SubscribeEvent
	public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
		if (event.getEntity() instanceof ServerPlayer player)
			PacketDistributor.sendToPlayer(player, new PlayerVariablesSyncMessage(get(player)));
	}

	@SubscribeEvent
	public static void onPlayerTickUpdateSyncPlayerVariables(PlayerTickEvent.Post event) {
		if (event.getEntity() instanceof ServerPlayer player && get(player)._syncDirty) {
			PacketDistributor.sendToPlayer(player, new PlayerVariablesSyncMessage(get(player)));
			get(player)._syncDirty = false;
		}
	}

	@SubscribeEvent
	public static void clonePlayer(PlayerEvent.Clone event) {
		PlayerVariables original = get(event.getOriginal());
		PlayerVariables clone = new PlayerVariables();
		clone.first_join_guide = original.first_join_guide;
		set(event.getEntity(), clone);
	}

	public static class PlayerVariables implements ValueIOSerializable {
		boolean _syncDirty = false;
		public double first_join_guide = 0;

		public static final Codec<PlayerVariables> CODEC = Codec.DOUBLE.xmap(value -> {
			PlayerVariables variables = new PlayerVariables();
			variables.first_join_guide = value;
			return variables;
		}, variables -> variables.first_join_guide);

		@Override
		public void serialize(ValueOutput output) {
			output.putDouble("first_join_guide", first_join_guide);
		}

		@Override
		public void deserialize(ValueInput input) {
			first_join_guide = input.getDoubleOr("first_join_guide", 0);
		}

		public void markSyncDirty() {
			_syncDirty = true;
		}
	}

	public record PlayerVariablesSyncMessage(PlayerVariables data) implements CustomPacketPayload {
		public static final Type<PlayerVariablesSyncMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(ButcheryMod.MODID, "player_variables_sync"));
		public static final StreamCodec<RegistryFriendlyByteBuf, PlayerVariablesSyncMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, PlayerVariablesSyncMessage message) -> {
			TagValueOutput output = TagValueOutput.createWithoutContext(ProblemReporter.DISCARDING);
			message.data.serialize(output);
			buffer.writeNbt(output.buildResult());
		}, (RegistryFriendlyByteBuf buffer) -> {
			PlayerVariablesSyncMessage message = new PlayerVariablesSyncMessage(new PlayerVariables());
			message.data.deserialize(TagValueInput.create(ProblemReporter.DISCARDING, buffer.registryAccess(), buffer.readNbt()));
			return message;
		});

		@Override
		public Type<PlayerVariablesSyncMessage> type() {
			return TYPE;
		}

		public static void register() {
			NetworkBridge.register(TYPE, STREAM_CODEC, (message, context) -> {
			}, PlayerVariablesSyncMessage::handleData);
		}

		public static void handleData(final PlayerVariablesSyncMessage message, final IPayloadContext context) {
			if (context.flow() == PacketFlow.CLIENTBOUND && message.data != null) {
				context.enqueueWork(() -> {
					TagValueOutput output = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, context.player().registryAccess());
					message.data.serialize(output);
					get(context.player()).deserialize(TagValueInput.create(ProblemReporter.DISCARDING, context.player().registryAccess(), output.buildResult()));
				}).exceptionally(e -> {
					context.connection().disconnect(Component.literal(e.getMessage()));
					return null;
				});
			}
		}
	}
}
