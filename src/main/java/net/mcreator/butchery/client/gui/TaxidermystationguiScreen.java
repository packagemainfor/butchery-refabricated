package net.mcreator.butchery.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import net.mcreator.butchery.world.inventory.TaxidermystationguiMenu;
import net.mcreator.butchery.init.ButcheryModScreens;

public class TaxidermystationguiScreen extends AbstractContainerScreen<TaxidermystationguiMenu> implements ButcheryModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;

	public TaxidermystationguiScreen(TaxidermystationguiMenu container, Inventory inventory, Component text) {
		super(container, inventory, text, 176, 166);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final Identifier texture = Identifier.parse("butchery:textures/screens/taxidermystationgui.png");

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
		this.extractTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/taxidermy_gui.png"), this.leftPos + 0, this.topPos + 0, 0, 0, 256, 256, 256, 256);
	}

	@Override
	public boolean keyPressed(net.minecraft.client.input.KeyEvent keyEvent) {
		if (keyEvent.key() == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(keyEvent);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		guiGraphics.text(this.font, Component.translatable("gui.butchery.taxidermystationgui.label_taxidermy_station"), 43, 1, -1, false);
	}

	@Override
	public void init() {
		super.init();
	}

	@Override
	public void removed() {
		super.removed();
		if (ButcheryModScreens.current == this) {
			ButcheryModScreens.current = null;
		}
	}
}
