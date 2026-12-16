package net.mcreator.butchery.compat.neoforgeapi.fml.event.lifecycle;

import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class FMLConstructModEvent extends Event {
	public FMLConstructModEvent() {
	}

	public <T extends Runnable> T enqueueWork(T task) {
		task.run();
		return task;
	}
}
