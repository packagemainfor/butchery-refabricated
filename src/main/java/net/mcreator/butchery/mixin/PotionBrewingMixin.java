package net.mcreator.butchery.mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.common.brewing.IBrewingRecipe;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.brewing.RegisterBrewingRecipesEvent;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.mcreator.butchery.compat.EventBus;

/**
 * Replaces NeoForge's RegisterBrewingRecipesEvent hook and its brewing-stand
 * patch: the event fills the custom recipe list, and the potion checks below
 * consult it exactly like NeoForge did.
 */
@Mixin(PotionBrewing.class)
public class PotionBrewingMixin {
	@Unique
	private static boolean butchery$brewingRecipesPosted;

	@Inject(method = "addVanillaMixes", at = @At("TAIL"))
	private static void butchery$registerBrewingRecipes(PotionBrewing.Builder builder, CallbackInfo ci) {
		if (!butchery$brewingRecipesPosted) {
			butchery$brewingRecipesPosted = true;
			EventBus.post(new RegisterBrewingRecipesEvent());
		}
	}

	@Inject(method = "isIngredient", at = @At("RETURN"), cancellable = true)
	private void butchery$isIngredient(ItemStack ingredient, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ()) {
			for (IBrewingRecipe recipe : RegisterBrewingRecipesEvent.getRecipes()) {
				if (recipe.isIngredient(ingredient)) {
					cir.setReturnValue(true);
					return;
				}
			}
		}
	}

	@Inject(method = "hasMix", at = @At("RETURN"), cancellable = true)
	private void butchery$hasMix(ItemStack source, ItemStack ingredient, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ()) {
			for (IBrewingRecipe recipe : RegisterBrewingRecipesEvent.getRecipes()) {
				if (recipe.isInput(source) && recipe.isIngredient(ingredient)) {
					cir.setReturnValue(true);
					return;
				}
			}
		}
	}

	@Inject(method = "mix", at = @At("HEAD"), cancellable = true)
	private void butchery$mix(ItemStack ingredient, ItemStack source, CallbackInfoReturnable<ItemStack> cir) {
		for (IBrewingRecipe recipe : RegisterBrewingRecipesEvent.getRecipes()) {
			if (recipe.isInput(source) && recipe.isIngredient(ingredient)) {
				ItemStack output = recipe.getOutput(source, ingredient);
				if (!output.isEmpty()) {
					cir.setReturnValue(output);
					return;
				}
			}
		}
	}
}
