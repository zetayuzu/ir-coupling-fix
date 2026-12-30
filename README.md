# IR Coupling Fix

Prevents [Immersive Railroading](https://modrinth.com/mod/immersive-railroading) trains from uncoupling when their cars load at different times.

This unofficial patch targets **Minecraft 1.21.1 with NeoForge and [Immersive Railroading 1.11.0](https://modrinth.com/mod/immersive-railroading/version/U9knVEVP)**. It preserves existing connections. Cars that have already separated need to be coupled again.

## Installation

[Download the patch JAR](https://github.com/zetayuzu/ir-coupling-fix/releases/latest). Close the game or stop the server, then copy the JAR into `mods/`. Keep Immersive Railroading and its dependencies installed.

- **Dedicated server** — Install the patch on the server. Players can join without the patch.
- **Singleplayer** — Install it in the instance that opens the world.

No configuration is needed. Remove the patch before upgrading Immersive Railroading. Development builds can report the same version as the release.

## How it works

When a train spans chunks, Minecraft can load the blocks in a chunk before its cars. If a coupled car is missing, Immersive Railroading checks whether its last known position is loaded before clearing the connection. The patch makes that check wait for the chunk's entities as well.

To verify the fix, use a copy of a world where this happens. Restart with the train parked across a chunk boundary, then pull away and check that the rear cars follow. Uncouple and reconnect them to check normal operation.

## Build

Use JDK 21 and run `./gradlew build` (`gradlew.bat build` on Windows). The JAR is written to `build/libs/`.

## License

Copyright (c) 2026 zetayuzu

[LGPL-2.1-only](LICENSE)
