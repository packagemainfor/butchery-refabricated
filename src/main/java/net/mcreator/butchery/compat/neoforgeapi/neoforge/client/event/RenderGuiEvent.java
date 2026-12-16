package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public abstract class RenderGuiEvent extends Event {
	private final GuiGraphicsExtractor guiGraphics;

	protected RenderGuiEvent(GuiGraphicsExtractor guiGraphics) {
		this.guiGraphics = guiGraphics;
	}

	public GuiGraphicsExtractor getGuiGraphics() {
		return guiGraphics;
	}

	public static class Pre extends RenderGuiEvent {
		public Pre(GuiGraphicsExtractor guiGraphics) {
			super(guiGraphics);
		}
	}

	public static class Post extends RenderGuiEvent {
		public Post(GuiGraphicsExtractor guiGraphics) {
			super(guiGraphics);
		}
	}
}
