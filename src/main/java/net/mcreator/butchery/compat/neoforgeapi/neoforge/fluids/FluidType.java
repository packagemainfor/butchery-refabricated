package net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids;

import net.minecraft.sounds.SoundEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.common.SoundActions;

public class FluidType {
	protected FluidType(Properties properties) {
	}

	public static class Properties {
		private Properties() {
		}

		public static Properties create() {
			return new Properties();
		}

		public Properties fallDistanceModifier(float value) {
			return this;
		}

		public Properties canExtinguish(boolean value) {
			return this;
		}

		public Properties supportsBoating(boolean value) {
			return this;
		}

		public Properties canHydrate(boolean value) {
			return this;
		}

		public Properties motionScale(double value) {
			return this;
		}

		public Properties density(int value) {
			return this;
		}

		public Properties viscosity(int value) {
			return this;
		}

		public Properties sound(SoundActions action, SoundEvent sound) {
			return this;
		}
	}
}
