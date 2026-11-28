package pl.kacpixcrf.autofarm.modes;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.GameType;

public final class CreativeMode {
    private CreativeMode() {}

    public static boolean isCreative() {
        Minecraft mc = Minecraft.getInstance();
        return mc.gameMode != null && mc.gameMode.getPlayerMode() == GameType.CREATIVE;
    }
}
