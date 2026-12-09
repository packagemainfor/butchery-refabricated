package net.mcreator.butchery.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import net.mcreator.butchery.world.inventory.FreezerinventoryMenu;
import net.mcreator.butchery.init.ButcheryModScreens;

public class FreezerinventoryScreen extends AbstractContainerScreen<FreezerinventoryMenu> implements ButcheryModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;

	public FreezerinventoryScreen(FreezerinventoryMenu container, Inventory inventory, Component text) {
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

	private static final Identifier texture = Identifier.parse("butchery:textures/screens/freezerinventory.png");

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
		this.extractTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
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
		guiGraphics.text(this.font, Component.translatable("gui.butchery.freezerinventory.label_butchers_display"), 6, 5, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.butchery.freezerinventory.label_inventory"), 7, 73, -12829636, false);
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
