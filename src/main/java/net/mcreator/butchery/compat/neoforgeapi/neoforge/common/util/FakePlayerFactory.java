package net.mcreator.butchery.compat.neoforgeapi.neoforge.common.util;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;

public final class FakePlayerFactory {
	private FakePlayerFactory() {
	}

	public static Player getMinecraft(ServerLevel level) {
		// No synthetic player is created by the port; callers fall back to the command source.
		return null;
	}
}
