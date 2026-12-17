# Butchery - Fabric 26.4 port

A community Fabric port of [Butchery](https://modrinth.com/mod/butchery) by
**Jmods** ([source](https://github.com/MC-jmods/Butchery)), built for
**Minecraft 26.4**.

## Credit and Permission

This port is made by the community, not by Jmods. The original mod, Butchery,
was created by **Jmods**:

- Original source: https://github.com/MC-jmods/Butchery
- Original Modrinth page: https://modrinth.com/mod/butchery

The original mod, its code and its assets are **All Rights Reserved by Jmods**.
They are not relicensed here.

Jmods has given written permission for this port to exist and be published,
on the conditions that the original is credited and linked and that this port
follows the GPL-3.0 terms. From Discord, 2026-12-09 and 2026-12-12, quoted
verbatim:

> Package (2026-12-09): "Hey, the repo from 26.2 no longer exists and I made a new port so I'm wondering if I can also get permission (with credit and link of with the terms of a GPL-3.0 license as specified above)"

> Jmods (2026-12-12, 10:19 AM): "Yeah no problem, like above as long as there's credit and a link to the original I have no issues"

Under that permission, this port and the changes made for Fabric are licensed
under the **GNU General Public License v3.0 (GPL-3.0)**. See [LICENSE](LICENSE).
That permission covers this port only; the original mod remains All Rights
Reserved by Jmods.

## What it does

Butchery makes harvesting mobs more immersive. Kill a mob with the Butcher's
Knife to get its corpse instead of the normal loot (sheep drop both), then hang,
drain, skin and cut up the corpse for meat, leather and parts. It also adds
cooking, a mincer, a hammer, decoration blocks (head mounts, jars, barrels) and
functional blocks (butcher's display, spike trap), plus a config file.

The full feature list and the supported mobs are described on the
[original Modrinth page](https://modrinth.com/mod/butchery).

## Requirements

- Minecraft **26.4** (Java Edition)
- **Fabric Loader** 0.20.1 or newer
- **Fabric API** (0.169.4+26.4 was used for this port)
- **Java 25** (the game and the build both need it)
- JEI is optional and only used at compile time for the recipe integration

## Building

```
git clone https://github.com/packagemainfor/butchery-refabricated.git
cd butchery-refabricated
./gradlew build
```

The jar is written to `build/libs/butchery-26.4-1.0.0.jar`.

A JDK 25 toolchain is required (`java.toolchain.languageVersion = 25` in
`build.gradle`). If `org.gradle.java.installations` is not configured, point
`JAVA_HOME` at a JDK 25 installation.

Development runs:

```
./gradlew runClient    # dev client
./gradlew runServer    # dev server
```

## Layout

- `src/main/java` - ported Java sources
- `src/main/resources` - data packs, assets, `fabric.mod.json`, mixins
- `PORT_REPORT.md` - what the 26.4 port changed and its known limits
- `docs/curseforge-description.md` - listing description

## License

This port is licensed under the **GNU General Public License v3.0 (GPL-3.0)**
under the permission described in [Credit and Permission](#credit-and-permission);
see [LICENSE](LICENSE). The original mod and its assets are All Rights Reserved
by Jmods and are not relicensed by this repository.
