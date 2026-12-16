package net.mcreator.butchery.mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.FuelValues;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.furnace.FurnaceFuelBurnTimeEvent;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.mcreator.butchery.compat.EventBus;

/** Replaces NeoForge's FurnaceFuelBurnTimeEvent hook. */
@Mixin(AbstractFurnaceBlockEntity.class)
public class AbstractFurnaceBlockEntityMixin {
	@Inject(method = "getBurnDuration", at = @At("HEAD"), cancellable = true)
	private void butchery$fuelBurnTime(FuelValues fuelValues, ItemStack itemStack, CallbackInfoReturnable<Integer> cir) {
		FurnaceFuelBurnTimeEvent event = new FurnaceFuelBurnTimeEvent(itemStack);
		EventBus.post(event);
		if (event.getBurnTime() >= 0) {
			cir.setReturnValue(event.getBurnTime());
		}
	}
}
