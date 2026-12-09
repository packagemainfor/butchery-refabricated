package net.neoforged.neoforge.event.brewing;

import java.util.ArrayList;
import java.util.List;

import net.neoforged.bus.api.Event;
import net.neoforged.neoforge.common.brewing.IBrewingRecipe;

public class RegisterBrewingRecipesEvent extends Event {
	private static final List<IBrewingRecipe> RECIPES = new ArrayList<>();

	public RegisterBrewingRecipesEvent() {
	}

	public Builder getBuilder() {
		return new Builder();
	}

	public static List<IBrewingRecipe> getRecipes() {
		return RECIPES;
	}

	public static class Builder {
		public void addRecipe(IBrewingRecipe recipe) {
			RECIPES.add(recipe);
		}
	}
}
