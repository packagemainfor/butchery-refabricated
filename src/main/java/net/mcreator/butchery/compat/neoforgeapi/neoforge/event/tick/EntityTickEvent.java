package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.tick;

import net.minecraft.world.entity.Entity;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public abstract class EntityTickEvent extends Event {
	private final Entity entity;

	protected EntityTickEvent(Entity entity) {
		this.entity = entity;
	}

	public Entity getEntity() {
		return entity;
	}

	public static class Pre extends EntityTickEvent {
		public Pre(Entity entity) {
			super(entity);
		}
	}

	public static class Post extends EntityTickEvent {
		public Post(Entity entity) {
			super(entity);
		}
	}
}
