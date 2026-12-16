/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.butchery.init;



import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.network.ClientPacketDistributor;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.RegisterKeyMappingsEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.ClientTickEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;
import net.mcreator.butchery.compat.neoforgeapi.api.distmarker.Dist;

import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import net.mcreator.butchery.network.VindicatornosepressMessage;
import net.mcreator.butchery.network.PillagernosepressMessage;
import net.mcreator.butchery.network.EvokermaskpressMessage;

@EventBusSubscriber(Dist.CLIENT)
public class ButcheryModKeyMappings {
	public static final KeyMapping EVOKERMASKPRESS = new KeyMapping("key.butchery.evokermaskpress", com.mojang.blaze3d.platform.InputConstants.Type.KEYBOARD, com.mojang.blaze3d.platform.InputConstants.getKey("key.keyboard.c").getValue(), KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new EvokermaskpressMessage(0, 0));
				EvokermaskpressMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping PILLAGERNOSEPRESS = new KeyMapping("key.butchery.pillagernosepress", com.mojang.blaze3d.platform.InputConstants.Type.KEYBOARD, com.mojang.blaze3d.platform.InputConstants.getKey("key.keyboard.c").getValue(), KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new PillagernosepressMessage(0, 0));
				PillagernosepressMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping VINDICATORNOSEPRESS = new KeyMapping("key.butchery.vindicatornosepress", com.mojang.blaze3d.platform.InputConstants.Type.KEYBOARD, com.mojang.blaze3d.platform.InputConstants.getKey("key.keyboard.c").getValue(), KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new VindicatornosepressMessage(0, 0));
				VindicatornosepressMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.register(EVOKERMASKPRESS);
		event.register(PILLAGERNOSEPRESS);
		event.register(VINDICATORNOSEPRESS);
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class KeyEventListener {
		@SubscribeEvent
		public static void onClientTick(ClientTickEvent.Post event) {
			if (Minecraft.getInstance().gui.screen() == null) {
				EVOKERMASKPRESS.consumeClick();
				PILLAGERNOSEPRESS.consumeClick();
				VINDICATORNOSEPRESS.consumeClick();
			}
		}
	}
}