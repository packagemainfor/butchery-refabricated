package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.living;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public abstract class MobEffectEvent extends Event {
	private final LivingEntity entity;
	private final MobEffectInstance effectInstance;

	protected MobEffectEvent(LivingEntity entity, MobEffectInstance effectInstance) {
		this.entity = entity;
		this.effectInstance = effectInstance;
	}

	public LivingEntity getEntity() {
		return entity;
	}

	public MobEffectInstance getEffectInstance() {
		return effectInstance;
	}

	public static class Remove extends MobEffectEvent {
		public Remove(LivingEntity entity, MobEffectInstance effectInstance) {
			super(entity, effectInstance);
		}
	}

	public static class Expired extends MobEffectEvent {
		public Expired(LivingEntity entity, MobEffectInstance effectInstance) {
			super(entity, effectInstance);
		}
	}

	public static class Added extends MobEffectEvent {
		public Added(LivingEntity entity, MobEffectInstance effectInstance) {
			super(entity, effectInstance);
		}
	}
}
