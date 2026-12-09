package net.neoforged.fml.event.lifecycle;

import net.neoforged.bus.api.Event;

public class FMLCommonSetupEvent extends Event {
	public FMLCommonSetupEvent() {
	}

	public <T extends Runnable> T enqueueWork(T task) {
		task.run();
		return task;
	}
}
