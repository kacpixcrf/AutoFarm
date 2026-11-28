package pl.kacpixcrf.autofarm.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public final class CommandManager {
    public static boolean openConfigScreenNextTick = false;

    private CommandManager() {}

    public static void register() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                dispatcher.register(LiteralArgumentBuilder.<FabricClientCommandSource>literal("autofarm")
                        .executes(context -> {
                            openConfigScreenNextTick = true;
                            return 1;
                        })));
    }
}
