package pl.kacpixcrf.autofarm.core.handlers;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import pl.kacpixcrf.autofarm.config.ConfigManager;
import pl.kacpixcrf.autofarm.core.ReplantTarget;
import pl.kacpixcrf.autofarm.registry.BlockSets;

public final class SaplingHandler {
    private SaplingHandler() {}

    public static ReplantTarget validate(ClientLevel level, BlockPos pos) {
        if (!ConfigManager.replantSaplings) return null;
        BlockPos below = pos.below();
        if (!BlockSets.VALID_OVERWORLD_SAPLING_GROUNDS.contains(level.getBlockState(below).getBlock())) return null;
        return new ReplantTarget(below, Direction.UP);
    }
}
