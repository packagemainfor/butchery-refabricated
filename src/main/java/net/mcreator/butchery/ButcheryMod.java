package net.mcreator.butchery;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Iterator;
import java.util.Collection;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

import javax.annotation.Nullable;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;
import net.mcreator.butchery.compat.neoforgeapi.api.distmarker.Dist;
import net.mcreator.butchery.compat.neoforgeapi.fml.event.lifecycle.FMLCommonSetupEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.event.lifecycle.FMLConstructModEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.loading.FMLEnvironment;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.network.handling.IPayloadHandler;

import net.mcreator.butchery.compat.ButcheryData;
import net.mcreator.butchery.compat.ButcheryLoot;
import net.mcreator.butchery.compat.ButcheryWorldgen;
import net.mcreator.butchery.compat.EventBus;
import net.mcreator.butchery.compat.FabricEventBridge;
import net.mcreator.butchery.compat.ModClassScanner;
import net.mcreator.butchery.compat.NetworkBridge;
import net.mcreator.butchery.init.*;

public class ButcheryMod implements ModInitializer {
	public static final Logger LOGGER = LogManager.getLogger(ButcheryMod.class);
	public static final String MODID = "butchery";

	@Override
	public void onInitialize() {
		FMLEnvironment.dist = FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT ? Dist.CLIENT : Dist.DEDICATED_SERVER;
		ButcheryData.init();

		ButcheryModSounds.REGISTRY.register();
		ButcheryModBlocks.REGISTRY.register();
		ButcheryModBlockEntities.REGISTRY.register();
		ButcheryModItems.REGISTRY.register();
		ButcheryModEntities.REGISTRY.register();
		ButcheryModTabs.REGISTRY.register();
		ButcheryModFeatures.REGISTRY.register();
		ButcheryModMobEffects.REGISTRY.register();
		ButcheryModMenus.REGISTRY.register();
		ButcheryModParticleTypes.REGISTRY.register();
		ButcheryModFluids.REGISTRY.register();
		ButcheryModFluidTypes.REGISTRY.register();
		ButcheryModRecipeTypes.RECIPE_TYPES.register();
		ButcheryModRecipeTypes.SERIALIZERS.register();

		ModClassScanner.registerEventSubscribers("net.mcreator.butchery", FMLEnvironment.dist);
		EventBus.post(new FMLConstructModEvent());
		EventBus.post(new FMLCommonSetupEvent());

		net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.EntityAttributeCreationEvent attributeEvent = new net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.EntityAttributeCreationEvent();
		EventBus.post(attributeEvent);
		attributeEvent.getAttributes().forEach((type, supplier) -> {
			@SuppressWarnings("unchecked")
			net.minecraft.world.entity.EntityType<? extends net.minecraft.world.entity.LivingEntity> livingType =
					(net.minecraft.world.entity.EntityType<? extends net.minecraft.world.entity.LivingEntity>) (net.minecraft.world.entity.EntityType<?>) type;
			net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry.register(livingType, supplier);
		});

		NetworkBridge.registerCommon();
		FabricEventBridge.register();
		ButcheryWorldgen.register();
		ButcheryLoot.register();
		ServerTickEvents.END_SERVER_TICK.register(server -> tick());
	}

	public static <T extends CustomPacketPayload> void addNetworkMessage(CustomPacketPayload.Type<T> id, StreamCodec<? extends FriendlyByteBuf, T> reader, IPayloadHandler<T> handler) {
		NetworkBridge.register(id, (StreamCodec) reader, handler, handler);
	}

	private static final Collection<QueuedWork> workQueue = new ConcurrentLinkedQueue<>();

	private static final class QueuedWork {
		private final Runnable action;
		private final AtomicInteger ticks;
		private final boolean server;

		private QueuedWork(Runnable action, int ticks, boolean server) {
			this.action = action;
			this.ticks = new AtomicInteger(ticks);
			this.server = server;
		}
	}

	public static void queueServerWork(int tick, Runnable action) {
		boolean serverThread = FMLEnvironment.dist == Dist.DEDICATED_SERVER || Thread.currentThread().getName().toLowerCase().contains("server");
		workQueue.add(new QueuedWork(action, tick, serverThread));
	}

	public static void tick() {
		tick(FMLEnvironment.dist == Dist.DEDICATED_SERVER || Thread.currentThread().getName().toLowerCase().contains("server"));
	}

	private static void tick(boolean server) {
		Iterator<QueuedWork> iterator = workQueue.iterator();
		while (iterator.hasNext()) {
			QueuedWork work = iterator.next();
			if (work.server != server) {
				continue;
			}
			if (work.ticks.decrementAndGet() <= 0) {
				iterator.remove();
				work.action.run();
			}
		}
	}

	private static Object minecraft;
	private static MethodHandle playerHandle;

	@Nullable
	public static Player clientPlayer() {
		if (FMLEnvironment.dist.isClient()) {
			try {
				if (minecraft == null || playerHandle == null) {
					Class<?> minecraftClass = Class.forName("net.minecraft.client.Minecraft");
					minecraft = MethodHandles.publicLookup().findStatic(minecraftClass, "getInstance", MethodType.methodType(minecraftClass)).invoke();
					playerHandle = MethodHandles.publicLookup().findGetter(minecraftClass, "player", Class.forName("net.minecraft.client.player.LocalPlayer"));
				}
				return (Player) playerHandle.invoke(minecraft);
			} catch (Throwable e) {
				LOGGER.error("Failed to get client player", e);
				return null;
			}
		}
		return null;
	}
}
