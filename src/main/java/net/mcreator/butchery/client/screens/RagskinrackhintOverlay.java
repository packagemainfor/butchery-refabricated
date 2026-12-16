package net.mcreator.butchery.client.screens;

import org.checkerframework.checker.units.qual.h;

import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.RenderGuiEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.EventPriority;
import net.mcreator.butchery.compat.neoforgeapi.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.Minecraft;

import net.mcreator.butchery.procedures.WaterhintoverlayProcedure;
import net.mcreator.butchery.procedures.RagskinrackhintoverlayProcedure;

@EventBusSubscriber(Dist.CLIENT)
public class RagskinrackhintOverlay {
	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void eventHandler(RenderGuiEvent.Pre event) {
		int w = event.getGuiGraphics().guiWidth();
		int h = event.getGuiGraphics().guiHeight();
		Level world = null;
		double x = 0;
		double y = 0;
		double z = 0;
		Player entity = Minecraft.getInstance().player;
		if (entity != null) {
			world = entity.level();
			x = entity.getX();
			y = entity.getY();
			z = entity.getZ();
		}
		if (WaterhintoverlayProcedure.execute(world, entity)) {
			if (RagskinrackhintoverlayProcedure.execute(world, entity)) {
				event.getGuiGraphics().blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/rag_overlay.png"), w / 2 + -480, h / 2 + -238, 0, 0, 960, 540, 960, 540);
			}
		}
	}
}