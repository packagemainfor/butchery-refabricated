package net.mcreator.butchery.compat;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;

/** Fabric replacement for the neoforge:add_table loot modifiers. */
public final class ButcheryLoot {
	private ButcheryLoot() {
	}

	public static void register() {
		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			if (!source.isBuiltin()) {
				return;
			}
			if (key.identifier().equals(Identifier.parse("minecraft:chests/end_city_treasure"))) {
				addTable(tableBuilder, "blocks/end_dragon_smithing_template", registries);
			}
			if (key.identifier().equals(Identifier.parse("minecraft:chests/ancient_city"))) {
				addTable(tableBuilder, "wardensmithingtemplate", registries);
			}
		});
	}

	private static void addTable(LootTable.Builder tableBuilder, String name, net.minecraft.core.HolderLookup.Provider registries) {
		tableBuilder.pool(LootPool.lootPool().add(NestedLootTable.lootTableReference(
				registries.lookupOrThrow(Registries.LOOT_TABLE).getOrThrow(ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath("butchery", name))))).build());
	}
}
