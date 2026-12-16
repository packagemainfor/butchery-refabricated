package net.mcreator.butchery.compat.neoforgeapi.neoforge.common.crafting;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.display.SlotDisplay;

import java.util.stream.Stream;

public interface ICustomIngredient {
	Stream<Holder<Item>> items();

	boolean test(ItemStack stack);

	default boolean isSimple() {
		return true;
	}

	IngredientType<?> getType();

	default SlotDisplay display() {
		return SlotDisplay.Empty.INSTANCE;
	}
}
