# ModHider

**Author:** DOGIIR  
**License:** MIT  
**Minecraft:** 1.21.11  
**Loader:** Fabric  
**Side:** Client  
**Mod Menu target:** 17.0.0 (later 17.x versions require testing)

ModHider adds an in-game configuration screen where you can select installed mods to hide from Mod Menu. Press **H** while the pause menu (ESC) is open to toggle the selected entries. Hidden mods remain loaded and continue working; only their Mod Menu entries are filtered.

## In-game setup

1. Install Fabric Loader for Minecraft 1.21.11, Fabric API, Mod Menu 17.0.0, and ModHider.
2. Open Mod Menu and open ModHider's configuration screen.
3. Tick the mods you want to hide.
4. Return to the game, open the pause menu with ESC, and press H. Press H again to restore the entries.

Settings are stored in `.minecraft/config/modhider.json`. The key can be changed in Minecraft's Controls menu under the ModHider category.

## Build

Requires JDK 21 and Gradle 9.2 or newer. Generate the Gradle wrapper once:

```shell
gradle wrapper --gradle-version 9.2
```

Then build:

```shell
# Windows
gradlew.bat clean build

# Linux/macOS
./gradlew clean build
```

The distributable JAR is in `build/libs/`. Do not upload the `-sources.jar` file as the game mod.

## Dependencies

- Fabric Loader 0.18.0 or newer
- Fabric API for Minecraft 1.21.11
- Mod Menu 17.0.0 or newer
- Java 21 or newer

## Compatibility note

The Mixin targets Mod Menu's internal mod-list filtering. Mod Menu 17.0.0 is the development target. Later 17.x releases and future major versions must be tested before they are advertised as supported.

See [PUBLISHING.md](PUBLISHING.md) for draft Modrinth and CurseForge metadata and the release checklist.
