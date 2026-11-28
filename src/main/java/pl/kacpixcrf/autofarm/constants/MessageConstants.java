package pl.kacpixcrf.autofarm.constants;

import net.minecraft.ChatFormatting;

public final class MessageConstants {
    public static final String MOD_NAME = "AutoFarm";
    public static final String PREFIX_SYMBOL = "\u2726";
    public static final String SEPARATOR = " \u203A ";

    public static final ChatFormatting PREFIX_COLOR = ChatFormatting.GOLD;
    public static final ChatFormatting SEPARATOR_COLOR = ChatFormatting.GRAY;
    public static final ChatFormatting SUCCESS_COLOR = ChatFormatting.GREEN;
    public static final ChatFormatting ERROR_COLOR = ChatFormatting.YELLOW;
    public static final ChatFormatting DISABLED_COLOR = ChatFormatting.RED;

    public static final String KEY_NO_SEED = "autofarm.message.no_seed";
    public static final String KEY_ENABLED = "autofarm.message.enabled";
    public static final String KEY_DISABLED = "autofarm.message.disabled";

    private MessageConstants() {}
}
