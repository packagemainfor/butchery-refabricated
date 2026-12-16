package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.extensions.common;

import org.joml.Vector4f;

import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import net.minecraft.resources.Identifier;

public interface IClientFluidTypeExtensions {
	default Identifier getStillTexture() {
		return null;
	}

	default Identifier getFlowingTexture() {
		return null;
	}

	default Vector4f modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
		return fluidFogColor;
	}

	default void modifyFogRender(Camera camera, FogEnvironment environment, float renderDistance, float partialTick, FogData fogData) {
	}
}
