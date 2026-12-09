package net.mcreator.butchery.item;

import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class DiamondhacksawItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 1561, 5f, 0, 10, TagKey.create(Registries.ITEM, Identifier.parse("butchery:diamond_hacksaw_repair_items")));

	public DiamondhacksawItem(Item.Properties properties) {
		super(properties.axe(TOOL_MATERIAL, 2f, -3f));
	}

	@Override
	public ItemStackTemplate getCraftingRemainder(ItemStack itemstack) {
		return ItemStackTemplate.fromNonEmptyStack(new ItemStack(this));
	}
}