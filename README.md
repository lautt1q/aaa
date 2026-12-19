# The Smiling Thing — Forge 1.20.1

A starter horror mod project for Minecraft Java Edition 1.20.1 / Forge 47.2.0 / Java 17.

## Included
- Custom registered hostile mob with a bespoke multipart model and texture.
- Oversized pale head, protruding dark eyes, open smile cavity, long neck and glossy dark body silhouette.
- Stalking behavior, player targeting, melee attack, occasional stare behavior and randomized ambient audio cues.
- Spawn egg registration.
- Lightweight geometry and infrequent sound triggers to keep the mob relatively inexpensive.

## Build
1. Install a 64-bit Java 17 JDK.
2. Open this folder in IntelliJ IDEA or import it as a Gradle project.
3. Let Gradle download ForgeGradle and Forge 1.20.1-47.2.0.
4. If you have Gradle installed, run `gradle build` from this folder. Alternatively, import the folder as a Gradle project in IntelliJ IDEA and let the IDE sync it.
5. The compiled JAR will be in `build/libs/`.

This source package does not include the Gradle wrapper. You need Java 17 and Gradle (or an IDE that can import Gradle projects) for the build step.

## Test in game
Use a Forge 1.20.1 development client and run:
`/summon smilingthing:smiling_thing`

The spawn egg is registered as `smilingthing:smiling_thing_spawn_egg`.

## Audio note
This first version uses Minecraft's built-in cave ambience, Enderman scream and Ghast scream as dynamic sound cues. This keeps the package small and avoids bundling third-party audio. It does not yet include a custom looping music track or recorded original screams.

## Performance notes
The creature uses a modest number of cuboids, no particle spam, no per-tick pathfinding additions, and cooldown-based sound playback. Actual FPS depends on the rest of the modpack, render distance and hardware.

## Current limitations / next polish pass
The model is hand-built from cuboids, so the silhouette is stylized rather than a sculpted high-poly mesh. A Blockbench-authored mesh, custom UV unwrap, bespoke audio and refined walk/attack animations would be the next pass for a closer match to the reference.


## Build automático en GitHub

Este repositorio incluye GitHub Actions. Cada `push` a `main` o `master`, cada pull request y cada ejecución manual compilan el mod con Java 17 y Gradle 8.8.

### Obtener el JAR desde GitHub
1. Subí todos los archivos de este proyecto a un repositorio de GitHub.
2. Abrí la pestaña **Actions** y seleccioná **Build The Smiling Thing**.
3. Esperá a que termine el trabajo con tilde verde.
4. Entrá en la ejecución y bajá el artefacto **The-Smiling-Thing-Forge-1.20.1**.
5. Extraé el ZIP descargado y copiá el `.jar` a la carpeta `mods` de tu instalación Forge 1.20.1.

> Nota: el artefacto de Actions es una compilación de prueba (artifact), no una publicación permanente de Releases. Para publicarlo como versión descargable permanente, se puede crear un tag y configurar un flujo de Releases.


## Crash fix

The spawn egg now uses Forge's `ForgeSpawnEggItem` with a supplier for the entity type. This avoids eagerly calling `SMILING_THING.get()` while registries are still being populated, which can cause `Registry Object not present` during startup.

Build with Java 17 and Forge 1.20.1 (47.2.0) using the included GitHub Actions workflow.
