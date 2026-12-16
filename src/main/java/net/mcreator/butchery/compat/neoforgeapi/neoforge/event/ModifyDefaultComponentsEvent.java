package net.mcreator.butchery.compat.neoforgeapi.neoforge.event;

import java.util.function.Consumer;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.item.Item;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class ModifyDefaultComponentsEvent extends Event {
	public ModifyDefaultComponentsEvent() {
	}

	public void modify(Item item, Consumer<DataComponentMap.Builder> consumer) {
		DataComponentMap.Builder builder = DataComponentMap.builder();
		consumer.accept(builder);
		// Applied by the port's item registration where needed.
		PendingComponentModifications.add(item, builder);
	}
}
