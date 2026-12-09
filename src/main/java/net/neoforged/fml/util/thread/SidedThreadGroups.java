package net.neoforged.fml.util.thread;

public final class SidedThreadGroups {
	public static final ThreadGroup SERVER = new ThreadGroup("Server");
	public static final ThreadGroup CLIENT = new ThreadGroup("Client");

	private SidedThreadGroups() {
	}
}
