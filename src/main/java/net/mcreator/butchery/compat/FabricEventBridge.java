package net.mcreator.butchery.compat;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.entity.event.v1.effect.ServerMobEffectEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.RegisterCommandsEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.living.LivingDamageEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.living.LivingDeathEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.living.MobEffectEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player.PlayerEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player.PlayerInteractEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.level.BlockEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.tick.PlayerTickEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.tick.ServerTickEvent;

/** Wires NeoForge-style events to Fabric API callbacks. */
public final class FabricEventBridge {
	private FabricEventBridge() {
	}

	public static void register() {
		UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
			PlayerInteractEvent.RightClickBlock event = new PlayerInteractEvent.RightClickBlock(player, hand, hit.getBlockPos(), hit);
			EventBus.post(event);
			return event.isCanceled() ? InteractionResult.SUCCESS : InteractionResult.PASS;
		});

		UseItemCallback.EVENT.register((player, level, hand) -> {
			PlayerInteractEvent.RightClickItem event = new PlayerInteractEvent.RightClickItem(player, hand);
			EventBus.post(event);
			return event.isCanceled() ? InteractionResult.SUCCESS : InteractionResult.PASS;
		});

		AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) -> {
			PlayerInteractEvent.LeftClickBlock event = new PlayerInteractEvent.LeftClickBlock(player, hand, pos, direction);
			EventBus.post(event);
			return event.isCanceled() ? InteractionResult.SUCCESS : InteractionResult.PASS;
		});

		ServerLivingEntityEvents.ALLOW_DEATH.register((entity, source, amount) -> {
			LivingDeathEvent event = new LivingDeathEvent(entity, source);
			EventBus.post(event);
			return !event.isCanceled();
		});

		ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamage, damageTaken, blocked) -> {
			if (!blocked) {
				EventBus.post(new LivingDamageEvent.Pre(entity, source, damageTaken));
			}
		});

		PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, blockEntity) -> {
			BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(level, pos, state, player);
			EventBus.post(event);
			return !event.isCanceled();
		});

		ServerPlayerEvents.JOIN.register(player -> EventBus.post(new PlayerEvent.PlayerLoggedInEvent(player)));
		ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> EventBus.post(new PlayerEvent.PlayerRespawnEvent(newPlayer)));
		ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> EventBus.post(new PlayerEvent.Clone(newPlayer, oldPlayer, !alive)));

		ServerMobEffectEvents.BEFORE_REMOVE.register((effect, entity, context) -> EventBus.post(new MobEffectEvent.Remove(entity, effect)));

		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> EventBus.post(new RegisterCommandsEvent(dispatcher)));

		net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.ENTITY_LOAD.register((entity, level) ->
				EventBus.post(new net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.EntityJoinLevelEvent(entity, level)));
		net.fabricmc.fabric.api.entity.event.v1.ServerEntityLevelChangeEvents.AFTER_PLAYER_CHANGE_LEVEL.register((player, origin, destination) ->
				EventBus.post(new PlayerEvent.PlayerChangedDimensionEvent(player)));

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			EventBus.post(new ServerTickEvent.Post());
			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				EventBus.post(new PlayerTickEvent.Post(player));
			}
		});
	}
}
