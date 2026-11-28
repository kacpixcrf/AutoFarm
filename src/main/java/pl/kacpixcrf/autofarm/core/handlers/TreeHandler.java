package pl.kacpixcrf.autofarm.core.handlers;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import pl.kacpixcrf.autofarm.config.ConfigManager;
import pl.kacpixcrf.autofarm.constants.TreeConstants;
import pl.kacpixcrf.autofarm.core.ReplantTarget;
import pl.kacpixcrf.autofarm.registry.BlockSets;

import java.util.Set;

public final class TreeHandler {
    private TreeHandler() {}

    public static ReplantTarget validate(ClientLevel level, BlockPos pos, Block block) {
        if (!ConfigManager.replantTrees) return null;

        boolean isNether = BlockSets.NETHER_STEMS.contains(block);
        Set<Block> logSet = isNether ? BlockSets.NETHER_STEMS : BlockSets.OVERWORLD_LOGS;
        Set<Block> validGrounds = isNether ? BlockSets.VALID_NETHER_GROUNDS : BlockSets.VALID_OVERWORLD_SAPLING_GROUNDS;

        BlockPos groundPos = findTreeBase(level, pos, logSet);
        if (groundPos == null) return null;

        if (!validGrounds.contains(level.getBlockState(groundPos).getBlock())) return null;
        if (!level.getBlockState(groundPos.above()).isAir()) return null;

        return new ReplantTarget(groundPos, Direction.UP);
    }

    private static BlockPos findTreeBase(ClientLevel level, BlockPos pos, Set<Block> logSet) {
        BlockPos current = pos.below();
        for (int i = 0; i < TreeConstants.MAX_TREE_SCAN_DEPTH; i++) {
            if (!logSet.contains(level.getBlockState(current).getBlock())) {
                return current;
            }
            current = current.below();
        }
        return null;
    }
}
