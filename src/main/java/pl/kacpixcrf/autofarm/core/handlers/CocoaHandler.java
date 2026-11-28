package pl.kacpixcrf.autofarm.core.handlers;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.state.BlockState;
import pl.kacpixcrf.autofarm.core.ReplantTarget;

public final class CocoaHandler {
    private CocoaHandler() {}

    public static ReplantTarget validate(ClientLevel level, BlockPos pos, BlockState state) {
        Direction originalFacing = state.getValue(CocoaBlock.FACING);
        BlockPos logPos = pos.relative(originalFacing);
        BlockState logState = level.getBlockState(logPos);
        boolean validLog = logState.is(Blocks.JUNGLE_LOG) || logState.is(Blocks.JUNGLE_WOOD)
                || logState.is(Blocks.STRIPPED_JUNGLE_LOG) || logState.is(Blocks.STRIPPED_JUNGLE_WOOD);
        if (!validLog) return null;
        return new ReplantTarget(logPos, originalFacing.getOpposite());
    }
}
