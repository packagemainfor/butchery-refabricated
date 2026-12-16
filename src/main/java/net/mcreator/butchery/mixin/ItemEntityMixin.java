package net.mcreator.butchery.mixin;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player.ItemEntityPickupEvent;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.mcreator.butchery.compat.EventBus;

/** Replaces NeoForge's ItemEntityPickupEvent.Pre hook. */
@Mixin(ItemEntity.class)
public class ItemEntityMixin {
	@Inject(method = "playerTouch", at = @At("HEAD"))
	private void butchery$itemPickup(Player player, CallbackInfo ci) {
		ItemEntity itemEntity = (ItemEntity) (Object) this;
		if (!itemEntity.level().isClientSide()) {
			EventBus.post(new ItemEntityPickupEvent.Pre(player, itemEntity));
		}
	}
}
