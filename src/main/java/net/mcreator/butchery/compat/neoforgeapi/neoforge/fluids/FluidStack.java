package net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids;

import net.minecraft.world.level.material.Fluid;

public class FluidStack {
	public static final FluidStack EMPTY = new FluidStack(null, 0);

	private final Fluid fluid;
	private int amount;

	public FluidStack(Fluid fluid, int amount) {
		this.fluid = fluid;
		this.amount = amount;
	}

	public Fluid getFluid() {
		return fluid;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public void grow(int amount) {
		this.amount += amount;
	}

	public void shrink(int amount) {
		this.amount -= amount;
	}

	public boolean isEmpty() {
		return fluid == null || amount <= 0;
	}

	public FluidStack copy() {
		return new FluidStack(fluid, amount);
	}

	public static boolean isSameFluid(FluidStack first, FluidStack second) {
		Fluid a = first == null ? null : first.getFluid();
		Fluid b = second == null ? null : second.getFluid();
		return a == b;
	}
}
