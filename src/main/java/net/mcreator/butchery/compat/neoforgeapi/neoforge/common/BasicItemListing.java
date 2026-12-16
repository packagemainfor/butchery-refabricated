package net.mcreator.butchery.compat.neoforgeapi.neoforge.common;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;

public class BasicItemListing extends MerchantOffer {
	public BasicItemListing(ItemStack price, ItemStack forSale, int maxTrades, int xp, float priceMult) {
		super(new ItemCost(price.getItem(), price.getCount()), forSale, maxTrades, xp, priceMult);
	}
}
