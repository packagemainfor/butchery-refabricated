package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.gui;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.mcreator.butchery.compat.neoforgeapi.fml.ModContainer;

/** Minimal config screen; the port reads config from config/butchery.json. */
public class ConfigurationScreen extends Screen {
	private final Screen parent;

	public ConfigurationScreen(ModContainer container, Screen parent) {
		super(Component.literal("Butchery Configuration"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		addRenderableWidget(Button.builder(Component.literal("Done"), button -> this.minecraft.setScreenAndShow(parent)).bounds(this.width / 2 - 50, this.height - 30, 100, 20).build());
	}
}
