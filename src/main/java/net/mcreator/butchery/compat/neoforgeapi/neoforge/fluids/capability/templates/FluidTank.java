package net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.capability.templates;

import java.util.function.Consumer;
import java.util.function.Predicate;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.FluidStack;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.capability.IFluidHandler;

public class FluidTank implements IFluidHandler {
	protected int capacity;
	protected FluidStack fluid;
	protected Predicate<FluidStack> validator;

	public FluidTank(int capacity) {
		this(capacity, stack -> true);
	}

	public FluidTank(int capacity, Predicate<FluidStack> validator) {
		this.capacity = capacity;
		this.validator = validator;
		this.fluid = FluidStack.EMPTY;
	}

	public FluidTank setCapacity(int capacity) {
		this.capacity = capacity;
		return this;
	}

	public FluidTank setValidator(Predicate<FluidStack> validator) {
		this.validator = validator;
		return this;
	}

	public FluidStack getFluid() {
		return fluid;
	}

	public int getFluidAmount() {
		return fluid.getAmount();
	}

	public int getCapacity() {
		return capacity;
	}

	public FluidTank setFluid(FluidStack stack) {
		this.fluid = stack;
		return this;
	}

	public boolean isFluidValid(FluidStack stack) {
		return validator == null || validator.test(stack);
	}

	@Override
	public int getTanks() {
		return 1;
	}

	@Override
	public FluidStack getFluidInTank(int tank) {
		return fluid;
	}

	@Override
	public int getTankCapacity(int tank) {
		return capacity;
	}

	@Override
	public boolean isFluidValid(int tank, FluidStack stack) {
		return isFluidValid(stack);
	}

	@Override
	public int fill(FluidStack resource, FluidAction action) {
		if (resource.isEmpty() || !isFluidValid(resource)) {
			return 0;
		}
		if (!fluid.isEmpty() && !FluidStack.isSameFluid(fluid, resource)) {
			return 0;
		}
		int filled = capacity - fluid.getAmount();
		if (resource.getAmount() < filled) {
			filled = resource.getAmount();
		}
		if (filled > 0 && action.execute()) {
			if (fluid.isEmpty()) {
				fluid = resource.copy();
			} else {
				fluid.grow(filled);
			}
			onContentsChanged();
		}
		return filled;
	}

	@Override
	public FluidStack drain(FluidStack resource, FluidAction action) {
		if (resource.isEmpty() || !FluidStack.isSameFluid(fluid, resource)) {
			return FluidStack.EMPTY;
		}
		return drain(resource.getAmount(), action);
	}

	@Override
	public FluidStack drain(int maxDrain, FluidAction action) {
		int drained = Math.min(maxDrain, fluid.getAmount());
		if (drained <= 0) {
			return FluidStack.EMPTY;
		}
		FluidStack result = fluid.copy();
		result.setAmount(drained);
		if (action.execute()) {
			fluid.shrink(drained);
			if (fluid.getAmount() <= 0) {
				fluid = FluidStack.EMPTY;
			}
			onContentsChanged();
		}
		return result;
	}

	protected void onContentsChanged() {
	}

	public void serialize(ValueOutput output) {
		Fluid current = fluid.getFluid();
		if (current == null) {
			current = Fluids.EMPTY;
		}
		output.putString("fluid", BuiltInRegistries.FLUID.getKey(current).toString());
		output.putInt("amount", fluid.getAmount());
	}

	public void deserialize(ValueInput input) {
		Identifier id = Identifier.tryParse(input.getStringOr("fluid", "minecraft:empty"));
		Fluid parsed = id == null ? Fluids.EMPTY : BuiltInRegistries.FLUID.getValue(id);
		int amount = input.getIntOr("amount", 0);
		fluid = parsed == null || parsed == Fluids.EMPTY || amount <= 0 ? FluidStack.EMPTY : new FluidStack(parsed, amount);
	}
}
