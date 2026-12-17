# Porting notes - Butchery on Fabric 26.2

Community Fabric port of Butchery by Jmods. The original mod and its assets are
All Rights Reserved by Jmods; this repository is a port of that work, published
under GPL-3.0 with Jmods' permission as detailed in [README.md](README.md#credit-and-permission).


## Result

| | |
|---|---|
| Build | `gradlew build` succeeds -> `build/libs/butchery-26.2-1.0.1.jar` |
| Dev client | boots and loads a world; 0 model bake failures, 0 missing models, 0 Butchery texture-load errors, no mod exceptions |
| Sources | all Java sources of the 1.21.8 NeoForge version ported |
| Resources | all data and asset files migrated |

Toolchain: Minecraft 26.2, Fabric Loader 0.20.1, Fabric API 0.161.0+26.2,
Loom 1.19.7, Gradle 9.8.2, Java 25 (Mojang mappings).

## Notable changes

- **Block models:** parent models with out-of-bounds UVs were clamped to their
  declared `texture_size` (61 model files); rug models were normalised from a
  16-unit UV space to their 48x48 texture. Some faces are clamped, so their look
  can differ slightly from the 1.21.8 version.
- **Dynamic item models:** mixins register the `butchery:legacy_overrides` item
  model type and the nine `RangeSelectItemModelProperty` ids in 26.2's
  late-bound id mappers, so the original item JSONs are used unchanged.
- **Armor models:** the armor renderers are registered through Fabric's
  `ArmorRenderer`; `IClientItemExtensions` is adapted to it.
- **Fluid rendering:** blood and infected blood use `FluidRenderingRegistry`
  with their still/flowing textures, white tint and block transparency.
- **Events:** NeoForge events are mapped to Fabric callbacks where Fabric has
  one, and to mixins where it does not (furnace fuel, brewing, advancement
  earned, item pickup, menu open, entity tick). Butcher trades are data-driven
  through `villager_trade` entries plus the vanilla butcher level tags. The four
  cooked pork items get their `USE_REMAINDER` component at construction.
- **JEI:** the plugin is discovered through the Fabric `jei_mod_plugin`
  entrypoint. A client resource-reload listener caches recipe JSONs from the
  client pack list and parses them lazily with the mod's own recipe codecs.
  The three custom categories are taxidermy, meat grinder and pestle & mortar.

## Known limits

- Visual checks (armor models, fluid rendering) were done in a headless run, so
  they registered without errors but were not verified by eye.
- Recipes that exist only in a world's server datapack are not visible
  client-side (JEI or the taxidermy preview) until a sync packet sends them.
- The mixin event shims depend on the 26.2 class layout; a Minecraft update can
  break them until they are re-checked.

## Reproducing

```
gradlew build        # jar
gradlew runClient    # dev client (JDK 25)
```
