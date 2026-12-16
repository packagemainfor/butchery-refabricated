package net.mcreator.butchery.procedures;

import net.minecraft.core.registries.Registries;
import net.mcreator.butchery.compat.ButcheryCompat;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.ItemHandlerHelper;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.capability.IFluidHandler;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.FluidStack;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.common.extensions.ILevelExtension;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.butchery.init.ButcheryModBlocks;
import net.mcreator.butchery.ButcheryMod;

public class FillsaltbasinProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == ButcheryModBlocks.BASIN.get()) {
			if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.WATER_BUCKET) {
				if (getFluidTankLevel(world, BlockPos.containing(x, y, z), 1, null) == 0) {
					if (world instanceof LevelAccessor _ext) {
						IFluidHandler _fluidHandler = ButcheryCompat.getFluidHandler(_ext, BlockPos.containing(x, y, z), null);
						if (_fluidHandler != null)
							_fluidHandler.fill(new FluidStack(Fluids.WATER, 1000), IFluidHandler.FluidAction.EXECUTE);
					}
					{
						int _value = 1;
						BlockPos _pos = BlockPos.containing(x, y, z);
						BlockState _bs = world.getBlockState(_pos);
						if (_bs.getBlock().getStateDefinition().getProperty("blockstate") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
							world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
					}
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("item.bucket.empty")), SoundSource.NEUTRAL, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("item.bucket.empty")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
					if (entity instanceof LivingEntity _entity)
						_entity.swing(InteractionHand.MAIN_HAND, net.minecraft.world.item.component.SwingAnimation.DEFAULT, true);
					if (!(entity instanceof Player _plr ? _plr.getAbilities().instabuild : false)) {
						if (entity instanceof Player _player) {
							ItemStack _stktoremove = new ItemStack(Items.WATER_BUCKET);
							_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
						}
						ButcheryMod.queueServerWork(3, () -> {
							if (entity instanceof Player _player) {
								ItemStack _setstack = new ItemStack(Items.BUCKET).copy();
								_setstack.setCount(1);
								ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
							}
						});
					} else {
						ButcheryMod.queueServerWork(3, () -> {
							if (entity instanceof Player _player) {
								ItemStack _setstack = new ItemStack(Items.BUCKET).copy();
								_setstack.setCount(1);
								ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
							}
						});
					}
				} else if (getFluidTankLevel(world, BlockPos.containing(x, y, z), 1, null) > 10) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.sendSystemMessage(Component.literal("You need to wait for the water to evaporate before adding more.."));
				}
			} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == Items.WATER_BUCKET) {
				if (getFluidTankLevel(world, BlockPos.containing(x, y, z), 1, null) == 0) {
					if (world instanceof LevelAccessor _ext) {
						IFluidHandler _fluidHandler = ButcheryCompat.getFluidHandler(_ext, BlockPos.containing(x, y, z), null);
						if (_fluidHandler != null)
							_fluidHandler.fill(new FluidStack(Fluids.WATER, 1000), IFluidHandler.FluidAction.EXECUTE);
					}
					{
						int _value = 1;
						BlockPos _pos = BlockPos.containing(x, y, z);
						BlockState _bs = world.getBlockState(_pos);
						if (_bs.getBlock().getStateDefinition().getProperty("blockstate") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
							world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
					}
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("item.bucket.empty")), SoundSource.NEUTRAL, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("item.bucket.empty")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
					if (entity instanceof LivingEntity _entity)
						_entity.swing(InteractionHand.OFF_HAND, net.minecraft.world.item.component.SwingAnimation.DEFAULT, true);
					if (!(entity instanceof Player _plr ? _plr.getAbilities().instabuild : false)) {
						if (entity instanceof Player _player) {
							ItemStack _stktoremove = new ItemStack(Items.WATER_BUCKET);
							_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
						}
						ButcheryMod.queueServerWork(3, () -> {
							if (entity instanceof Player _player) {
								ItemStack _setstack = new ItemStack(Items.BUCKET).copy();
								_setstack.setCount(1);
								ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
							}
						});
					} else {
						ButcheryMod.queueServerWork(3, () -> {
							if (entity instanceof Player _player) {
								ItemStack _setstack = new ItemStack(Items.BUCKET).copy();
								_setstack.setCount(1);
								ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
							}
						});
					}
				} else if (getFluidTankLevel(world, BlockPos.containing(x, y, z), 1, null) > 10) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.sendSystemMessage(Component.literal("You need to wait for the water to evaporate before adding more.."));
				}
			}
		}
	}

	private static int getFluidTankLevel(LevelAccessor level, BlockPos pos, int tank, Direction direction) {
		if (level instanceof LevelAccessor levelExtension) {
			IFluidHandler fluidHandler = ButcheryCompat.getFluidHandler(levelExtension, pos, direction);
			if (fluidHandler != null)
				return fluidHandler.getFluidInTank(tank).getAmount();
		}
		return 0;
	}
}