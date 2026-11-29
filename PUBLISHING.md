# Publishing checklist — ModHider

Project owner: **DOGIIR**  
License: **MIT**  
Project name: **ModHider**

## Modrinth draft metadata

- Title: `ModHider`
- Summary: `Choose which mods are visible in Mod Menu and toggle their visibility with a hotkey.`
- Project type: `Mod`
- Loaders: `Fabric`
- Game versions: `1.21.11` only (add other versions only after testing them)
- Environment: `Client-side`
- Categories/tags: `Utility`, `Client-side`
- License: `MIT`
- Required dependencies: `Fabric API`, `Mod Menu`
- Release channel: `Beta` until the release JAR has been tested in a clean Minecraft instance.

## CurseForge draft metadata

- Project name: `ModHider`
- Game: `Minecraft`
- Category: `Utility` (or the closest available client-side utility category)
- Mod loader: `Fabric`
- Game version: `1.21.11` only
- License: `MIT`
- Required relations: `Fabric API`, `Mod Menu`
- Release type: `Beta` until tested.

## Suggested project description (English)

**ModHider** lets you choose which installed mods are displayed in Mod Menu. Open Mod Menu, open ModHider's configuration screen, and tick the mods you want to hide. Press **H** while the Minecraft pause menu (ESC) is open to hide or show the selected entries. The selected mods are not disabled; they continue running normally.

Requires Fabric, Fabric API, and Mod Menu. Client-side only.

## Описание проекта (русский)

**ModHider** позволяет выбрать, какие установленные моды будут отображаться в Mod Menu. Открой Mod Menu, зайди в настройки ModHider и отметь нужные моды галочками. Нажми **H**, пока открыто меню паузы (ESC), чтобы скрыть или снова показать выбранные записи. Сами моды не отключаются и продолжают работать.

Нужны Fabric, Fabric API и Mod Menu. Только клиентская сторона.

## Before publishing

1. Generate the Gradle wrapper using Gradle 9.2 or newer: `gradle wrapper --gradle-version 9.2`.
2. Build with `gradlew.bat clean build` on Windows or `./gradlew clean build` on Linux/macOS.
3. Install the regular JAR from `build/libs/` (not `-sources.jar`) into a clean Minecraft 1.21.11 Fabric profile with Fabric API and Mod Menu 17.0.0.
4. Verify that the config screen opens, selections persist after restart, H works only in the pause menu, and the ModHider entry is hidden/restored.
5. Test with any other Mod Menu 17.x versions before claiming compatibility with them. The current source has only been prepared against Mod Menu 17.0.0; later 17.x builds are not yet verified.
6. Upload the same tested release JAR to Modrinth and CurseForge, fill out dependencies, and attach the changelog and screenshots.

## Compatibility statement

The project metadata currently targets Minecraft `1.21.11` and declares Mod Menu `>=17.0.0`. The implementation uses Mod Menu internals through a Mixin, so a permissive dependency declaration is **not proof** that every later Mod Menu release works. Do not list untested game or Mod Menu versions on either hosting site.
