package net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class RegisterMenuScreensEvent extends Event {
	public RegisterMenuScreensEvent() {
	}

	public <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void register(MenuType<? extends M> type, MenuScreens.ScreenConstructor<M, U> constructor) {
		MenuScreens.register(type, constructor);
	}
}
