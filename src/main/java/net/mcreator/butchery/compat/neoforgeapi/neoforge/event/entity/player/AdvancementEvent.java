package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.world.entity.player.Player;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public abstract class AdvancementEvent extends Event {
	private final Player entity;
	private final AdvancementHolder advancement;

	protected AdvancementEvent(Player entity, AdvancementHolder advancement) {
		this.entity = entity;
		this.advancement = advancement;
	}

	public Player getEntity() {
		return entity;
	}

	public AdvancementHolder getAdvancement() {
		return advancement;
	}

	public static class AdvancementEarnEvent extends AdvancementEvent {
		public AdvancementEarnEvent(Player player, AdvancementHolder advancement) {
			super(player, advancement);
		}
	}
}
