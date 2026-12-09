package net.mcreator.butchery.compat;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;

/**
 * Replacement for the removed getPersistentData() API. Backed by Fabric data
 * attachments so values survive world saves for entities and block entities.
 */
public final class ButcheryData {
	public static final AttachmentType<CompoundTag> DATA = AttachmentRegistry.createPersistent(
			Identifier.fromNamespaceAndPath("butchery", "persistent_data"), CompoundTag.CODEC);

	private ButcheryData() {
	}

	public static void init() {
		// Forces attachment registration during mod initialization.
	}

	public static CompoundTag of(Entity entity) {
		return entity.getAttachedOrCreate(DATA, CompoundTag::new);
	}

	public static CompoundTag of(BlockEntity blockEntity) {
		return blockEntity.getAttachedOrCreate(DATA, CompoundTag::new);
	}
}
