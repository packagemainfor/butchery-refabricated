package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public abstract class ItemEntityPickupEvent extends Event {
	private final Player player;
	private final ItemEntity itemEntity;

	protected ItemEntityPickupEvent(Player player, ItemEntity itemEntity) {
		this.player = player;
		this.itemEntity = itemEntity;
	}

	public Player getPlayer() {
		return player;
	}

	public ItemEntity getItemEntity() {
		return itemEntity;
	}

	public static class Pre extends ItemEntityPickupEvent {
		public Pre(Player player, ItemEntity itemEntity) {
			super(player, itemEntity);
		}
	}
}
