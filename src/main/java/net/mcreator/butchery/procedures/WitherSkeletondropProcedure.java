package net.mcreator.butchery.procedures;

import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.living.LivingDeathEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.ICancellableEvent;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.monster.skeleton.WitherSkeleton;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.butchery.configuration.ButcheryconfigConfiguration;

import javax.annotation.Nullable;

@EventBusSubscriber
public class WitherSkeletondropProcedure {
	@SubscribeEvent
	public static void onEntityDeath(LivingDeathEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity(), event.getSource().getEntity());
		}
	}

	public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
		execute(null, world, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (entity instanceof WitherSkeleton || entity.getType().builtInRegistryHolder().is(TagKey.create(Registries.ENTITY_TYPE, Identifier.parse("forge:wither_skeleton")))
				|| entity.getType().builtInRegistryHolder().is(TagKey.create(Registries.ENTITY_TYPE, Identifier.parse("c:wither_skeleton")))) {
			if (!(entity instanceof LivingEntity _livEnt3 && _livEnt3.isBaby())) {
				if (ButcheryconfigConfiguration.WITHER_SKELETON_CORPSE.get() == true) {
					if (ButcheryconfigConfiguration.SPECIFIC_TOOLS.get() == true) {
						if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(TagKey.create(Registries.ITEM, Identifier.parse("forge:cleaver")))
								|| (sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(TagKey.create(Registries.ITEM, Identifier.parse("c:cleaver")))
								|| EnchantmentHelper.getItemEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("butchery:butcherstouch"))), (sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY)) != 0) {
							if (event instanceof ICancellableEvent _cancellable) {
								_cancellable.setCanceled(true);
							}
							{
								Entity _ent = entity;
								if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
									_ent.level().getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null,
											PermissionSet.ALL_PERMISSIONS, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/loot spawn ~ ~-1 ~ loot butchery:blocks/wither_skeleton_corpse_loot");
								}
							}
						}
					} else if (ButcheryconfigConfiguration.SPECIFIC_TOOLS.get() == false) {
						if (event instanceof ICancellableEvent _cancellable) {
							_cancellable.setCanceled(true);
						}
						{
							Entity _ent = entity;
							if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
								_ent.level().getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, PermissionSet.ALL_PERMISSIONS,
										_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/loot spawn ~ ~-1 ~ loot butchery:blocks/wither_skeleton_corpse_loot");
							}
						}
					} else if (sourceentity instanceof Animal) {
						if (ButcheryconfigConfiguration.WITHER_SKELETON_CORPSE.get() == true) {
							if (event instanceof ICancellableEvent _cancellable) {
								_cancellable.setCanceled(true);
							}
							{
								Entity _ent = entity;
								if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
									_ent.level().getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null,
											PermissionSet.ALL_PERMISSIONS, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/loot spawn ~ ~-1 ~ loot butchery:blocks/wither_skeleton_corpse_loot");
								}
							}
						}
					} else if (sourceentity instanceof Monster) {
						if (ButcheryconfigConfiguration.WITHER_SKELETON_CORPSE.get() == true) {
							if (event instanceof ICancellableEvent _cancellable) {
								_cancellable.setCanceled(true);
							}
							{
								Entity _ent = entity;
								if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
									_ent.level().getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null,
											PermissionSet.ALL_PERMISSIONS, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/loot spawn ~ ~-1 ~ loot butchery:blocks/wither_skeleton_corpse_loot");
								}
							}
						}
					}
				}
			}
		}
	}
}