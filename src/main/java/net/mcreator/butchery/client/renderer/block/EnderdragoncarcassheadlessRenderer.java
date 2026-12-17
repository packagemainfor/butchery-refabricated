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

import net.mcreator.butchery.init.ButcheryModBlockEntities;
import net.mcreator.butchery.client.model.Modelender_dragon_headless;
import net.mcreator.butchery.block.entity.EnderdragoncarcassheadlessBlockEntity;
import net.mcreator.butchery.block.EnderdragoncarcassheadlessBlock;

import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

@EventBusSubscriber(Dist.CLIENT)
public class EnderdragoncarcassheadlessRenderer implements BlockEntityRenderer<EnderdragoncarcassheadlessBlockEntity, EnderdragoncarcassheadlessRenderer.RenderState> {
	private final CustomHierarchicalModel model;
	private final Identifier texture;

	EnderdragoncarcassheadlessRenderer(BlockEntityRendererProvider.Context context) {
		this.model = new CustomHierarchicalModel(context.bakeLayer(Modelender_dragon_headless.LAYER_LOCATION));
		this.texture = Identifier.parse("butchery:textures/block/end_dragon.png");
	}

	private void updateRenderState(EnderdragoncarcassheadlessBlockEntity blockEntity, float partialTick, RenderState renderState) {
		int tickCount = (int) blockEntity.getLevel().getGameTime();
		renderState.living.ageInTicks = tickCount + partialTick;
	}

	@Override
	public RenderState createRenderState() {
		return new RenderState();
	}

	@Override
	public void extractRenderState(EnderdragoncarcassheadlessBlockEntity blockEntity, RenderState renderState, float partialTick, Vec3 cameraPos, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPos, breakProgress);
		renderState.blockState = blockEntity.getBlockState();
		updateRenderState(blockEntity, partialTick, renderState);
	}
	public void submit(RenderState renderState, PoseStack poseStack, SubmitNodeCollector renderer, CameraRenderState cameraState) {
		poseStack.pushPose();
		poseStack.scale(-1, -1, 1);
		poseStack.translate(-0.5, -0.5, 0.5);
		BlockState state = renderState.blockState;
		Direction facing = state.getValue(EnderdragoncarcassheadlessBlock.FACING);
		switch (facing) {
			case NORTH -> {
			}
			case EAST -> poseStack.mulPose(new org.joml.Matrix4f().rotation(Axis.YP.rotationDegrees(90)));
			case WEST -> poseStack.mulPose(new org.joml.Matrix4f().rotation(Axis.YP.rotationDegrees(-90)));
			case SOUTH -> poseStack.mulPose(new org.joml.Matrix4f().rotation(Axis.YP.rotationDegrees(180)));
		}
		poseStack.translate(0, -1, 0);
		model.setupBlockEntityAnim(renderState.living);
		renderer.submitModel(model, renderState.living, poseStack, RenderTypes.entityCutout(texture), renderState.lightCoords, OverlayTexture.NO_OVERLAY, 0);
		poseStack.popPose();
	}

	@SubscribeEvent
	public static void registerBlockEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(ButcheryModBlockEntities.ENDER_DRAGON_CARCASS_HEADLESS.get(), EnderdragoncarcassheadlessRenderer::new);
	}

	private static final class CustomHierarchicalModel extends Modelender_dragon_headless {
		public CustomHierarchicalModel(ModelPart root) {
			super(root);
		}

		public void setupBlockEntityAnim(LivingEntityRenderState state) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			super.setupAnim(state);
		}
	}

	public static class RenderState extends BlockEntityRenderState {
		final LivingEntityRenderState living = new LivingEntityRenderState();
		BlockState blockState;
	}
}