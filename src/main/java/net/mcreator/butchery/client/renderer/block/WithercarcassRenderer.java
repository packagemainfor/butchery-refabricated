package net.mcreator.butchery.client.renderer.block;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.EntityRenderersEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;
import net.mcreator.butchery.compat.neoforgeapi.api.distmarker.Dist;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Direction;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.world.entity.AnimationState;

import net.mcreator.butchery.procedures.WitherConditionProcedure;
import net.mcreator.butchery.init.ButcheryModBlockEntities;
import net.mcreator.butchery.client.model.animations.wither_carcassAnimation;
import net.mcreator.butchery.client.model.Modelwither;
import net.mcreator.butchery.block.entity.WithercarcassBlockEntity;
import net.mcreator.butchery.block.WithercarcassBlock;

import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

@EventBusSubscriber(Dist.CLIENT)
public class WithercarcassRenderer implements BlockEntityRenderer<WithercarcassBlockEntity, WithercarcassRenderer.RenderState> {
	private final CustomHierarchicalModel model;
	private final Identifier texture;

	WithercarcassRenderer(BlockEntityRendererProvider.Context context) {
		this.model = new CustomHierarchicalModel(context.bakeLayer(Modelwither.LAYER_LOCATION));
		this.texture = Identifier.parse("butchery:textures/block/wither.png");
	}

	private void updateRenderState(WithercarcassBlockEntity blockEntity, float partialTick, RenderState renderState) {
		int tickCount = (int) blockEntity.getLevel().getGameTime();
		renderState.living.ageInTicks = tickCount + partialTick;
		renderState.animationState0 = blockEntity.animationState0;
		blockEntity.animationState0.animateWhen(WitherConditionProcedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
	}

	@Override
	public RenderState createRenderState() {
		return new RenderState();
	}

	@Override
	public void extractRenderState(WithercarcassBlockEntity blockEntity, RenderState renderState, float partialTick, Vec3 cameraPos, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPos, breakProgress);
		renderState.blockState = blockEntity.getBlockState();
		updateRenderState(blockEntity, partialTick, renderState);
	}
	public void submit(RenderState renderState, PoseStack poseStack, SubmitNodeCollector renderer, CameraRenderState cameraState) {
		poseStack.pushPose();
		poseStack.scale(-1, -1, 1);
		poseStack.translate(-0.5, -0.5, 0.5);
		BlockState state = renderState.blockState;
		Direction facing = state.getValue(WithercarcassBlock.FACING);
		switch (facing) {
			case NORTH -> {
			}
			case EAST -> poseStack.mulPose(new org.joml.Matrix4f().rotation(Axis.YP.rotationDegrees(90)));
			case WEST -> poseStack.mulPose(new org.joml.Matrix4f().rotation(Axis.YP.rotationDegrees(-90)));
			case SOUTH -> poseStack.mulPose(new org.joml.Matrix4f().rotation(Axis.YP.rotationDegrees(180)));
		}
		poseStack.translate(0, -1, 0);
		model.setupBlockEntityAnim(renderState);
		renderer.submitModel(model, renderState.living, poseStack, RenderTypes.entityCutout(texture), renderState.lightCoords, OverlayTexture.NO_OVERLAY, 0);
		poseStack.popPose();
	}

	@SubscribeEvent
	public static void registerBlockEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(ButcheryModBlockEntities.WITHER_CARCASS.get(), WithercarcassRenderer::new);
	}

	private static final class CustomHierarchicalModel extends Modelwither {
		private final KeyframeAnimation keyframeAnimation0;

		public CustomHierarchicalModel(ModelPart root) {
			super(root);
			this.keyframeAnimation0 = wither_carcassAnimation.shrink.bake(root);
		}

		public void setupBlockEntityAnim(RenderState renderState) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			this.keyframeAnimation0.apply(renderState.animationState0, renderState.living.ageInTicks, 1f);
			super.setupAnim(renderState.living);
		}
	}

	public static class RenderState extends BlockEntityRenderState {
		final LivingEntityRenderState living = new LivingEntityRenderState();
		BlockState blockState;
		AnimationState animationState0;
	}
}