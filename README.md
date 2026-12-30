# Shoulder Buddy (Minecraft 1.21.11, Fabric)

## Build
1. Install JDK 25 (it runs the build tool; the mod itself targets Java 21).
2. Open a terminal in this folder.
   - Windows: `gradlew.bat build`
   - Mac/Linux: `./gradlew build`
3. The mod is `build/libs/shoulderbuddy-1.0.0.jar` (not the "sources" one).

## Play
1. Install Fabric Loader for 1.21.11.
2. Put the jar and Fabric API (1.21.11 version) in your `mods` folder.
3. Press F5 to see him on your shoulders.

To change his look, edit `src/main/resources/assets/shoulderbuddy/textures/entity/buddy.png`, then build again.
