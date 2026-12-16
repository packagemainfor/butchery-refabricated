package net.mcreator.butchery.compat.neoforgeapi.fml.event.lifecycle;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class FMLClientSetupEvent extends Event {
	public FMLClientSetupEvent() {
	}

	public <T extends Runnable> T enqueueWork(T task) {
		task.run();
		return task;
	}
}
