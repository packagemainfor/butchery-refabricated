package net.mcreator.butchery.compat.neoforgeapi.bus.api;

public interface ICancellableEvent {
	boolean isCanceled();

	void setCanceled(boolean canceled);
}
