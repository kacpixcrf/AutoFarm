package pl.kacpixcrf.autofarm.core.handlers;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import pl.kacpixcrf.autofarm.core.ReplantTarget;

public final class CropHandler {
    private CropHandler() {}

    public static ReplantTarget validate(ClientLevel level, BlockPos pos) {
        BlockPos below = pos.below();
        if (!level.getBlockState(below).is(Blocks.FARMLAND)) return null;
        return new ReplantTarget(below, Direction.UP);
    }
}
