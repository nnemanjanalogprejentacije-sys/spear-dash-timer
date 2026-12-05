# Spear Dash Timer (Fabric, Minecraft Java 1.21.11)

Client-side mod. After a successful spear Lunge dash it shows a small cue under your crosshair:

| Time after the dash | Shown |
|---|---|
| 0 - 225 ms | nothing |
| 225 - 250 ms | **Hold** (yellow) |
| 250 - 300 ms | **Now** (green) |
| 300 ms | disappears |

A new dash restarts the timer. Text colors, outline colors, size and position are editable in-game
(Mod Menu -> Spear Dash Timer -> settings).

## Needs (put these in your mods folder)
- Fabric Loader + Fabric API
- Cloth Config API (Fabric, 1.21.11)
- Mod Menu (to open the settings screen)

## Build with GitHub (no install needed)
1. Make a free GitHub account and a new empty repository.
2. Upload ALL files from this folder (including the hidden `.github` folder and the `gradle` folder).
3. Open the repository's **Actions** tab -> the "build" run -> wait for the green check.
4. Scroll to **Artifacts**, download `spear-dash-timer-jar`, unzip it. The jar inside is the mod.

## Build on your own PC
Install Java 21 or newer, open a terminal in this folder and run `./gradlew build`
(Windows: `gradlew.bat build`). The jar appears in `build/libs/`.
