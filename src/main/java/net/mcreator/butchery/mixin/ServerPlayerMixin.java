package net.mcreator.butchery.mixin;

import java.util.OptionalInt;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player.PlayerContainerEvent;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.mcreator.butchery.compat.EventBus;

/** Replaces NeoForge's PlayerContainerEvent.Open hook. */
@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {
	@Inject(method = "openMenu", at = @At(value = "INVOKE", target = "Ljava/util/OptionalInt;of(I)Ljava/util/OptionalInt;"))
	private void butchery$containerOpen(MenuProvider provider, CallbackInfoReturnable<OptionalInt> cir) {
		ServerPlayer player = (ServerPlayer) (Object) this;
		EventBus.post(new PlayerContainerEvent.Open(player, player.containerMenu));
	}
}
