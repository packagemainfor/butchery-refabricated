# Butchery - Unofficial Fabric 26.3 Port

> **Unofficial port.** This is a community Fabric port of Butchery, originally
> created by **Jmods**. It is not affiliated with, endorsed by or supported by
> the original author. Please do not report issues with this port to Jmods.
> The original mod, its code and its assets are **All Rights Reserved by
> Jmods**; this port does not relicense anything.

Butchery makes harvesting mobs and animals much more immersive. Instead of
simply killing a mob, you can finish it with the Butcher's Knife: the mob drops
its corpse instead of its normal loot (sheep drop both), and you then hang,
drain, skin and cut up the corpse for meat, leather and parts.

## Features

- Kill mobs with the Butcher's Knife to get their corpse (config can allow other
  tools/weapons or the Butcher enchantment).
- Hang corpses on hooks, drain their blood and butcher them on the hanging hook
  or the butcher's table for different cuts of meat.
- Skin corpses on a skin rack: dampen and salt them to get leather.
- Cook meat on the rotisserie with a campfire underneath.
- Fill the mincer with beef or lamb for minced meat, use the pestle & mortar for
  other recipes and the hammer to break turtle shells.
- Decoration blocks: head mounts, jars, brain in a jar, bone barrel, cod/salmon
  barrels, rugs, posters and more.
- Functional blocks: butcher's display, spike trap, freezer and cash register.
- Butcher villager trades for the mod's items.
- A config file to tune the mod to your needs.

## Requirements

- **Minecraft 26.3** (Java Edition)
- **Fabric Loader** 0.20.1 or newer
- **Fabric API** 0.169.0+26.3 (or newer for 26.3)
- **Java 25**
- JEI is optional; the recipe integration is compile-time only

## Known limits of this port

- **Brewing recipes do not work.** 26.3 removed `PotionBrewing` and made
  brewing a data-driven recipe type. The custom brewing recipes (bat wing, bee
  wings, pufferfish spike, sulfuric acid, magic wishbone, bottled poison) are
  not applied by the brewing stand.
- **JEI custom recipes are empty.** The client recipe cache currently finds no
  Butchery recipes, so JEI shows no taxidermy, meat grinder or pestle & mortar
  recipes. The recipes still work in game on the server side.
- **Gameplay needs a human pass.** Automated checks prove that the mod builds,
  boots, opens a world and logs no mod exceptions, but armor and fluid visuals
  and the in-game interactions were not verified by eye.
- 16 "Missing textures in model" warnings remain in the client log (the same
  set as in the 26.2 build). They come from models referencing textures that
  do not exist in the assets and do not prevent a model from baking.

## Links

- Original mod: https://modrinth.com/mod/butchery
- Original source: https://github.com/MC-jmods/Butchery
- This port: https://github.com/packagemainfor/butchery-refabricated

## License

All Rights Reserved. The original code and assets belong to Jmods. This
unofficial port is distributed for use in the Fabric ecosystem and is not an
official release of the mod.
