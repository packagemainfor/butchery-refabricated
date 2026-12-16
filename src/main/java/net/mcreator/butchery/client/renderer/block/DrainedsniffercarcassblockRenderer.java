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
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.animation.KeyframeAnimation;

import net.mcreator.butchery.procedures.*;
import net.mcreator.butchery.init.ButcheryModBlockEntities;
import net.mcreator.butchery.client.model.animations.*;
import net.mcreator.butchery.client.model.Modelsniffer_carcass;
import net.mcreator.butchery.block.entity.DrainedsniffercarcassblockBlockEntity;
import net.mcreator.butchery.block.DrainedsniffercarcassblockBlock;

import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

@EventBusSubscriber(Dist.CLIENT)
public class DrainedsniffercarcassblockRenderer implements BlockEntityRenderer<DrainedsniffercarcassblockBlockEntity, DrainedsniffercarcassblockRenderer.RenderState> {
	private final CustomHierarchicalModel model;
	private final Identifier texture;

	DrainedsniffercarcassblockRenderer(BlockEntityRendererProvider.Context context) {
		this.model = new CustomHierarchicalModel(context.bakeLayer(Modelsniffer_carcass.LAYER_LOCATION));
		this.texture = Identifier.parse("butchery:textures/block/sniffer.png");
	}

	private void updateRenderState(DrainedsniffercarcassblockBlockEntity blockEntity, float partialTick, RenderState renderState) {
		int tickCount = (int) blockEntity.getLevel().getGameTime();
		renderState.living.ageInTicks = tickCount + partialTick;
		blockEntity.animationState0.animateWhen(Snifferanimationcondition1Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState1.animateWhen(Snifferanimationcondition2Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState2.animateWhen(Snifferanimationcondition3Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState3.animateWhen(Snifferanimationcondition4Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState4.animateWhen(Snifferanimationcondition5Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState5.animateWhen(Snifferanimationcondition6Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState6.animateWhen(Snifferanimationcondition7Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState7.animateWhen(Snifferanimationcondition8Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState8.animateWhen(Snifferanimationcondition9Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
		blockEntity.animationState9.animateWhen(Snifferanimationcondition10Procedure.execute(blockEntity.getLevel(), blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ()), tickCount);
	}

	@Override
	public RenderState createRenderState() {
		return new RenderState();
	}

	@Override
	public void extractRenderState(DrainedsniffercarcassblockBlockEntity blockEntity, RenderState renderState, float partialTick, Vec3 cameraPos, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPos, breakProgress);
		renderState.blockState = blockEntity.getBlockState();
		updateRenderState(blockEntity, partialTick, renderState);
	}
	public void submit(RenderState renderState, PoseStack poseStack, SubmitNodeCollector renderer, CameraRenderState cameraState) {
		poseStack.pushPose();
		poseStack.scale(-1, -1, 1);
		poseStack.translate(-0.5, -0.5, 0.5);
		BlockState state = renderState.blockState;
		Direction facing = state.getValue(DrainedsniffercarcassblockBlock.FACING);
		switch (facing) {
			case NORTH -> {
			}
			case EAST -> poseStack.mulPose(new org.joml.Matrix4f().rotation(Axis.YP.rotationDegrees(90)));
			case WEST -> poseStack.mulPose(new org.joml.Matrix4f().rotation(Axis.YP.rotationDegrees(-90)));
			case SOUTH -> poseStack.mulPose(new org.joml.Matrix4f().rotation(Axis.YP.rotationDegrees(180)));
		}
		poseStack.translate(0, -1, 0);
		model.setupBlockEntityAnim(null, renderState.living);
		renderer.submitModel(model, renderState.living, poseStack, RenderTypes.entityCutout(texture), renderState.lightCoords, 0, -1);
		poseStack.popPose();
	}

	@SubscribeEvent
	public static void registerBlockEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(ButcheryModBlockEntities.DRAINED_SNIFFER_CARCASS_BLOCK.get(), DrainedsniffercarcassblockRenderer::new);
	}

	private static final class CustomHierarchicalModel extends Modelsniffer_carcass {
		private final KeyframeAnimation keyframeAnimation0;
		private final KeyframeAnimation keyframeAnimation1;
		private final KeyframeAnimation keyframeAnimation2;
		private final KeyframeAnimation keyframeAnimation3;
		private final KeyframeAnimation keyframeAnimation4;
		private final KeyframeAnimation keyframeAnimation5;
		private final KeyframeAnimation keyframeAnimation6;
		private final KeyframeAnimation keyframeAnimation7;
		private final KeyframeAnimation keyframeAnimation8;
		private final KeyframeAnimation keyframeAnimation9;

		public CustomHierarchicalModel(ModelPart root) {
			super(root);
			this.keyframeAnimation0 = sniffer_idleAnimation.idle.bake(root);
			this.keyframeAnimation1 = sniffer_headlessAnimation.headless.bake(root);
			this.keyframeAnimation2 = sniffer_skinnedAnimation.skinned.bake(root);
			this.keyframeAnimation3 = sniffer_cut_1Animation.cut_1.bake(root);
			this.keyframeAnimation4 = sniffer_cut_2Animation.cut_2.bake(root);
			this.keyframeAnimation5 = hanging_sniffer_anim_idleAnimation.idle.bake(root);
			this.keyframeAnimation6 = hanging_sniffer_anim_headlessAnimation.headless.bake(root);
			this.keyframeAnimation7 = hanging_sniffer_anim_skinnedAnimation.skinned.bake(root);
			this.keyframeAnimation8 = hanging_sniffer_anim_cut_1Animation.cut_1.bake(root);
			this.keyframeAnimation9 = hanging_sniffer_anim_cut_2Animation.cut_2.bake(root);
		}

		public void setupBlockEntityAnim(DrainedsniffercarcassblockBlockEntity blockEntity, LivingEntityRenderState state) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			this.keyframeAnimation0.apply(blockEntity.animationState0, state.ageInTicks, 1f);
			this.keyframeAnimation1.apply(blockEntity.animationState1, state.ageInTicks, 1f);
			this.keyframeAnimation2.apply(blockEntity.animationState2, state.ageInTicks, 1f);
			this.keyframeAnimation3.apply(blockEntity.animationState3, state.ageInTicks, 1f);
			this.keyframeAnimation4.apply(blockEntity.animationState4, state.ageInTicks, 1f);
			this.keyframeAnimation5.apply(blockEntity.animationState5, state.ageInTicks, 1f);
			this.keyframeAnimation6.apply(blockEntity.animationState6, state.ageInTicks, 1f);
			this.keyframeAnimation7.apply(blockEntity.animationState7, state.ageInTicks, 1f);
			this.keyframeAnimation8.apply(blockEntity.animationState8, state.ageInTicks, 1f);
			this.keyframeAnimation9.apply(blockEntity.animationState9, state.ageInTicks, 1f);
			super.setupAnim(state);
		}
	}

	public static class RenderState extends BlockEntityRenderState {
		final LivingEntityRenderState living = new LivingEntityRenderState();
		BlockState blockState;
	}
}