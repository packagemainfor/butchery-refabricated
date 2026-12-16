package net.mcreator.butchery.procedures;

import net.minecraft.server.permissions.PermissionSet;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player.PlayerEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.butchery.network.ButcheryModVariables;
import net.mcreator.butchery.configuration.ButcheryconfigConfiguration;

import javax.annotation.Nullable;

@EventBusSubscriber
public class FirstjoinguideProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (ButcheryconfigConfiguration.FIRST_JOIN_BOOK.get() == true) {
			if (ButcheryModVariables.get(entity).first_join_guide == 0) {
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
						_ent.level().getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, PermissionSet.ALL_PERMISSIONS,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/give @p patchouli:guide_book{\"patchouli:book\":\"butchery:butchers_guide\"}");
					}
				}
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
						_ent.level().getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, PermissionSet.ALL_PERMISSIONS,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/give @p patchouli:guide_book[patchouli:book=\"butchery:butchers_guide\"]");
					}
				}
				{
					ButcheryModVariables.PlayerVariables _vars = ButcheryModVariables.get(entity);
					_vars.first_join_guide = 1;
					_vars.markSyncDirty();
				}
			}
		}
	}
}