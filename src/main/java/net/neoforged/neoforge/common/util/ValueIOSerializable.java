package net.neoforged.neoforge.common.util;

import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public interface ValueIOSerializable {
	default void serialize(ValueOutput output) {
	}

	default void deserialize(ValueInput input) {
	}
}
