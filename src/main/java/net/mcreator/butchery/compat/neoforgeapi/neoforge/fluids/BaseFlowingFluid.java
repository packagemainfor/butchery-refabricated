package net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids;

import java.util.function.Supplier;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;

/** Minimal stand-in for NeoForge's BaseFlowingFluid on top of vanilla FlowingFluid. */
public abstract class BaseFlowingFluid extends FlowingFluid {
	protected final Properties properties;

	protected BaseFlowingFluid(Properties properties) {
		super(net.minecraft.world.level.material.Fluid.Properties.of().explosionResistance(properties.explosionResistance));
		this.properties = properties;
	}

	@Override
	public net.minecraft.resources.ResourceKey<Item> getBucket() {
		return net.minecraft.core.registries.BuiltInRegistries.ITEM.getResourceKey(properties.bucket == null ? net.minecraft.world.item.Items.AIR : properties.bucket.get()).orElseThrow();
	}

	@Override
	protected boolean canConvertToSource(net.minecraft.server.level.ServerLevel level) {
		return false;
	}

	@Override
	protected void beforeDestroyingBlock(net.minecraft.world.level.LevelAccessor level, net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
	}

	@Override
	protected int getSlopeFindDistance(net.minecraft.world.level.LevelReader level) {
		return 4;
	}

	@Override
	protected int getDropOff(net.minecraft.world.level.LevelReader level) {
		return 1;
	}

	@Override
	public int getTickDelay(net.minecraft.world.level.LevelReader level) {
		return 5;
	}

	@Override
	protected float getExplosionResistance() {
		return properties.explosionResistance;
	}

	@Override
	protected boolean canBeReplacedWith(net.minecraft.world.level.material.FluidState state, net.minecraft.world.level.BlockGetter level, net.minecraft.core.BlockPos pos,
			net.minecraft.world.level.material.FluidState fluid, net.minecraft.core.Direction direction) {
		return direction == net.minecraft.core.Direction.DOWN && fluid.getType() != properties.source.get();
	}

	@Override
	protected net.minecraft.world.level.block.state.BlockState createLegacyBlock(net.minecraft.world.level.material.FluidState state) {
		if (properties.block == null) {
			return net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
		}
		return properties.block.get().defaultBlockState().setValue(net.minecraft.world.level.block.LiquidBlock.LEVEL, getLegacyLevel(state));
	}

	public static class Properties {
		private final Supplier<FluidType> fluidType;
		private final Supplier<? extends Fluid> source;
		private final Supplier<? extends Fluid> flowing;
		private Supplier<? extends Item> bucket;
		private Supplier<? extends Block> block;
		private float explosionResistance = 100f;

		public Properties(Supplier<FluidType> fluidType, Supplier<? extends Fluid> source, Supplier<? extends Fluid> flowing) {
			this.fluidType = fluidType;
			this.source = source;
			this.flowing = flowing;
		}

		public Properties bucket(Supplier<? extends Item> bucket) {
			this.bucket = bucket;
			return this;
		}

		public Properties block(Supplier<? extends Block> block) {
			this.block = block;
			return this;
		}

		public Properties explosionResistance(float resistance) {
			this.explosionResistance = resistance;
			return this;
		}
	}
}
