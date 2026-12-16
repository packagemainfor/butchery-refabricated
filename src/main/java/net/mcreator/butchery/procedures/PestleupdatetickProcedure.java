package net.mcreator.butchery.procedures;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.mcreator.butchery.compat.ButcheryCompat;
import net.mcreator.butchery.compat.ButcheryData;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.IItemHandlerModifiable;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.IItemHandler;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.common.extensions.ILevelExtension;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.BlockPos;

import net.mcreator.butchery.init.ButcheryModItems;

public class PestleupdatetickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ButcheryModItems.HOOF.get() && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() == 0
				|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == Items.SLIME_BALL && itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() <= 63)) {
			if (!world.isClientSide()) {
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockEntity _blockEntity = world.getBlockEntity(_bp);
				BlockState _bs = world.getBlockState(_bp);
				if (_blockEntity != null) {
					ButcheryData.of(_blockEntity).putDouble("craftingTime", 150);
					ButcheryData.of(_blockEntity).putDouble("craftingProgress", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "craftingProgress") + 1));
				}
				if (world instanceof Level _level)
					_level.sendBlockUpdated(_bp, _bs, _bs, 3);
			}
			if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "craftingProgress") >= 150) {
				if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
					int _slotid = 0;
					ItemStack _stk = _itemHandlerModifiable.getStackInSlot(_slotid).copy();
					_stk.shrink(1);
					_itemHandlerModifiable.setStackInSlot(_slotid, _stk);
				}
				if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
					ItemStack _setstack = new ItemStack(Items.SLIME_BALL).copy();
					_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() + 1);
					_itemHandlerModifiable.setStackInSlot(1, _setstack);
				}
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						ButcheryData.of(_blockEntity).putDouble("craftingProgress", 0);
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
			}
		} else if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).is(TagKey.create(Registries.ITEM, Identifier.parse("butchery:crushable_bone"))) && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() == 0
				|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == Items.BONE_MEAL && itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() <= 63)) {
			if (!world.isClientSide()) {
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockEntity _blockEntity = world.getBlockEntity(_bp);
				BlockState _bs = world.getBlockState(_bp);
				if (_blockEntity != null) {
					ButcheryData.of(_blockEntity).putDouble("craftingTime", 150);
					ButcheryData.of(_blockEntity).putDouble("craftingProgress", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "craftingProgress") + 1));
				}
				if (world instanceof Level _level)
					_level.sendBlockUpdated(_bp, _bs, _bs, 3);
			}
			if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "craftingProgress") >= 150) {
				if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
					int _slotid = 0;
					ItemStack _stk = _itemHandlerModifiable.getStackInSlot(_slotid).copy();
					_stk.shrink(1);
					_itemHandlerModifiable.setStackInSlot(_slotid, _stk);
				}
				if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
					ItemStack _setstack = new ItemStack(Items.BONE_MEAL).copy();
					_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() + 3);
					_itemHandlerModifiable.setStackInSlot(1, _setstack);
				}
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						ButcheryData.of(_blockEntity).putDouble("craftingProgress", 0);
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
			}
		} else if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ButcheryModItems.WITHER_BONE.get() && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() == 0
				|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == ButcheryModItems.WITHER_BONE_MEAL.get() && itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() <= 63)) {
			if (!world.isClientSide()) {
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockEntity _blockEntity = world.getBlockEntity(_bp);
				BlockState _bs = world.getBlockState(_bp);
				if (_blockEntity != null) {
					ButcheryData.of(_blockEntity).putDouble("craftingTime", 150);
					ButcheryData.of(_blockEntity).putDouble("craftingProgress", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "craftingProgress") + 1));
				}
				if (world instanceof Level _level)
					_level.sendBlockUpdated(_bp, _bs, _bs, 3);
			}
			if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "craftingProgress") >= 150) {
				if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
					int _slotid = 0;
					ItemStack _stk = _itemHandlerModifiable.getStackInSlot(_slotid).copy();
					_stk.shrink(1);
					_itemHandlerModifiable.setStackInSlot(_slotid, _stk);
				}
				if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
					ItemStack _setstack = new ItemStack(ButcheryModItems.WITHER_BONE_MEAL.get()).copy();
					_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() + 2);
					_itemHandlerModifiable.setStackInSlot(1, _setstack);
				}
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						ButcheryData.of(_blockEntity).putDouble("craftingProgress", 0);
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
			}
		} else if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ButcheryModItems.ICEY_BONE.get() && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() == 0
				|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == ButcheryModItems.ICEY_BONE_MEAL.get() && itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() <= 63)) {
			if (!world.isClientSide()) {
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockEntity _blockEntity = world.getBlockEntity(_bp);
				BlockState _bs = world.getBlockState(_bp);
				if (_blockEntity != null) {
					ButcheryData.of(_blockEntity).putDouble("craftingTime", 150);
					ButcheryData.of(_blockEntity).putDouble("craftingProgress", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "craftingProgress") + 1));
				}
				if (world instanceof Level _level)
					_level.sendBlockUpdated(_bp, _bs, _bs, 3);
			}
			if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "craftingProgress") >= 150) {
				if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
					int _slotid = 0;
					ItemStack _stk = _itemHandlerModifiable.getStackInSlot(_slotid).copy();
					_stk.shrink(1);
					_itemHandlerModifiable.setStackInSlot(_slotid, _stk);
				}
				if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
					ItemStack _setstack = new ItemStack(ButcheryModItems.ICEY_BONE_MEAL.get()).copy();
					_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() + 3);
					_itemHandlerModifiable.setStackInSlot(1, _setstack);
				}
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						ButcheryData.of(_blockEntity).putDouble("craftingProgress", 0);
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
			}
		} else if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ButcheryModItems.SCULK_BONE.get() && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() == 0
				|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == ButcheryModItems.SCULKBONEMEAL.get() && itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() <= 63)) {
			if (!world.isClientSide()) {
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockEntity _blockEntity = world.getBlockEntity(_bp);
				BlockState _bs = world.getBlockState(_bp);
				if (_blockEntity != null) {
					ButcheryData.of(_blockEntity).putDouble("craftingTime", 150);
					ButcheryData.of(_blockEntity).putDouble("craftingProgress", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "craftingProgress") + 1));
				}
				if (world instanceof Level _level)
					_level.sendBlockUpdated(_bp, _bs, _bs, 3);
			}
			if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "craftingProgress") >= 150) {
				if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
					int _slotid = 0;
					ItemStack _stk = _itemHandlerModifiable.getStackInSlot(_slotid).copy();
					_stk.shrink(1);
					_itemHandlerModifiable.setStackInSlot(_slotid, _stk);
				}
				if (world instanceof LevelAccessor _ext && ButcheryCompat.getItemHandler(_ext, BlockPos.containing(x, y, z), null) instanceof IItemHandlerModifiable _itemHandlerModifiable) {
					ItemStack _setstack = new ItemStack(ButcheryModItems.SCULKBONEMEAL.get()).copy();
					_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() + 2);
					_itemHandlerModifiable.setStackInSlot(1, _setstack);
				}
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						ButcheryData.of(_blockEntity).putDouble("craftingProgress", 0);
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
			}
		} else {
			if (!world.isClientSide()) {
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockEntity _blockEntity = world.getBlockEntity(_bp);
				BlockState _bs = world.getBlockState(_bp);
				if (_blockEntity != null) {
					ButcheryData.of(_blockEntity).putDouble("craftingProgress", 0);
				}
				if (world instanceof Level _level)
					_level.sendBlockUpdated(_bp, _bs, _bs, 3);
			}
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

	private static double getBlockNBTNumber(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return ButcheryData.of(blockEntity).getDoubleOr(tag, 0);
		return -1;
	}
}