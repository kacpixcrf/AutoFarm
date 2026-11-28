package pl.kacpixcrf.autofarm.core.handlers;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import pl.kacpixcrf.autofarm.config.ConfigManager;
import pl.kacpixcrf.autofarm.core.ReplantTarget;
import pl.kacpixcrf.autofarm.registry.BlockSets;

public final class NetherHandler {
    private NetherHandler() {}

    public static ReplantTarget validateWart(ClientLevel level, BlockPos pos) {
        BlockPos below = pos.below();
        if (!level.getBlockState(below).is(Blocks.SOUL_SAND)) return null;
        return new ReplantTarget(below, Direction.UP);
    }

    public static ReplantTarget validateFungi(ClientLevel level, BlockPos pos, Block block) {
        if (!ConfigManager.replantSaplings) return null;
        BlockPos below = pos.below();
        if (!BlockSets.VALID_NETHER_GROUNDS.contains(level.getBlockState(below).getBlock())) return null;
        return new ReplantTarget(below, Direction.UP);
    }
}
