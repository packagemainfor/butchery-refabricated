package net.mcreator.butchery.compat.neoforgeapi.neoforge.attachment;

import java.util.function.Supplier;

public class AttachmentType<T> {
	private final Supplier<T> defaultValue;

	private AttachmentType(Supplier<T> defaultValue) {
		this.defaultValue = defaultValue;
	}

	public T getDefaultValue() {
		return defaultValue.get();
	}

	public static <T> Builder<T> serializable(Supplier<T> defaultValue) {
		return new Builder<>(defaultValue);
	}

	public static class Builder<T> {
		private final Supplier<T> defaultValue;

		private Builder(Supplier<T> defaultValue) {
			this.defaultValue = defaultValue;
		}

		public AttachmentType<T> build() {
			return new AttachmentType<>(defaultValue);
		}
	}
}
