# IR Coupling Fix

In [Immersive Railroading](https://modrinth.com/mod/immersive-railroading) 1.11.0, cars parked on opposite sides of a chunk boundary can come uncoupled when you reload the world. The track sometimes loads before the cars do. With this unofficial patch, IR waits for the chunk’s entities to load before it decides a car is missing.

**If your train has already split, you’ll need to couple the cars again.**

## Installation

Use Minecraft 1.21.1 with NeoForge 21.1.216 or later in the 21.1 series. You’ll need IR 1.11.0 ([CurseForge](https://www.curseforge.com/minecraft/mc-mods/immersive-railroading/files/8329738) or [Modrinth](https://modrinth.com/mod/immersive-railroading/version/U9knVEVP)), Track API and Universal Mod Core. Some development builds of IR use the same version number.

[Download the patch JAR](https://github.com/zetayuzu/ir-coupling-fix/releases/latest), then close the game or stop the server before installing it.

- **Dedicated server** — Put the patch JAR in the server’s `mods/` folder. Players still need IR and its dependencies, but they can join without the patch.
- **Singleplayer** — Put the patch JAR in your instance’s `mods/` folder.

There’s nothing to configure. Remove the patch before upgrading IR.

## How it works

When IR can’t find a coupled car, it checks whether the block at the car’s last known position is loaded. If it is, IR clears the coupling. The patch adds one more check at that point. The server must also have loaded the entities in that chunk.

## Testing

Automated tests on NeoForge 21.1.268 used copies of the same Minecraft world with 51 rail vehicles and 44 couplings. Without the patch, the same two pairs of cars came uncoupled in singleplayer and on a dedicated server. With v0.1.0, all 44 connections held in both cases, even after saving and reopening the world.

The test counted a coupling only if both vehicles listed each other as partners in the save.

To check the fix yourself, open a copy of an affected save with the train still coupled across a chunk boundary. Pull away and check that the rear cars follow. Then try uncoupling and reconnecting them.

## Build

Use JDK 21 and run `./gradlew build` (`gradlew.bat build` on Windows). The JAR is written to `build/libs/`.

## AI use

AI generated the patch code, project icon, test scripts and documentation.

## License

Copyright (c) 2026 zetayuzu

[LGPL-2.1-only](LICENSE)
