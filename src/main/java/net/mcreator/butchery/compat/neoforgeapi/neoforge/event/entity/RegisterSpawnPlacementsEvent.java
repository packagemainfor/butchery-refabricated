package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class RegisterSpawnPlacementsEvent extends Event {
	public RegisterSpawnPlacementsEvent() {
	}

	public <T extends net.minecraft.world.entity.Entity> void register(net.minecraft.world.entity.EntityType<T> type, Object placement, Object heightmap, Object predicate) {
	}
}
