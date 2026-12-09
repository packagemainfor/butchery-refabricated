package net.mcreator.butchery.world.features;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.DiskFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

import net.mcreator.butchery.procedures.SaltdiscgenerationconditionProcedure;

public record SaltdiscgenerationFeature(Config config) implements Feature {
	public static final MapCodec<SaltdiscgenerationFeature> CODEC = Config.CODEC.xmap(SaltdiscgenerationFeature::new, SaltdiscgenerationFeature::config);

	@Override
	public MapCodec<? extends Feature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel world, ChunkGenerator generator, RandomSource random, BlockPos pos) {
		if (!SaltdiscgenerationconditionProcedure.execute()) {
			return false;
		}
		return new DiskFeature(net.minecraft.core.Holder.direct(config.stateProvider()), config.target(), ConstantInt.of(config.radius()), config.halfHeight())
				.place(world, generator, random, pos);
	}

	public record Config(int radius, int halfHeight, BlockPredicate target, BlockStateProvider stateProvider) {
		public static final MapCodec<Config> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
				Codec.INT.fieldOf("radius").forGetter(Config::radius),
				Codec.INT.fieldOf("half_height").forGetter(Config::halfHeight),
				BlockPredicate.CODEC.fieldOf("target").forGetter(Config::target),
				BlockStateProvider.TYPED_CODEC.fieldOf("state_provider").forGetter(Config::stateProvider))
				.apply(instance, Config::new));
	}
}
