package net.mcreator.butchery.procedures;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.mcreator.butchery.compat.ButcheryCompat;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.items.IItemHandlerModifiable;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.event.tick.PlayerTickEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.capabilities.Capabilities;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.SubscribeEvent;
import net.mcreator.butchery.compat.neoforgeapi.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.Identifier;

import net.mcreator.butchery.configuration.ButcheryconfigConfiguration;

import javax.annotation.Nullable;

@EventBusSubscriber
public class Weightedcarcasslevel1Procedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		ItemStack weightedCarcass = ItemStack.EMPTY;
		if (ButcheryconfigConfiguration.WEIGHTED_CARCASS.get() == true) {
			if (ButcheryCompat.getItemHandler(entity, null) instanceof IItemHandlerModifiable _modHandlerIter) {
				for (int _idx = 0; _idx < _modHandlerIter.getSlots(); _idx++) {
					ItemStack itemstackiterator = _modHandlerIter.getStackInSlot(_idx).copy();
					if (itemstackiterator.is(TagKey.create(Registries.ITEM, Identifier.parse("butchery:weighted_carcass_l")))) {
						if (!(entity instanceof Player _plr ? _plr.getAbilities().instabuild : false)) {
							if (!(entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(MobEffects.STRENGTH))) {
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 3, 0, false, false));
							}
						}
					}
				}
			}
		}
	}
}