package net.mcreator.butchery.client.fluid;

import org.joml.Vector4f;

import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;
import net.mcreator.butchery.compat.neoforgeapi.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.Camera;

import net.mcreator.butchery.init.ButcheryModFluidTypes;

import javax.annotation.Nullable;

@EventBusSubscriber(Dist.CLIENT)
public class InfectedBloodFluidExtension {
	@SubscribeEvent
	public static void registerFluidTypeExtensions(RegisterClientExtensionsEvent event) {
		event.registerFluidType(new IClientFluidTypeExtensions() {
			private static final Identifier STILL_TEXTURE = Identifier.parse("butchery:block/infected_blood_still");
			private static final Identifier FLOWING_TEXTURE = Identifier.parse("butchery:block/infected_blood_flow");

			@Override
			public Identifier getStillTexture() {
				return STILL_TEXTURE;
			}

			@Override
			public Identifier getFlowingTexture() {
				return FLOWING_TEXTURE;
			}

			@Override
			public Vector4f modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
				return new Vector4f(0.3843137255f, 0f, 0f, fluidFogColor.w);
			}

			@Override
			public void modifyFogRender(Camera camera, @Nullable FogEnvironment environment, float renderDistance, float partialTick, FogData fogData) {
				float nearDistance = fogData.environmentalStart;
				float farDistance = fogData.environmentalEnd;
				Entity entity = camera.entity();
				Level world = entity.level();
				fogData.environmentalStart = 0f;
				fogData.environmentalEnd = Math.min(48f, renderDistance);
			}
		}, ButcheryModFluidTypes.INFECTED_BLOOD_TYPE.get());
	}
}