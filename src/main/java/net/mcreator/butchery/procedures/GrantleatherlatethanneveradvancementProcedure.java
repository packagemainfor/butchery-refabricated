package net.mcreator.butchery.procedures;

import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import javax.annotation.Nullable;

@EventBusSubscriber
public class GrantleatherlatethanneveradvancementProcedure {
	@SubscribeEvent
	public static void onPickup(ItemEntityPickupEvent.Pre event) {
		execute(event, event.getPlayer(), event.getItemEntity().getItem());
	}

	public static void execute(Entity entity, ItemStack itemstack) {
		execute(null, entity, itemstack);
	}

	private static void execute(@Nullable Event event, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (entity instanceof Player) {
			if (itemstack.getItem() == Items.LEATHER) {
				if ((entity instanceof ServerPlayer _plr3 && _plr3.level() instanceof ServerLevel _serverLevel3
						&& _plr3.getAdvancements().getOrStartProgress(_serverLevel3.getServer().getAdvancements().get(Identifier.parse("butchery:splish_splash"))).isDone()) == true) {
					if ((entity instanceof ServerPlayer _plr4 && _plr4.level() instanceof ServerLevel _serverLevel4
							&& _plr4.getAdvancements().getOrStartProgress(_serverLevel4.getServer().getAdvancements().get(Identifier.parse("butchery:leather_late_than_never"))).isDone()) == false) {
						if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
							AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("butchery:leather_late_than_never"));
							if (_adv != null) {
								AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
								if (!_ap.isDone()) {
									for (String criteria : _ap.getRemainingCriteria())
										_player.getAdvancements().award(_adv, criteria);
								}
							}
						}
					}
				}
			}
		}
	}
}