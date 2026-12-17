# Butchery - Fabric 26.4 port report

Community Fabric port of Butchery by Jmods. The original mod and its assets are
All Rights Reserved by Jmods; this repository is a port of that work, published
under GPL-3.0 with Jmods' permission as detailed in [README.md](README.md#credit-and-permission).


## Result

| | |
|---|---|
| Build | `gradlew build` succeeds -> `build/libs/butchery-26.4-1.0.0.jar` |
| Dev client | reaches `Sound engine started` and bakes all atlases; 0 model bake failures, 0 mod exceptions |
| Dev server | reaches `Done`, generates a world; 0 ERROR lines |
| Sources | all Java sources of the 1.21.8 NeoForge version ported |
| Resources | all data and asset files migrated |

Toolchain: Minecraft 26.4, Fabric Loader 0.20.1, Fabric API 0.169.4+26.4,
Loom 1.19.7, Gradle 9.8.2, Java 25 (Mojang mappings), JEI 32.5.0.12
(compile only).

## What changed for 26.4

- **Blocks:** `SoundType` was replaced by `BlockSoundSet` resource keys in
  `net.minecraft.world.level.block.sounds.BlockSoundSets` (e.g. `WOOD`,
  `HONEY_BLOCK`, `BONE_BLOCK`); the old empty sound became `Properties.noSound()`.
- **Misc:** `SoundEvents.EMPTY` was removed; armour materials now use a
  `Holder<SoundEvent>` directly (`ARMOR_EQUIP_LEATHER`). `BlockEntity#getUpdateTag`
  takes a `HolderGetter.Provider` instead of `HolderLookup.Provider`.
- **Menus:** `Slot` takes a `Slot.Section` (inventory/hotbar/container), and
  `MenuScreens` screen constructors are registered in the client registry
  `BuiltInClientRegistries.MENU_SCREEN`.
- **Client rendering:** `GuiGraphics` became `GuiGraphicsExtractor`. The render
  hooks take only that argument, tooltips are now collected by the base screen,
  and `RenderPipelines.GUI_TEXTURED` became `GuiPipeline.TEXTURED`. Entity and
  block-entity renderer registration moved to the vanilla client registries.
- **Item models:** the item-model and numeric-property codec maps became
  registries, so the two mixins register codecs through `WritableRegistry`
  instead of shadowing an `ID_MAPPER` field.
- **Fluids:** `FlowingFluid` no longer needs separate `Source`/`Flowing` fluid
  instances and handles the `SOURCE`/`LEVEL` state itself; `getBucket` returns a
  `ResourceKey<Item>`, `canBeReplacedWith` takes a `FluidState`, and Fabric's
  fluid renderer takes only the still fluid. The now-duplicated `LEVEL` state
  addition was removed.
- **Networking and commands:** `RegistryFriendlyByteBuf#registryAccess` became
  `registries()`, and command permission checks use
  `Commands.hasPermission(new PermissionCheck.Require(...))`.
- **Data:** eight armour repair-item tags referenced by the mod but never
  shipped were added so 26.4's eager tag validation does not abort server load.

The detailed 26.2 -> 26.3 notes are kept below for reference.

## What changed for 26.3

- **Worldgen:** `Feature` is now an interface with a separate `FEATURE_TYPE`
  registry, so each feature registers its own codec. `FeaturePlaceContext` is
  gone: `place` takes `WorldGenLevel`, `ChunkGenerator`, `RandomSource` and
  `BlockPos`. The data pack moved from `worldgen/configured_feature` to
  `worldgen/feature` with the configuration fields inlined instead of nested
  under `config`, and the JSON was converted to the 26.3 formats (typed
  uniform providers, block state `id`/`properties`, rule-based and simple
  state providers).
- **Entities and blocks:** `Block#playerDestroy` now takes a `ServerLevel` and
  `ServerPlayer`. `LivingEntity#swing` takes a `SwingAnimation`.
  `LivingEntity#drop` and `Inventory#placeItemBackInInventory` take a
  `Prediction`. `Inventory#clearOrCountMatchingItems` takes a `countingOnly`
  flag.
- **Client rendering:** `PoseStack#mulPose(Quaternionf)` was replaced by
  `rotateDegrees`/`rotate`. `submitModel` no longer draws the crumbling
  overlay; it is submitted separately through `submitCrumblingOverlay`.
  Key mappings now use `InputConstants` key codes (the game no longer ships
  GLFW).
- **Items:** `AxeItem` was removed. The hacksaws are plain items whose
  properties use `Item.Properties#axe(ToolMaterial, damage, speed)`.
- **Recipes and data:** `Recipe.CODEC` now produces a `Holder<Recipe<?>>`,
  `RecipeMap` is created from a `HolderLookup`, `RecipeSerializer` is a
  record, and `NestedLootTable` takes a `Holder<LootTable>`. Advancement
  recipe lists were moved into the advancement JSON.
- **Dedicated server:** client-only mixins were moved to the client section of
  the mixin config and client networking was split into `NetworkBridgeClient`,
  so the dedicated server now starts and generates a world.
- **Structure data:** the palettes of the two structure NBT files were converted
  from the old `Name`/`Properties` keys to the 26.3 `id`/`properties` format.
  With the old keys the vindicator butcher house failed to load with
  `Failed to read field ... No key id in MapLike`.

## Known losses and limits

- **Brewing recipes do not work.** `PotionBrewing` no longer exists in 26.3
  (brewing is a data-driven recipe type), so the brewing mixin was removed and
  the six custom brewing recipes (bat wing, bee wings, pufferfish spike,
  sulfuric acid, magic wishbone, bottled poison) are not applied by the
  brewing stand. The recipe classes are still present but unhooked.
- **JEI custom recipes are empty.** The client recipe cache logs
  `Found 0 butchery custom recipe(s) in client resources`, so JEI shows no
  taxidermy, meat grinder or pestle & mortar recipes. The server side still
  uses the recipes normally.
- **Gameplay needs a human pass.** Automated checks only prove that it builds,
  boots, opens a world and logs no mod exceptions. Armor and fluid visuals and
  the in-game interactions were not verified by eye.
- **12 "Missing textures in model" warnings** remain in the client log. They
  come from models that reference textures which do not exist in the assets
  (break particles, empty texture names). None of them prevent a model from
  baking. The client's only ERROR line is the host's ReShade DLL failing to
  load, unrelated to the mod.

## Reproducing

```
gradlew build        # jar
gradlew runClient    # dev client (JDK 25)
gradlew runServer    # dev server
```
