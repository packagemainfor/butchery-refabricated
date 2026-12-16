package net.mcreator.butchery.mixin;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.level.ServerPlayer;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player.AdvancementEvent;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.mcreator.butchery.compat.EventBus;

/** Replaces NeoForge's AdvancementEvent.AdvancementEarnEvent hook. */
@Mixin(PlayerAdvancements.class)
public class PlayerAdvancementsMixin {
	@Shadow
	private ServerPlayer player;

	@Inject(method = "award", at = @At(value = "INVOKE", target = "Lnet/minecraft/advancements/AdvancementRewards;grant(Lnet/minecraft/server/level/ServerPlayer;)V"))
	private void butchery$awardAdvancement(AdvancementHolder holder, String criterion, CallbackInfoReturnable<Boolean> cir) {
		EventBus.post(new AdvancementEvent.AdvancementEarnEvent(this.player, holder));
	}
}
