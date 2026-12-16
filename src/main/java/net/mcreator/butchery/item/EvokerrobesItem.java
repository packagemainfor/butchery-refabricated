package net.mcreator.butchery.item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Holder;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import java.util.Map;

public abstract class EvokerrobesItem extends Item {
	public static ArmorMaterial ARMOR_MATERIAL = new ArmorMaterial(3, Map.of(ArmorType.BOOTS, 1, ArmorType.LEGGINGS, 2, ArmorType.CHESTPLATE, 3, ArmorType.HELMET, 1, ArmorType.BODY, 3), 15,
			Holder.direct(BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("item.armor.equip_leather"))), 0f, 0f, TagKey.create(Registries.ITEM, Identifier.parse("butchery:evoker_robes_repair_items")),
			ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.parse("butchery:evoker_robes")));

	private EvokerrobesItem(Item.Properties properties) {
		super(properties);
	}

	public static class Helmet extends EvokerrobesItem {
		public Helmet(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.HELMET));
		}
	}

	public static class Chestplate extends EvokerrobesItem {
		public Chestplate(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.CHESTPLATE));
		}
	}

	public static class Leggings extends EvokerrobesItem {
		public Leggings(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.LEGGINGS));
		}
	}

	public static class Boots extends EvokerrobesItem {
		public Boots(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.BOOTS));
		}
	}
}