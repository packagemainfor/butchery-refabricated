package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public abstract class PlayerContainerEvent extends Event {
	private final Player entity;
	private final AbstractContainerMenu container;

	protected PlayerContainerEvent(Player player, AbstractContainerMenu container) {
		this.entity = player;
		this.container = container;
	}

	public Player getEntity() {
		return entity;
	}

	public AbstractContainerMenu getContainer() {
		return container;
	}

	public static class Open extends PlayerContainerEvent {
		public Open(Player player, AbstractContainerMenu container) {
			super(player, container);
		}
	}
}
