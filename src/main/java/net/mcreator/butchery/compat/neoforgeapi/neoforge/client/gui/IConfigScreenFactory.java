package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.gui;

import net.minecraft.client.gui.screens.Screen;
import net.mcreator.butchery.compat.neoforgeapi.fml.ModContainer;

@FunctionalInterface
public interface IConfigScreenFactory {
	Screen createScreen(ModContainer container, Screen parent);
}
