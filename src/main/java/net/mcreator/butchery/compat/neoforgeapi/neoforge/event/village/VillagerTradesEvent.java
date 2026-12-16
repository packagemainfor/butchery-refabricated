package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.village;

import java.util.List;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.item.trading.MerchantOffer;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class VillagerTradesEvent extends Event {
	private final Int2ObjectMap<List<MerchantOffer>> trades;
	private final ResourceKey<VillagerProfession> type;

	public VillagerTradesEvent(Int2ObjectMap<List<MerchantOffer>> trades, ResourceKey<VillagerProfession> type) {
		this.trades = trades;
		this.type = type;
	}

	public Int2ObjectMap<List<MerchantOffer>> getTrades() {
		return trades;
	}

	public ResourceKey<VillagerProfession> getType() {
		return type;
	}
}
