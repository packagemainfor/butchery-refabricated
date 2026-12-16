package net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.capability.wrappers;

import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.FluidStack;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.capability.IFluidHandler;

public class FluidBucketWrapper implements IFluidHandler {
	private final ItemStack bucket;

	public FluidBucketWrapper(ItemStack bucket) {
		this.bucket = bucket;
	}

	private Fluid fluid() {
		if (bucket.getItem() instanceof BucketItem item) {
			return item.getContent();
		}
		return bucket.getItem() == Items.BUCKET ? Fluids.EMPTY : Fluids.EMPTY;
	}

	@Override
	public int getTanks() {
		return 1;
	}

	@Override
	public FluidStack getFluidInTank(int tank) {
		Fluid fluid = fluid();
		return fluid == Fluids.EMPTY ? FluidStack.EMPTY : new FluidStack(fluid, 1000);
	}

	@Override
	public int getTankCapacity(int tank) {
		return 1000;
	}

	@Override
	public boolean isFluidValid(int tank, FluidStack stack) {
		return bucket.getItem() == Items.BUCKET;
	}

	@Override
	public int fill(FluidStack resource, FluidAction action) {
		if (bucket.getItem() != Items.BUCKET || resource.isEmpty()) {
			return 0;
		}
		return Math.min(resource.getAmount(), 1000);
	}

	@Override
	public FluidStack drain(FluidStack resource, FluidAction action) {
		FluidStack contained = getFluidInTank(0);
		if (contained.isEmpty() || !FluidStack.isSameFluid(contained, resource)) {
			return FluidStack.EMPTY;
		}
		return drain(resource.getAmount(), action);
	}

	@Override
	public FluidStack drain(int maxDrain, FluidAction action) {
		FluidStack contained = getFluidInTank(0);
		if (contained.isEmpty()) {
			return FluidStack.EMPTY;
		}
		return new FluidStack(contained.getFluid(), Math.min(maxDrain, contained.getAmount()));
	}
}
