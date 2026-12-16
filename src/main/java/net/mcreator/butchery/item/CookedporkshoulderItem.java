package net.mcreator.butchery.item;

import net.minecraft.world.item.ItemStackTemplate;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.ModifyDefaultComponentsEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;

import net.minecraft.world.item.component.UseRemainder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.core.component.DataComponents;

import net.mcreator.butchery.init.ButcheryModItems;

@EventBusSubscriber
public class CookedporkshoulderItem extends Item {
	public CookedporkshoulderItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(8).saturationModifier(0.5f).build()).component(DataComponents.USE_REMAINDER, new UseRemainder(new ItemStackTemplate(ButcheryModItems.CRACKLING.get()))));
	}

	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(ButcheryModItems.COOKED_PORK_SHOULDER.get(), builder -> builder.set(DataComponents.USE_REMAINDER, new UseRemainder(new ItemStackTemplate(ButcheryModItems.CRACKLING.get()))));
	}
}