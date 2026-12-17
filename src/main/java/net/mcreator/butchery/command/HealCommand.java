package net.mcreator.butchery.command;

import net.minecraft.server.permissions.Permissions;
import org.checkerframework.checker.units.qual.s;

import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.RegisterCommandsEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.common.util.FakePlayerFactory;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.Direction;
import net.minecraft.commands.Commands;

import net.mcreator.butchery.procedures.HealcommandProcedure;

@EventBusSubscriber
public class HealCommand {
	@SubscribeEvent
	public static void registerCommand(RegisterCommandsEvent event) {
		event.getDispatcher().register(Commands.literal("heal").requires(Commands.hasPermission(new net.minecraft.server.permissions.PermissionCheck.Require(Permissions.COMMANDS_OWNER))).executes(arguments -> {
			Level world = arguments.getSource().getLevel();
			double x = arguments.getSource().getPosition().x();
			double y = arguments.getSource().getPosition().y();
			double z = arguments.getSource().getPosition().z();
			Entity entity = arguments.getSource().getEntity();
			if (entity == null && world instanceof ServerLevel _servLevel)
				entity = FakePlayerFactory.getMinecraft(_servLevel);
			Direction direction = Direction.DOWN;
			if (entity != null)
				direction = entity.getDirection();

			HealcommandProcedure.execute(entity);
			return 0;
		}));
	}

}