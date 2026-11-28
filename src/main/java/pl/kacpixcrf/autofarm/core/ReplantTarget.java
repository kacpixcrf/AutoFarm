package pl.kacpixcrf.autofarm.core;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public final class ReplantTarget {
    public final BlockPos supportPos;
    public final Direction facing;

    public ReplantTarget(BlockPos supportPos, Direction facing) {
        this.supportPos = supportPos;
        this.facing = facing;
    }
}
