# Mace Click Switcher (Fabric 26.2)

Client-side Fabric mod for Minecraft 26.2.

## Behavior

- First left click: normal Minecraft attack.
- Second left click within 350 ms: the attack is cancelled and hotbar slot 3 is selected.
- Third left click: normal Minecraft attack using whatever is in slot 3 (put your mace there).
- After the third click attacks, the next quick click again selects slot 3.

If a click is more than 350 ms after the preceding first click, it is treated as a new first click and attacks normally.

## Build requirements

- JDK 25
- Gradle 9.8.2 or compatible Gradle 9.x
- Fabric Loader 0.20.1+
- Minecraft 26.2
- Fabric API 0.161.2+26.2

Run `gradle build`. The jar will be in `build/libs/`.

This source project has not been compiled or tested in-game in this environment. It uses Fabric's `ClientPreAttackCallback` to cancel the second click and the 26.2 `PlayerInventory.setSelectedSlot(2)` API.
