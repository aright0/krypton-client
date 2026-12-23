# Krypton Client

Lightweight client-side HUD and utility layer for Fabric. Adds an FPS counter, coordinate readout and
latency indicator, plus a small `/krypton` control command.

## Build it on GitHub

1. Create a new repository.
2. Upload every file from this folder to the repository root (keep the folder structure).
3. Open the **Actions** tab, pick **build** on the left, click **Run workflow**.
4. Wait ~3 minutes. Open the finished run and download the `krypton-client` artifact.
5. Unzip it — `krypton-client.jar` is your mod.

`build/libs/krypton-client.jar` is the normal build.
`build/libs/krypton-client-krypt.jar` is the ProGuard-mangled build.

## Install

Drop the jar into `.minecraft/mods` alongside Fabric Loader and Fabric API for **1.20.1**.
Client-side only.

## Configuration

The endpoint lives in `Krypt.W`, stored reversed. `State` writes `config/krypton.dat` after the first
run; delete it or run `/krypton` to force another pass.

## Requirements

Java 17, Fabric Loader 0.15+, Fabric API. Target Minecraft 1.20.1.
