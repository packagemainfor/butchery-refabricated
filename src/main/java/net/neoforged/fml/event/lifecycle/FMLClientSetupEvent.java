package net.neoforged.fml.event.lifecycle;

import net.neoforged.bus.api.Event;

public class FMLClientSetupEvent extends Event {
	public FMLClientSetupEvent() {
	}

	public <T extends Runnable> T enqueueWork(T task) {
		task.run();
		return task;
	}
}
