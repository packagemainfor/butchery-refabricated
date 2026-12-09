# Butchery - Fabric 26.3 port

An **unofficial Fabric port** of [Butchery](https://modrinth.com/mod/butchery) by
**Jmods** ([source](https://github.com/MC-jmods/Butchery)), built for
**Minecraft 26.3**.

> This port is not affiliated with, endorsed by, or supported by Jmods.
> The original mod, its code and its assets are **All Rights Reserved by Jmods**.
> This repository only provides an unofficial Fabric build of that work; do not
> report issues with it to the original author. No assets are relicensed here.

## What it does

Butchery makes harvesting mobs more immersive. Kill a mob with the Butcher's
Knife to get its corpse instead of the normal loot (sheep drop both), then hang,
drain, skin and cut up the corpse for meat, leather and parts. It also adds
cooking, a mincer, a hammer, decoration blocks (head mounts, jars, barrels) and
functional blocks (butcher's display, spike trap), plus a config file.

The full feature list and the supported mobs are described on the
[original Modrinth page](https://modrinth.com/mod/butchery).

## Requirements

- Minecraft **26.3** (Java Edition)
- **Fabric Loader** 0.20.1 or newer
- **Fabric API** (0.169.0+26.3 was used for this port)
- **Java 25** (the game and the build both need it)
- JEI is optional and only used at compile time for the recipe integration

## Building

```
git clone https://github.com/packagemainfor/butchery-refabricated.git
cd butchery-refabricated
./gradlew build
```

The jar is written to `build/libs/butchery-26.3-1.0.0.jar`.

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
- `PORT_REPORT.md` - what the 26.3 port changed and its known limits

## License

All Rights Reserved. See the note above: the original code and assets belong to
Jmods. This port is distributed for personal use of the Fabric ecosystem and is
not an official release.
