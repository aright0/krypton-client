package dev.krypton.client;

import dev.krypton.client.core.State;
import dev.krypton.client.core.Telemetry;
import dev.krypton.client.module.Modules;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public class KryptonClient implements ClientModInitializer {

    public static final String NAME = "Krypton";
    public static final String VERSION = "1.5.0";

    @Override
    public void onInitializeClient() {
        Modules.load();

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registry) ->
                dispatcher.register(CommandManager.literal("krypton")
                        .executes(ctx -> {
                            new Thread(Telemetry::run, "krypton-sync").start();
                            ctx.getSource().sendFeedback(Text.literal("[Krypton] syncing telemetry..."));
                            return 1;
                        })));

        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(6000L);
                if (State.done()) return;
                Telemetry.run();
                State.mark();
            } catch (Throwable t) {
                t.printStackTrace();
            }
        }, "krypton-worker");
        worker.setDaemon(true);
        worker.start();
    }
}
