package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public class EntityAttributeCreationEvent extends Event {
	private final Map<EntityType<?>, AttributeSupplier> attributes = new HashMap<>();

	public EntityAttributeCreationEvent() {
	}

	public void put(EntityType<?> type, AttributeSupplier supplier) {
		attributes.put(type, supplier);
	}

	public Map<EntityType<?>, AttributeSupplier> getAttributes() {
		return attributes;
	}
}
