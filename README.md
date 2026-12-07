# Cobweb Head Rotation (Fabric 1.21.11)

Client-side Fabric mod. When the local player selects a cobweb in the active hotbar slot, the rendered player head is rotated by 180 degrees. Switching to any other item restores the normal head pose on the next render because the normal model angles are recalculated each frame.

## Build

Requires JDK 21 and Gradle 8.14+ (or a compatible Gradle installation), plus internet access to resolve Fabric Loom/Minecraft dependencies:

```sh
gradle build
```

The jar will be in `build/libs/`.

## Install

Put the built `CobwebHeadRotation-Fabric-1.21.11-1.0.0.jar` in the Minecraft `mods` folder alongside Fabric Loader. No Fabric API dependency is used.

## Important limitation

This is a client-rendering effect. It changes the local player's rendered model only; it does not send a spoofed head rotation to a multiplayer server, so other players are not guaranteed to see it. The 1.21.11 mappings/API signature should be verified by compiling against the exact Fabric toolchain used by the player.
