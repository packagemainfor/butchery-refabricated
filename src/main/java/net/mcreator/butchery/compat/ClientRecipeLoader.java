package net.mcreator.butchery.compat;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;

import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleReloadListener;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeMap;
import net.mcreator.butchery.ButcheryMod;

/**
 * Rebuilds the client recipe map from the mod's recipe JSONs. 26.2 no longer
 * sends the full recipe map to the client, so this replaces the old
 * RecipesReceivedEvent source used by JEI.
 */
public class ClientRecipeLoader extends SimpleReloadListener<List<ClientRecipeLoader.RawRecipe>> {
	public static final Identifier ID = Identifier.fromNamespaceAndPath("butchery", "client_recipes");
	private static final List<Identifier> CUSTOM_TYPES = List.of(Identifier.fromNamespaceAndPath("butchery", "taxidermy"),
			Identifier.fromNamespaceAndPath("butchery", "meatgrinderjei"), Identifier.fromNamespaceAndPath("butchery", "pestleandmortarrecipetype"));

	public record RawRecipe(Identifier id, JsonObject json) {
	}

	private static volatile List<RawRecipe> raw = List.of();
	private static volatile RecipeMap parsed;
	private static volatile boolean errorLogged;

	public static void register() {
		ResourceLoader.get(PackType.CLIENT_RESOURCES).registerReloadListener(ID, new ClientRecipeLoader());
	}

	/**
	 * Recipes are parsed on first use, not during the resource reload: item
	 * components are only bound once the server resources (or the server's
	 * registry data on a client) have loaded.
	 */
	public static RecipeMap recipes() {
		RecipeMap result = parsed;
		if (result != null)
			return result;
		synchronized (ClientRecipeLoader.class) {
			if (parsed != null)
				return parsed;
			RegistryOps<JsonElement> ops = RegistryOps.create(JsonOps.INSTANCE, RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY));
			List<RecipeHolder<?>> holders = new ArrayList<>();
			boolean failed = false;
			for (RawRecipe entry : raw) {
				DataResult<net.minecraft.core.Holder<Recipe<?>>> data = Recipe.CODEC.parse(ops, entry.json());
				if (data.result().isPresent()) {
					holders.add(new RecipeHolder<>(ResourceKey.create(Registries.RECIPE, entry.id()), data.result().get().value()));
				} else {
					failed = true;
					if (!errorLogged) {
						errorLogged = true;
						ButcheryMod.LOGGER.error("Could not parse recipe {}: {}", entry.id(), data.error().map(DataResult.Error::message).orElse("unknown error"));
					}
				}
			}
			RecipeMap map = RecipeMap.create(RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY).lookupOrThrow(Registries.RECIPE));
			if (!failed)
				parsed = map;
			return map;
		}
	}

	@Override
	protected List<RawRecipe> prepare(PreparableReloadListener.SharedState state) {
		FileToIdConverter files = FileToIdConverter.registry(Registries.RECIPE);
		Map<Identifier, IoSupplier<InputStream>> found = new LinkedHashMap<>();
		// The client resource manager only serves assets/, so read data/ from the same pack list directly.
		for (PackResources pack : state.resourceManager().listPacks().toList()) {
			for (String namespace : pack.getNamespaces(PackType.SERVER_DATA)) {
				pack.listResources(PackType.SERVER_DATA, namespace, files.prefix(), (id, stream) -> {
					if (id.getPath().endsWith(files.extension()))
						found.put(id, stream);
				});
			}
		}
		List<RawRecipe> recipes = new ArrayList<>();
		for (Map.Entry<Identifier, IoSupplier<InputStream>> entry : found.entrySet()) {
			Identifier id = files.fileToId(entry.getKey());
			try (BufferedReader reader = new BufferedReader(new InputStreamReader(entry.getValue().get(), StandardCharsets.UTF_8))) {
				JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
				JsonElement type = json.get("type");
				if (type != null && CUSTOM_TYPES.contains(Identifier.tryParse(type.getAsString())))
					recipes.add(new RawRecipe(id, json));
			} catch (Exception e) {
				ButcheryMod.LOGGER.error("Could not read recipe {} from client resources", id, e);
			}
		}
		return recipes;
	}

	@Override
	protected void apply(List<RawRecipe> recipes, PreparableReloadListener.SharedState state) {
		raw = recipes;
		parsed = null;
		errorLogged = false;
		ButcheryMod.LOGGER.info("Found {} butchery custom recipe(s) in client resources", recipes.size());
	}
}
