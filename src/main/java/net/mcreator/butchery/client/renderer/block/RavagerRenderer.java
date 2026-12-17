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

import net.mcreator.butchery.procedures.Ravageranimationcondition5Procedure;
import net.mcreator.butchery.procedures.Ravageranimationcondition4Procedure;
import net.mcreator.butchery.procedures.Ravageranimationcondition3Procedure;
import net.mcreator.butchery.procedures.Ravageranimationcondition2Procedure;
import net.mcreator.butchery.procedures.Ravageranimationcondition1Procedure;
import net.mcreator.butchery.init.ButcheryModBlockEntities;
import net.mcreator.butchery.client.model.animations.ravager_leg_4Animation;
import net.mcreator.butchery.client.model.animations.ravager_leg_3Animation;
import net.mcreator.butchery.client.model.animations.ravager_leg_2Animation;
import net.mcreator.butchery.client.model.animations.ravager_leg_1Animation;
import net.mcreator.butchery.client.model.animations.ravager_headlessAnimation;
import net.mcreator.butchery.client.model.Modelravager;
import net.mcreator.butchery.block.entity.RavagerBlockEntity;
import net.mcreator.butchery.block.RavagerBlock;

import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

@EventBusSubscriber(Dist.CLIENT)
public class RavagerRenderer implements BlockEntityRenderer<RavagerBlockEntity, RavagerRenderer.RenderState> {
	private final CustomHierarchicalModel model;
	private final Identifier texture;

	RavagerRenderer(BlockEntityRendererProvider.Context context) {
		this.model = new CustomHierarchicalModel(context.bakeLayer(Modelravager.LAYER_LOCATION));
		this.texture = Identifier.parse("butchery:textures/block/ravager.png");
	}

	private void updateRenderState(RavagerBlockEntity blockEntity, float partialTick, RenderState renderState) {
		int tickCount = (int) blockEntity.getLevel().getGameTime();
		renderState.living.ageInTicks = tickCount + partialTick;
		renderState.animationState0 = blockEntity.animationState0;
		renderState.animationState1 = blockEntity.animationState1;
		renderState.animationState2 = blockEntity.animationState2;
		renderState.animationState3 = blockEntity.animationState3;
		renderState.animationState4 = blockEntity.animationState4;
		blockEntity.animationState0.animateWhen(Ravageranimationcondition1Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState1.animateWhen(Ravageranimationcondition2Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState2.animateWhen(Ravageranimationcondition3Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState3.animateWhen(Ravageranimationcondition4Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState4.animateWhen(Ravageranimationcondition5Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
	}

	@Override
	public RenderState createRenderState() {
		return new RenderState();
	}

	@Override
	public void extractRenderState(RavagerBlockEntity blockEntity, RenderState renderState, float partialTick, Vec3 cameraPos, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPos, breakProgress);
		renderState.blockState = blockEntity.getBlockState();
		updateRenderState(blockEntity, partialTick, renderState);
	}
	public void submit(RenderState renderState, PoseStack poseStack, SubmitNodeCollector renderer, CameraRenderState cameraState) {
		poseStack.pushPose();
		poseStack.scale(-1, -1, 1);
		poseStack.translate(-0.5, -0.5, 0.5);
		BlockState state = renderState.blockState;
		Direction facing = state.getValue(RavagerBlock.FACING);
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
		event.registerBlockEntityRenderer(ButcheryModBlockEntities.RAVAGER.get(), RavagerRenderer::new);
	}

	private static final class CustomHierarchicalModel extends Modelravager {
		private final KeyframeAnimation keyframeAnimation0;
		private final KeyframeAnimation keyframeAnimation1;
		private final KeyframeAnimation keyframeAnimation2;
		private final KeyframeAnimation keyframeAnimation3;
		private final KeyframeAnimation keyframeAnimation4;

		public CustomHierarchicalModel(ModelPart root) {
			super(root);
			this.keyframeAnimation0 = ravager_headlessAnimation.ravager_headless.bake(root);
			this.keyframeAnimation1 = ravager_leg_1Animation.ravager_leg_1.bake(root);
			this.keyframeAnimation2 = ravager_leg_2Animation.ravager_leg_2.bake(root);
			this.keyframeAnimation3 = ravager_leg_3Animation.ravager_leg_3.bake(root);
			this.keyframeAnimation4 = ravager_leg_4Animation.ravager_leg_4.bake(root);
		}

		public void setupBlockEntityAnim(RenderState renderState) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			this.keyframeAnimation0.apply(renderState.animationState0, renderState.living.ageInTicks, 1f);
			this.keyframeAnimation1.apply(renderState.animationState1, renderState.living.ageInTicks, 1f);
			this.keyframeAnimation2.apply(renderState.animationState2, renderState.living.ageInTicks, 1f);
			this.keyframeAnimation3.apply(renderState.animationState3, renderState.living.ageInTicks, 1f);
			this.keyframeAnimation4.apply(renderState.animationState4, renderState.living.ageInTicks, 1f);
			super.setupAnim(renderState.living);
		}
	}

	public static class RenderState extends BlockEntityRenderState {
		final LivingEntityRenderState living = new LivingEntityRenderState();
		BlockState blockState;
		AnimationState animationState0;
		AnimationState animationState1;
		AnimationState animationState2;
		AnimationState animationState3;
		AnimationState animationState4;
	}
}