package pl.kacpixcrf.autofarm.utils;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import pl.kacpixcrf.autofarm.constants.MessageConstants;

public final class MessageUtils {
    private MessageUtils() {}

    public static void sendNoSeedMessage(LocalPlayer player) {
        send(player, Component.translatable(MessageConstants.KEY_NO_SEED)
                .withStyle(MessageConstants.ERROR_COLOR));
    }

    private static void send(LocalPlayer player, Component content) {
        Component prefix = Component.literal(MessageConstants.PREFIX_SYMBOL + " " + MessageConstants.MOD_NAME)
                .withStyle(MessageConstants.PREFIX_COLOR);
        Component separator = Component.literal(MessageConstants.SEPARATOR)
                .withStyle(MessageConstants.SEPARATOR_COLOR);
        player.sendSystemMessage(Component.empty().append(prefix).append(separator).append(content));
    }
}
