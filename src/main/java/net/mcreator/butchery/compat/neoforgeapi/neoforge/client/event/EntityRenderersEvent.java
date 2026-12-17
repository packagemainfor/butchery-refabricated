package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event;

import java.util.function.Supplier;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public abstract class EntityRenderersEvent extends Event {
	public static class RegisterRenderers extends EntityRenderersEvent {
		public <T extends net.minecraft.world.entity.Entity> void registerEntityRenderer(EntityType<? extends T> type, EntityRendererProvider<T> provider) {
			net.minecraft.client.renderer.entity.EntityRenderers.register(net.minecraft.client.core.registries.BuiltInClientRegistries.ENTITY_RENDERER, type, provider);
		}

		public <E extends net.minecraft.world.level.block.entity.BlockEntity, S extends net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState> void registerBlockEntityRenderer(BlockEntityType<E> type, BlockEntityRendererProvider<? super E, ? super S> provider) {
			net.minecraft.client.renderer.blockentity.BlockEntityRenderers.register((net.minecraft.core.WritableRegistry<net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<?, ?>>) net.minecraft.client.core.registries.BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, type, provider);
		}
	}

	public static class RegisterLayerDefinitions extends EntityRenderersEvent {
		public void registerLayerDefinition(ModelLayerLocation location, Supplier<LayerDefinition> supplier) {
			net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry.registerModelLayer(location, supplier::get);
		}
	}
}
