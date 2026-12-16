package net.mcreator.butchery.mixin;

import net.minecraft.world.entity.Entity;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.tick.EntityTickEvent;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.mcreator.butchery.compat.EventBus;

/** Replaces NeoForge's EntityTickEvent.Pre hook. */
@Mixin(Entity.class)
public class EntityMixin {
	@Inject(method = "tick", at = @At("HEAD"))
	private void butchery$entityTick(CallbackInfo ci) {
		EventBus.post(new EntityTickEvent.Pre((Entity) (Object) this));
	}
}
