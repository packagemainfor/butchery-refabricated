package net.neoforged.fml.event.lifecycle;

import net.neoforged.bus.api.Event;

public class FMLConstructModEvent extends Event {
	public FMLConstructModEvent() {
	}

	public <T extends Runnable> T enqueueWork(T task) {
		task.run();
		return task;
	}
}
