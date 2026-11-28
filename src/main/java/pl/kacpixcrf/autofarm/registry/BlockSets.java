package pl.kacpixcrf.autofarm.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class BlockSets {
    public static final Set<Block> OVERWORLD_LOGS;
    public static final Set<Block> NETHER_STEMS;
    public static final Set<Block> OVERWORLD_SAPLINGS;
    public static final Set<Block> NETHER_FUNGI;
    public static final Set<Block> VALID_OVERWORLD_SAPLING_GROUNDS;
    public static final Set<Block> VALID_NETHER_GROUNDS;

    static {
        Set<Block> logs = new LinkedHashSet<Block>(List.of(
                Blocks.OAK_LOG, Blocks.SPRUCE_LOG, Blocks.BIRCH_LOG,
                Blocks.JUNGLE_LOG, Blocks.ACACIA_LOG, Blocks.DARK_OAK_LOG,
                Blocks.MANGROVE_LOG, Blocks.CHERRY_LOG
        ));
        addOptional(logs, "poplar_log");
        OVERWORLD_LOGS = Collections.unmodifiableSet(logs);

        NETHER_STEMS = Set.of(Blocks.CRIMSON_STEM, Blocks.WARPED_STEM);

        Set<Block> saplings = new LinkedHashSet<Block>(List.of(
                Blocks.OAK_SAPLING, Blocks.SPRUCE_SAPLING, Blocks.BIRCH_SAPLING,
                Blocks.JUNGLE_SAPLING, Blocks.ACACIA_SAPLING, Blocks.DARK_OAK_SAPLING,
                Blocks.MANGROVE_PROPAGULE, Blocks.CHERRY_SAPLING
        ));
        addOptional(saplings, "poplar_sapling");
        OVERWORLD_SAPLINGS = Collections.unmodifiableSet(saplings);

        NETHER_FUNGI = Set.of(Blocks.CRIMSON_FUNGUS, Blocks.WARPED_FUNGUS);

        VALID_OVERWORLD_SAPLING_GROUNDS = Set.of(
                Blocks.DIRT, Blocks.GRASS_BLOCK, Blocks.PODZOL, Blocks.COARSE_DIRT,
                Blocks.ROOTED_DIRT, Blocks.MUD, Blocks.MYCELIUM, Blocks.MOSS_BLOCK,
                Blocks.MUDDY_MANGROVE_ROOTS
        );

        VALID_NETHER_GROUNDS = Set.of(
                Blocks.CRIMSON_NYLIUM, Blocks.WARPED_NYLIUM, Blocks.NETHERRACK,
                Blocks.SOUL_SOIL, Blocks.DIRT, Blocks.GRASS_BLOCK, Blocks.PODZOL,
                Blocks.COARSE_DIRT, Blocks.ROOTED_DIRT, Blocks.MUD,
                Blocks.MYCELIUM, Blocks.MOSS_BLOCK
        );
    }

    private static void addOptional(Set<Block> set, String id) {
        BuiltInRegistries.BLOCK.getOptional(Identifier.fromNamespaceAndPath("minecraft", id))
                .ifPresent(set::add);
    }

    private BlockSets() {}
}
