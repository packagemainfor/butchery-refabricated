package net.mcreator.butchery.procedures;

import net.mcreator.butchery.compat.ButcheryData;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class MEATGRINDERPROGRESSDEFAULTProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		double craftingTime = 0;
		if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "craftingProgress") == 0) {
			return true;
		}
		return false;
	}

	private static double getBlockNBTNumber(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return ButcheryData.of(blockEntity).getDoubleOr(tag, 0);
		return -1;
	}
}