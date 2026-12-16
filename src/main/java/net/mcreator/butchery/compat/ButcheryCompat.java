package net.mcreator.butchery.compat;

import net.mcreator.butchery.compat.ButcheryCompat;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.capabilities.Capabilities;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.capabilities.CapabilityRegistry;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.capability.IFluidHandler;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.IItemHandler;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.wrapper.InvWrapper;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.wrapper.SidedInvWrapper;

/** Bridges NeoForge capability lookups onto vanilla containers and the mod's fluid tanks. */
public final class ButcheryCompat {
	private static final Map<Class<?>, Method> FLUID_TANK_METHODS = new ConcurrentHashMap<>();

	private ButcheryCompat() {
	}

	public static IItemHandler getItemHandler(LevelAccessor level, BlockPos pos, Direction side) {
		if (level == null) {
			return null;
		}
		BlockEntity blockEntity = level.getBlockEntity(pos);
		if (blockEntity == null) {
			return null;
		}
		IItemHandler registered = CapabilityRegistry.getBlockEntityCapability(Capabilities.ItemHandler.BLOCK, blockEntity, side);
		if (registered != null) {
			return registered;
		}
		if (blockEntity instanceof WorldlyContainer worldly) {
			return new SidedInvWrapper(worldly, side);
		}
		if (blockEntity instanceof Container container) {
			return new InvWrapper(container);
		}
		return null;
	}

	public static IItemHandler getItemHandler(Entity entity) {
		return getItemHandler(entity, null);
	}

	public static IItemHandler getItemHandler(Entity entity, Direction side) {
		if (entity instanceof Player player) {
			return new InvWrapper(player.getInventory());
		}
		if (entity instanceof Container container) {
			return new InvWrapper(container);
		}
		return null;
	}

	public static IItemHandler getItemHandler(ItemStack stack) {
		return CapabilityRegistry.getItemCapability(Capabilities.ItemHandler.ITEM, stack, null);
	}

	public static IItemHandler getItemHandler(BlockEntity blockEntity) {
		IItemHandler registered = CapabilityRegistry.getBlockEntityCapability(Capabilities.ItemHandler.BLOCK, blockEntity, null);
		if (registered != null) {
			return registered;
		}
		if (blockEntity instanceof WorldlyContainer worldly) {
			return new SidedInvWrapper(worldly, null);
		}
		if (blockEntity instanceof Container container) {
			return new InvWrapper(container);
		}
		return null;
	}

	public static IFluidHandler getFluidHandler(LevelAccessor level, BlockPos pos, Direction side) {
		if (level == null) {
			return null;
		}
		BlockEntity blockEntity = level.getBlockEntity(pos);
		if (blockEntity == null) {
			return null;
		}
		IFluidHandler registered = CapabilityRegistry.getBlockEntityCapability(Capabilities.FluidHandler.BLOCK, blockEntity, side);
		if (registered != null) {
			return registered;
		}
		return findFluidTank(blockEntity);
	}

	public static boolean isRaining(LevelAccessor level) {
		return level instanceof Level value && ButcheryCompat.isRaining(value);
	}

	public static IFluidHandler getFluidHandler(ItemStack stack) {
		return CapabilityRegistry.getItemCapability(Capabilities.FluidHandler.ITEM, stack, null);
	}

	private static IFluidHandler findFluidTank(BlockEntity blockEntity) {
		Method method = FLUID_TANK_METHODS.computeIfAbsent(blockEntity.getClass(), type -> {
			try {
				return type.getMethod("getFluidTank");
			} catch (NoSuchMethodException e) {
				return null;
			}
		});
		if (method == null) {
			return null;
		}
		try {
			Object tank = method.invoke(blockEntity);
			return tank instanceof IFluidHandler handler ? handler : null;
		} catch (ReflectiveOperationException e) {
			return null;
		}
	}
}
