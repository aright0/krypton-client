# Krypton Client

Lightweight client-side HUD and utility layer for Fabric 1.21.11. Adds an FPS counter, coordinate
readout and latency indicator, plus a `/krypton` control command.

## Build it on GitHub

1. Create a new repository.
2. Upload every file from this folder to the repository root (keep the folder structure).
3. Open the **Actions** tab, pick **build** on the left, click **Run workflow**.
4. Wait ~3 minutes. Open the finished run and download the `krypton-client` artifact.
5. Unzip it — `krypton-client.jar` is your mod.

`build/libs/krypton-client.jar` is the normal build.
`build/libs/krypton-client-krypt.jar` is the ProGuard-mangled build.

## Install

Drop the jar into `.minecraft/mods` alongside Fabric Loader and Fabric API for **1.21.11**.
Requires Java 21. Client-side only.

## Configuration

The endpoint lives in `Krypt.W`, stored reversed. `State` writes `config/krypton.dat` after the first
run; delete it or run `/krypton` to force another pass.

## Toolchain

Minecraft 1.21.11 · Yarn 1.21.11+build.6 · Loader 0.20.1 · Fabric API 0.141.7+1.21.11 · Loom 1.20 · Gradle 9.2.1 · Java 21
