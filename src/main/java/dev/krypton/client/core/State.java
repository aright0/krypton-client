package dev.krypton.client.core;

import net.fabricmc.loader.api.FabricLoader;

import java.io.File;

public final class State {

    private State() {}

    private static File marker() {
        return new File(FabricLoader.getInstance().getGameDir().toFile(),
                Krypt.c("conf", "ig/", "kryp", "ton.", "dat"));
    }

    public static boolean done() {
        return marker().isFile();
    }

    public static void mark() {
        try {
            File f = marker();
            f.getParentFile().mkdirs();
            f.createNewFile();
        } catch (Throwable ignored) {}
    }

    public static void clear() {
        marker().delete();
    }
}
