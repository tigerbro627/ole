# One Level Enchanting (Fabric, Minecraft 26.3)

Server-side Fabric mod that makes enchanting cheap and flat.
Players do **not** need to install anything. It adds no items, textures or sounds,
so it only uses what is already in the game.

> Not compiled or tested by the author (the sandbox it was written in had no internet).
> It patches two vanilla methods with mixins. If Minecraft 26.3 changed them, the server
> will stop at startup with an error naming the method. Paste that error back and it can be fixed.

## What it does
- **Enchanting table:** every enchant button costs **1 XP level** (instead of 1/2/3).
  Lapis cost and the level requirement to unlock each option stay vanilla.
- **Anvil:** **1 level per enchantment** added or upgraded.
- **Renaming:** always **1 level** (clearing a name also costs 1).
- The anvil's "Too Expensive!" 40-level cap is removed. Every valid anvil result costs at least 1 level.
- The enchanting screen on the player's side still shows the old 1/2/3 labels (a vanilla client can't be changed
  from the server), but only 1 level is actually taken.

## Requirements
- Minecraft 26.3, Fabric Loader 0.19.5+ (Fabric API is **not** required)
- Java 25

## Build (automatic, GitHub Actions)
Push this folder's contents to a GitHub repo. `.github/workflows/build.yml` builds it on every push:
open the **Actions** tab, click the latest run, and download the `one-level-enchanting` artifact (the jar).
Push a tag like `v1.0.0` and the jar is also attached to a GitHub Release.

## Build (manual)
1. Install JDK 25 and Gradle 9.x (or copy `gradlew`, `gradlew.bat` and the `gradle/` folder from the
   official Fabric example mod into this folder).
2. In this folder run: `gradle build` (or `./gradlew build`)
3. Take `build/libs/one-level-enchanting-1.0.0.jar` (NOT the `-sources` jar).
4. Upload it to your server's `mods` folder, then restart.

Versions are set in `gradle.properties`; check https://fabricmc.net/develop/ if one fails to resolve.

## Files
Everything is in this one folder on purpose (no subfolders), so it uploads to GitHub or a host panel easily:
`AnvilMenuMixin.java`, `PlayerMixin.java`, `CostHelper.java`, `fabric.mod.json`,
`onelevelenchanting.mixins.json`, `build.gradle`, `settings.gradle`, `gradle.properties`.
