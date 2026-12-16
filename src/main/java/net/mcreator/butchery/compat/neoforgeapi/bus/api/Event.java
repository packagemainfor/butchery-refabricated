package net.mcreator.butchery.compat.neoforgeapi.bus.api;

/** Fabric-side stand-in for NeoForge's event base class. */
public abstract class Event implements ICancellableEvent {
	private boolean canceled;

	@Override
	public boolean isCanceled() {
		return canceled;
	}

	@Override
	public void setCanceled(boolean canceled) {
		this.canceled = canceled;
	}
}
