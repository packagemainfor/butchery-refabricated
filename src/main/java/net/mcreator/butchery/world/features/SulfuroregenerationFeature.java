package net.mcreator.butchery.world.features;

import java.util.List;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

import net.mcreator.butchery.procedures.SulfuroregenerationconditionProcedure;

public record SulfuroregenerationFeature(Config config) implements Feature {
	public static final MapCodec<SulfuroregenerationFeature> CODEC = Config.CODEC.xmap(SulfuroregenerationFeature::new, SulfuroregenerationFeature::config);

	@Override
	public MapCodec<? extends Feature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel world, ChunkGenerator generator, RandomSource random, BlockPos pos) {
		if (!SulfuroregenerationconditionProcedure.execute()) {
			return false;
		}
		List<BlockReplacement> replacements = config.targets().stream()
				.map(target -> new BlockReplacement(target.target(), target.state()))
				.toList();
		return new OreFeature(replacements, config.size(), config.discardChanceOnAirExposure())
				.place(world, generator, random, pos);
	}

	public record Target(RuleTest target, BlockState state) {
		public static final Codec<Target> CODEC = RecordCodecBuilder.create(instance -> instance.group(
				RuleTest.CODEC.fieldOf("target").forGetter(Target::target),
				BlockState.CODEC.fieldOf("state").forGetter(Target::state))
				.apply(instance, Target::new));
	}

	public record Config(int size, float discardChanceOnAirExposure, List<Target> targets) {
		public static final MapCodec<Config> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
				Codec.INT.fieldOf("size").forGetter(Config::size),
				Codec.FLOAT.fieldOf("discard_chance_on_air_exposure").forGetter(Config::discardChanceOnAirExposure),
				Target.CODEC.listOf().fieldOf("targets").forGetter(Config::targets))
				.apply(instance, Config::new));
	}
}
