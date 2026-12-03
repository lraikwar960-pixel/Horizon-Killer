# Minecraft Java Android Port — Build

This branch targets a real Android compatibility port for Minecraft: Java Edition.

The runtime layer is built from the open-source Amethyst Android project, which is a successor/fork in the PojavLauncher family and provides the Java runtime, OpenGL/LWJGL compatibility, input, audio and native Android integration required to run Java Edition on Android.

This repository does not contain Mojang's proprietary game code, assets, authentication data or bundled Minecraft copies. A user must provide Minecraft files they are legally entitled to use.

## Build

The GitHub Actions workflow builds the runtime and publishes:

`Minecraft-Java-Port-debug.apk`

as a workflow artifact.

## Device target

The project is being optimized around Android 11+ and low-memory Android devices. A 2 GB device may require low render distance and other conservative settings.

## Audio

Lobby/background music requested for this project is disabled where controlled by this project. Minecraft's own game audio remains controlled by the runtime/game settings.

## Important

This is an Android Java Edition compatibility port/runtime, not a clean-room rewrite of Minecraft and not a copy of Mojang's proprietary source.
