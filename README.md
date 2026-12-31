# IR Coupling Fix

In [Immersive Railroading](https://modrinth.com/mod/immersive-railroading) 1.11.0, cars parked on opposite sides of a chunk boundary can come uncoupled when you reload the world. The track sometimes loads before the cars do. With this unofficial patch, IR waits for the chunk’s entities to load before it decides a car is missing.

**If your train has already split, you’ll need to couple the cars again.**

## Installation

Choose the patch and Immersive Railroading (IR) 1.11.0 release for your setup.

| Minecraft | Loader | IR Coupling Fix | IR 1.11.0 |
| --- | --- | --- | --- |
| 1.21.1 | NeoForge 21.1.216 or later in the 21.1 series | [NeoForge JAR](https://github.com/zetayuzu/ir-coupling-fix/releases/download/v0.1.0/ir-coupling-fix-0.1.0%2Bmc1.21.1-neoforge.jar) | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/immersive-railroading/files/8329738) · [Modrinth](https://modrinth.com/mod/immersive-railroading/version/U9knVEVP) |
| 1.20.1 | Forge 47.4.x | [Forge JAR](https://github.com/zetayuzu/ir-coupling-fix/releases/download/v0.1.0%2Bmc1.20.1-forge/ir-coupling-fix-0.1.0%2Bmc1.20.1-forge.jar) | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/immersive-railroading/files/8329737) · [Modrinth](https://modrinth.com/mod/immersive-railroading/version/edpH1CFe) |

Install Track API and Universal Mod Core alongside IR. Use the linked IR release, as some development builds have the same version number.

- **Dedicated server** — Stop the server and put the patch JAR in its `mods/` folder. Players still need IR and its dependencies, but they can join without the patch.
- **Singleplayer** — Close the game and put the patch JAR in your instance’s `mods/` folder.

There’s nothing to configure. Remove the patch before upgrading IR.

## How it works

When IR can’t find a coupled car, it checks whether the block at the car’s last known position is loaded. If it is, IR clears the coupling. The patch adds one more check at that point. The server must also have loaded the entities in that chunk.

## Testing

Automated tests on Forge 47.4.32 used copies of the same Minecraft world with 51 rail vehicles and 44 couplings. Without the patch, two couplings broke on load in both singleplayer and dedicated server tests. Which cars separated varied between runs. With v0.1.0, all 44 connections held in both cases, even after saving and reopening the world.

The test counted a coupling only if both vehicles listed each other as partners in the save.

To check the fix yourself, open a copy of an affected save with the train still coupled across a chunk boundary. Pull away and check that the rear cars follow. Then try uncoupling and reconnecting them.

## Build for Forge 1.20.1

Check out the branch for your target version, [`1.21.1-neoforge`](https://github.com/zetayuzu/ir-coupling-fix/tree/1.21.1-neoforge) or [`1.20.1-forge`](https://github.com/zetayuzu/ir-coupling-fix/tree/1.20.1-forge).

Run `./gradlew build` (`gradlew.bat build` on Windows) with JDK 17 or 21. The build uses Java 17 for the mod and Java 21 for the build tools. Gradle can download a missing toolchain. Install the JAR from `build/libs/`.

## AI use

AI generated the patch code, project icon, test scripts and documentation.

## License

Copyright (c) 2026 zetayuzu

[LGPL-2.1-only](LICENSE)
