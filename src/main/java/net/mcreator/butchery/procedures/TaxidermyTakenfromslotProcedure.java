package net.mcreator.butchery.procedures;

import net.mcreator.butchery.compat.ButcheryCompat;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.IItemHandlerModifiable;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.IItemHandler;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.common.extensions.ILevelExtension;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;

public class TaxidermyTakenfromslotProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
			ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
			_setstack.setCount((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getCount() - 1);
			_itemHandlerModifiable.setStackInSlot(0, _setstack);
		}
		if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
			ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).copy();
			_setstack.setCount((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getCount() - 1);
			_itemHandlerModifiable.setStackInSlot(1, _setstack);
		}
		if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
			ItemStack _setstack = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).copy()).copy();
			_setstack.setCount((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).copy()).getCount() - 1);
			_itemHandlerModifiable.setStackInSlot(2, _setstack);
		}
	}

	private static ItemStack itemFromBlockInventory(LevelAccessor world, BlockPos pos, int slot) {
		if (world instanceof LevelAccessor ext) {
			IItemHandler itemHandler = ButcheryCompat.getItemHandler(ext, pos, null);
			if (itemHandler != null)
				return itemHandler.getStackInSlot(slot);
		}
		return ItemStack.EMPTY;
	}
}