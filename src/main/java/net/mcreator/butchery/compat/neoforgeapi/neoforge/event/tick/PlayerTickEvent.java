package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.tick;

import net.minecraft.world.entity.player.Player;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public abstract class PlayerTickEvent extends Event {
	private final Player entity;

	protected PlayerTickEvent(Player entity) {
		this.entity = entity;
	}

	public Player getEntity() {
		return entity;
	}

	public static class Pre extends PlayerTickEvent {
		public Pre(Player entity) {
			super(entity);
		}
	}

	public static class Post extends PlayerTickEvent {
		public Post(Player entity) {
			super(entity);
		}
	}
}
