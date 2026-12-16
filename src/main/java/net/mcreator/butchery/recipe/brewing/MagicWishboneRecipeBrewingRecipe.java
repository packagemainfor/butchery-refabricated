package net.mcreator.butchery.recipe.brewing;

import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.common.brewing.IBrewingRecipe;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

import net.mcreator.butchery.init.ButcheryModItems;

@EventBusSubscriber
public class MagicWishboneRecipeBrewingRecipe implements IBrewingRecipe {
	@SubscribeEvent
	public static void init(RegisterBrewingRecipesEvent event) {
		event.getBuilder().addRecipe(new MagicWishboneRecipeBrewingRecipe());
	}

	@Override
	public boolean isInput(ItemStack input) {
		return Ingredient.of(ButcheryModItems.WISHBONE.get()).test(input);
	}

	@Override
	public boolean isIngredient(ItemStack ingredient) {
		return Ingredient.of(Items.NETHER_STAR).test(ingredient);
	}

	@Override
	public ItemStack getOutput(ItemStack input, ItemStack ingredient) {
		if (isInput(input) && isIngredient(ingredient)) {
			return new ItemStack(ButcheryModItems.MAGIC_WISHBONE.get());
		}
		return ItemStack.EMPTY;
	}
}