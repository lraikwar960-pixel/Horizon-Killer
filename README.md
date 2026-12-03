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
- Java instance-management foundation
- GitHub Actions APK build

## Important Bedrock limits
The Launcher Killer does not patch, inject code into, or bypass Minecraft. Bedrock add-ons/resource packs are handled through supported file-import/open mechanisms. Shader support depends on the Minecraft version and rendering system; the launcher cannot guarantee arbitrary third-party shader injection.

## Java Edition
The project does not bundle Minecraft or bypass account/licensing requirements. A complete Java runtime, version downloader, Microsoft authentication flow, libraries/assets, LWJGL/renderer integration, and touch controls are still engineering work before Java Edition can be a full launcher.

## Build
GitHub Actions builds the debug APK.
