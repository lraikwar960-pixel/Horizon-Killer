# The Launcher Killer

A low-RAM Android Minecraft launcher/manager project for older devices.

## Current features
- Low-RAM-first native Android UI
- Minecraft Bedrock launcher button for the installed official app
- Add-on/resource-pack/shader-file picker using Android's official document picker
- Send selected supported files to the installed Minecraft app
- Skin (.png) picker and Minecraft hand-off attempt
- Saved low-RAM/background-work profile
- FPS/graphics assistant preset for 2 GB-class devices
- Device diagnostics
- App settings shortcut
- Java Edition integration foundation: detects an installed PojavLauncher engine and can hand off to it
- GitHub Actions APK build

## Important Bedrock limits
The Launcher Killer does not patch, inject code into, or bypass Minecraft. Bedrock add-ons/resource packs are handled through supported file-import/open mechanisms. Shader support depends on the Minecraft version and rendering system; the launcher cannot guarantee arbitrary third-party shader injection.

## Java Edition
The project does not bundle Minecraft or bypass account/licensing requirements. The current build adds the Java Edition integration point and can hand off to an installed PojavLauncher engine. A self-contained Java engine still requires the runtime, version management, Microsoft authentication, libraries/assets, LWJGL/renderer integration, and touch controls to be integrated into this project.

## Build
GitHub Actions builds the debug APK.
