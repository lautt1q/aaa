# The Smiling Thing — Analog Horror Update

Minecraft Java 1.20.1 · Forge 47.x · Java 17

This project contains the revised creature silhouette inspired by the supplied references: a long, nearly black body, uneven lateral spines, elongated limbs, a blood-red mask, deep black eyes and a permanently open mouth. The model is built from Minecraft model geometry and uses a compact texture atlas.

Gameplay included:
- Fast hostile pursuit and increased follow range.
- Repeated unsettling ambient sounds and attack screams, assembled from Minecraft's built-in sound events (no external audio files are included).
- A custom analog-horror death overlay while the player is dead.
- Rosary: temporarily stuns and pushes the creature away.
- Holy water: damages and knocks the creature back.
- Spawn egg, rosary and holy water are added to the Spawn Eggs creative tab.

## Build with GitHub Actions
1. Upload the contents of this folder to the root of the existing repository (not the ZIP itself).
2. Keep `.github/workflows/build.yml`.
3. Commit the changes and open the Actions tab.
4. Download the `The-Smiling-Thing-Forge-1.20.1` artifact from a successful run.

Build has not been verified in a local Minecraft client. Test the resulting JAR in a backup world first.

Commands:
```mcfunction
/give @p smilingthing:smiling_thing_spawn_egg
/give @p smilingthing:rosary
/give @p smilingthing:holy_water
/summon smilingthing:smiling_thing
```
