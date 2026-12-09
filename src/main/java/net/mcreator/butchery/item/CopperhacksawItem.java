package net.mcreator.butchery.item;

import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class CopperhacksawItem extends AxeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 125, 4f, 0, 10, TagKey.create(Registries.ITEM, Identifier.parse("butchery:copper_hacksaw_repair_items")));

	public CopperhacksawItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 2f, 0.5f, properties);
	}

	@Override
	public ItemStackTemplate getCraftingRemainder(ItemStack itemstack) {
		return ItemStackTemplate.fromNonEmptyStack(new ItemStack(this));
	}
}