package net.mcreator.butchery.compat.neoforgeapi.fml.event.lifecycle;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class FMLCommonSetupEvent extends Event {
	public FMLCommonSetupEvent() {
	}

	public <T extends Runnable> T enqueueWork(T task) {
		task.run();
		return task;
	}
}
