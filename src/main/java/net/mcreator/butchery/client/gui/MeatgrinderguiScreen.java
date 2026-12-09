package net.mcreator.butchery.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import net.mcreator.butchery.world.inventory.MeatgrinderguiMenu;
import net.mcreator.butchery.procedures.*;
import net.mcreator.butchery.init.ButcheryModScreens;

public class MeatgrinderguiScreen extends AbstractContainerScreen<MeatgrinderguiMenu> implements ButcheryModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;

	public MeatgrinderguiScreen(MeatgrinderguiMenu container, Inventory inventory, Component text) {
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

	private static final Identifier texture = Identifier.parse("butchery:textures/screens/meatgrindergui.png");

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
		this.extractTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_gui.png"), this.leftPos + 0, this.topPos + 0, 0, 0, 256, 256, 256, 256);
		if (Meatgrinderprogressdisplay0Procedure.execute(world, x, y, z)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_0.png"), this.leftPos + 67, this.topPos + 42, 0, 0, 37, 27, 37, 27);
		}
		if (Meatgrinderprogressdisplay1Procedure.execute(world, x, y, z)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_1.png"), this.leftPos + 67, this.topPos + 42, 0, 0, 37, 27, 37, 27);
		}
		if (Meatgrinderprogressdisplay2Procedure.execute(world, x, y, z)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_2.png"), this.leftPos + 67, this.topPos + 42, 0, 0, 37, 27, 37, 27);
		}
		if (Meatgrinderprogressdisplay3Procedure.execute(world, x, y, z)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_3.png"), this.leftPos + 67, this.topPos + 42, 0, 0, 37, 27, 37, 27);
		}
		if (Meatgrinderprogressdisplay4Procedure.execute(world, x, y, z)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_4.png"), this.leftPos + 67, this.topPos + 42, 0, 0, 37, 27, 37, 27);
		}
		if (Meatgrinderprogressdisplay5Procedure.execute(world, x, y, z)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_5.png"), this.leftPos + 67, this.topPos + 42, 0, 0, 37, 27, 37, 27);
		}
		if (Meatgrinderprogressdisplay6Procedure.execute(world, x, y, z)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_6.png"), this.leftPos + 67, this.topPos + 42, 0, 0, 37, 27, 37, 27);
		}
		if (Meatgrinderprogressdisplay7Procedure.execute(world, x, y, z)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_7.png"), this.leftPos + 67, this.topPos + 42, 0, 0, 37, 27, 37, 27);
		}
		if (Meatgrinderprogressdisplay8Procedure.execute(world, x, y, z)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_8.png"), this.leftPos + 67, this.topPos + 42, 0, 0, 37, 27, 37, 27);
		}
		if (Meatgrinderprogressdisplay9Procedure.execute(world, x, y, z)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_9.png"), this.leftPos + 67, this.topPos + 42, 0, 0, 37, 27, 37, 27);
		}
		if (MEATGRINDERPROGRESSDEFAULTProcedure.execute(world, x, y, z)) {
			guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Identifier.parse("butchery:textures/screens/meat_grinder_0.png"), this.leftPos + 67, this.topPos + 42, 0, 0, 37, 27, 37, 27);
		}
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
		guiGraphics.text(this.font, Component.translatable("gui.butchery.meatgrindergui.label_meat_grinder"), 57, 4, -12829636, false);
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
