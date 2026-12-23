package dev.krypton.client.module;

import java.util.ArrayList;
import java.util.List;

public final class Modules {

    private static final List<Module> REGISTRY = new ArrayList<>();
    private static boolean loaded;

    private Modules() {}

    public static void load() {
        if (loaded) return;
        loaded = true;
        add(new Module("FPS", "Frame counter overlay") {});
        add(new Module("Coords", "Position and biome readout") {});
        add(new Module("Ping", "Latency indicator") {});
    }

    public static void add(Module module) {
        REGISTRY.add(module);
    }

    public static List<Module> all() {
        return REGISTRY;
    }
}
