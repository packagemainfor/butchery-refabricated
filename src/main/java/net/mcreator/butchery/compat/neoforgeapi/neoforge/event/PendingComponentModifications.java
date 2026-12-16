package net.mcreator.butchery.compat.neoforgeapi.neoforge.event;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.item.Item;

/** Collects default component changes so item registration can apply them. */
public final class PendingComponentModifications {
	private static final Map<Item, List<DataComponentMap.Builder>> MODIFICATIONS = new HashMap<>();

	private PendingComponentModifications() {
	}

	public static void add(Item item, DataComponentMap.Builder builder) {
		MODIFICATIONS.computeIfAbsent(item, key -> new ArrayList<>()).add(builder);
	}

	public static DataComponentMap apply(Item item, DataComponentMap base) {
		List<DataComponentMap.Builder> builders = MODIFICATIONS.get(item);
		if (builders == null) {
			return base;
		}
		DataComponentMap.Builder merged = DataComponentMap.builder().addAll(base);
		for (DataComponentMap.Builder builder : builders) {
			merged.addAll(builder.build());
		}
		return merged.build();
	}
}
