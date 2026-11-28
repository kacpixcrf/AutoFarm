package pl.kacpixcrf.autofarm.modes;

import net.minecraft.client.player.LocalPlayer;

public final class SneakMode {
    private SneakMode() {}

    public static boolean shouldCancel(LocalPlayer player) {
        return player.isCrouching();
    }
}
