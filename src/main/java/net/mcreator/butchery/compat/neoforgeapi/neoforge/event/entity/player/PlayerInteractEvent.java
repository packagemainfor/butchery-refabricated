package net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

public abstract class PlayerInteractEvent extends Event {
	private final Player entity;
	private final InteractionHand hand;
	private final BlockPos pos;
	private final Level level;
	private InteractionResult cancellationResult = InteractionResult.PASS;

	protected PlayerInteractEvent(Player entity, InteractionHand hand, BlockPos pos, Level level) {
		this.entity = entity;
		this.hand = hand;
		this.pos = pos;
		this.level = level;
	}

	public Player getEntity() {
		return entity;
	}

	public InteractionHand getHand() {
		return hand;
	}

	public BlockPos getPos() {
		return pos;
	}

	public Level getLevel() {
		return level;
	}

	public ItemStack getItemStack() {
		return entity.getItemInHand(hand);
	}

	public InteractionResult getCancellationResult() {
		return cancellationResult;
	}

	public void setCancellationResult(InteractionResult result) {
		this.cancellationResult = result;
	}

	public static class RightClickBlock extends PlayerInteractEvent {
		private final Direction face;
		private final Vec3 hitVec;
		private final BlockHitResult hitResult;

		public RightClickBlock(Player player, InteractionHand hand, BlockPos pos, BlockHitResult hitResult) {
			super(player, hand, pos, player.level());
			this.face = hitResult.getDirection();
			this.hitVec = hitResult.getLocation();
			this.hitResult = hitResult;
		}

		public Direction getFace() {
			return face;
		}

		public Vec3 getHitVec() {
			return hitVec;
		}

		public BlockHitResult getHitResult() {
			return hitResult;
		}
	}

	public static class RightClickItem extends PlayerInteractEvent {
		public RightClickItem(Player player, InteractionHand hand) {
			super(player, hand, player.blockPosition(), player.level());
		}
	}

	public static class RightClickEntity extends PlayerInteractEvent {
		private final net.minecraft.world.entity.Entity target;

		public RightClickEntity(Player player, InteractionHand hand, net.minecraft.world.entity.Entity target) {
			super(player, hand, target.blockPosition(), player.level());
			this.target = target;
		}

		public net.minecraft.world.entity.Entity getTarget() {
			return target;
		}
	}

	public static class LeftClickBlock extends PlayerInteractEvent {
		private final Direction face;

		public LeftClickBlock(Player player, InteractionHand hand, BlockPos pos, Direction face) {
			super(player, hand, pos, player.level());
			this.face = face;
		}

		public Direction getFace() {
			return face;
		}
	}

	public static class LeftClickEmpty extends PlayerInteractEvent {
		public LeftClickEmpty(Player player) {
			super(player, InteractionHand.MAIN_HAND, player.blockPosition(), player.level());
		}
	}
}
