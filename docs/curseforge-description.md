# Butchery - Fabric 26.4 port

A community Fabric port of Butchery, originally created by **Jmods**. The
original mod, its code and its assets are **All Rights Reserved by Jmods** and
are not relicensed here. Please do not report issues with this port to Jmods.

Jmods has given written permission for this port to exist and be published, on
the conditions that the original is credited and linked and that this port
follows the GPL-3.0 terms. From Discord, 2026-12-09 and 2026-12-12, quoted
verbatim:

> Package (2026-12-09): "Hey, the repo from 26.2 no longer exists and I made a new port so I'm wondering if I can also get permission (with credit and link of with the terms of a GPL-3.0 license as specified above)"

> Jmods (2026-12-12, 10:19 AM): "Yeah no problem, like above as long as there's credit and a link to the original I have no issues"

Under that permission, this port is licensed under the **GNU General Public
License v3.0 (GPL-3.0)**; the original mod remains All Rights Reserved by Jmods.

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

- **Minecraft 26.4** (Java Edition)
- **Fabric Loader** 0.20.1 or newer
- **Fabric API** 0.169.4+26.4 (or newer for 26.4)
- **Java 25**
- JEI is optional; the recipe integration is compile-time only

## Known limits of this port

- **Brewing recipes do not work.** Recent Minecraft removed `PotionBrewing` and made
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

This port is licensed under the **GNU General Public License v3.0 (GPL-3.0)**
with Jmods' permission, as detailed above. The original code and assets belong
to Jmods and remain All Rights Reserved; they are not relicensed by this port.
