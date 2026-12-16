package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event;

import java.util.function.Function;

import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class RegisterParticleProvidersEvent extends Event {
	public RegisterParticleProvidersEvent() {
	}

	public <T extends ParticleOptions> void registerSpriteSet(ParticleType<T> type, Function<SpriteSet, ParticleProvider<T>> provider) {
		net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry.getInstance().register(type, spriteSet -> provider.apply(spriteSet));
	}
}
