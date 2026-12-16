package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public abstract class PlayerEvent extends Event {
	private final Player entity;

	protected PlayerEvent(Player entity) {
		this.entity = entity;
	}

	public Player getEntity() {
		return entity;
	}

	public static class ItemCraftedEvent extends PlayerEvent {
		private final net.minecraft.world.item.ItemStack crafting;

		public ItemCraftedEvent(Player player, net.minecraft.world.item.ItemStack crafting) {
			super(player);
			this.crafting = crafting;
		}

		public net.minecraft.world.item.ItemStack getCrafting() {
			return crafting;
		}
	}

	public static class PlayerLoggedInEvent extends PlayerEvent {
		public PlayerLoggedInEvent(Player player) {
			super(player);
		}
	}

	public static class PlayerRespawnEvent extends PlayerEvent {
		public PlayerRespawnEvent(Player player) {
			super(player);
		}
	}

	public static class PlayerChangedDimensionEvent extends PlayerEvent {
		public PlayerChangedDimensionEvent(Player player) {
			super(player);
		}
	}

	public static class Clone extends PlayerEvent {
		private final Player original;
		private final boolean wasDeath;

		public Clone(Player player, Player original, boolean wasDeath) {
			super(player);
			this.original = original;
			this.wasDeath = wasDeath;
		}

		public Player getOriginal() {
			return original;
		}

		public boolean isWasDeath() {
			return wasDeath;
		}
	}
}
