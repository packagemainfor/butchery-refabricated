package net.mcreator.butchery.compat.neoforgeapi.neoforge.capabilities;

import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.IItemHandler;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.capability.IFluidHandler;

public final class Capabilities {
	private Capabilities() {
	}

	public static final class ItemHandler {
		public static final Capability<IItemHandler> BLOCK = new Capability<>("item_handler_block");
		public static final Capability<IItemHandler> ENTITY = new Capability<>("item_handler_entity");
		public static final Capability<IItemHandler> ITEM = new Capability<>("item_handler_item");

		private ItemHandler() {
		}
	}

	public static final class FluidHandler {
		public static final Capability<IFluidHandler> BLOCK = new Capability<>("fluid_handler_block");
		public static final Capability<IFluidHandler> ITEM = new Capability<>("fluid_handler_item");

		private FluidHandler() {
		}
	}

	public static final class Capability<T> {
		private final String name;

		Capability(String name) {
			this.name = name;
		}

		public String name() {
			return name;
		}
	}
}
