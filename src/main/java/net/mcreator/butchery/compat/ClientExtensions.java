package net.mcreator.butchery.compat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.mojang.serialization.MapCodec;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.event.RegisterColorHandlersEvent;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.client.extensions.common.IClientItemExtensions;
import net.mcreator.butchery.compat.neoforgeapi.neoforge.fluids.FluidType;

/** Stores client extension registrations for later use by renderers. */
public final class ClientExtensions {
	private static final Map<Item, IClientItemExtensions> ITEM_EXTENSIONS = new HashMap<>();
	private static final Map<FluidType, IClientFluidTypeExtensions> FLUID_EXTENSIONS = new HashMap<>();
	private static final Map<Block, RegisterColorHandlersEvent.BlockColor> BLOCK_COLORS = new HashMap<>();
	private static final List<ItemModelEntry> ITEM_MODELS = new ArrayList<>();
	private static final List<RangePropertyEntry> RANGE_PROPERTIES = new ArrayList<>();

	private ClientExtensions() {
	}

	public record ItemModelEntry(Identifier id, MapCodec<?> codec) {
	}

	public record RangePropertyEntry(Identifier id, MapCodec<?> codec) {
	}

	public static void registerItem(IClientItemExtensions extensions, Item... items) {
		for (Item item : items) {
			ITEM_EXTENSIONS.put(item, extensions);
		}
	}

	public static void registerFluidType(IClientFluidTypeExtensions extensions, FluidType... fluidTypes) {
		for (FluidType type : fluidTypes) {
			FLUID_EXTENSIONS.put(type, extensions);
		}
	}

	public static void registerBlockColor(RegisterColorHandlersEvent.BlockColor color, Block... blocks) {
		for (Block block : blocks) {
			BLOCK_COLORS.put(block, color);
		}
	}

	public static void registerItemModel(Identifier id, MapCodec<?> codec) {
		ITEM_MODELS.add(new ItemModelEntry(id, codec));
	}

	public static void registerRangeProperty(Identifier id, MapCodec<?> codec) {
		RANGE_PROPERTIES.add(new RangePropertyEntry(id, codec));
	}

	public static void applyBlockColors() {
		for (Map.Entry<Block, RegisterColorHandlersEvent.BlockColor> entry : BLOCK_COLORS.entrySet()) {
			RegisterColorHandlersEvent.BlockColor color = entry.getValue();
			net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry.register((state, world, pos, tints) -> {
				for (int index = 0; index < 8; index++) {
					tints.add(color.getColor(state, world, pos, index));
				}
			}, entry.getKey());
		}
	}

	public static IClientItemExtensions getItem(Item item) {
		return ITEM_EXTENSIONS.get(item);
	}

	public static IClientFluidTypeExtensions getFluid(FluidType type) {
		return FLUID_EXTENSIONS.get(type);
	}

	public static Map<Block, RegisterColorHandlersEvent.BlockColor> getBlockColors() {
		return BLOCK_COLORS;
	}

	public static List<ItemModelEntry> getItemModels() {
		return ITEM_MODELS;
	}

	public static List<RangePropertyEntry> getRangeProperties() {
		return RANGE_PROPERTIES;
	}
}
