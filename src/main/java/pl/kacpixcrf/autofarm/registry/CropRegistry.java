package pl.kacpixcrf.autofarm.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class CropRegistry {
    private static final Map<Block, Item> CROP_TO_SEED = new HashMap<>();

    static {
        registerBase();
        registerOptionalCrops();
    }

    private static void registerBase() {
        register(Blocks.WHEAT, Items.WHEAT_SEEDS);
        register(Blocks.CARROTS, Items.CARROT);
        register(Blocks.POTATOES, Items.POTATO);
        register(Blocks.BEETROOTS, Items.BEETROOT_SEEDS);
        register(Blocks.NETHER_WART, Items.NETHER_WART);
        register(Blocks.COCOA, Items.COCOA_BEANS);
        register(Blocks.MELON_STEM, Items.MELON_SEEDS);
        register(Blocks.ATTACHED_MELON_STEM, Items.MELON_SEEDS);
        register(Blocks.PUMPKIN_STEM, Items.PUMPKIN_SEEDS);
        register(Blocks.ATTACHED_PUMPKIN_STEM, Items.PUMPKIN_SEEDS);
        register(Blocks.TORCHFLOWER_CROP, Items.TORCHFLOWER_SEEDS);
        register(Blocks.PITCHER_CROP, Items.PITCHER_POD);

        register(Blocks.OAK_LOG, Items.OAK_SAPLING);
        register(Blocks.SPRUCE_LOG, Items.SPRUCE_SAPLING);
        register(Blocks.BIRCH_LOG, Items.BIRCH_SAPLING);
        register(Blocks.JUNGLE_LOG, Items.JUNGLE_SAPLING);
        register(Blocks.ACACIA_LOG, Items.ACACIA_SAPLING);
        register(Blocks.DARK_OAK_LOG, Items.DARK_OAK_SAPLING);
        register(Blocks.MANGROVE_LOG, Items.MANGROVE_PROPAGULE);
        register(Blocks.CHERRY_LOG, Items.CHERRY_SAPLING);

        register(Blocks.CRIMSON_STEM, Items.CRIMSON_FUNGUS);
        register(Blocks.WARPED_STEM, Items.WARPED_FUNGUS);

        register(Blocks.OAK_SAPLING, Items.OAK_SAPLING);
        register(Blocks.SPRUCE_SAPLING, Items.SPRUCE_SAPLING);
        register(Blocks.BIRCH_SAPLING, Items.BIRCH_SAPLING);
        register(Blocks.JUNGLE_SAPLING, Items.JUNGLE_SAPLING);
        register(Blocks.ACACIA_SAPLING, Items.ACACIA_SAPLING);
        register(Blocks.DARK_OAK_SAPLING, Items.DARK_OAK_SAPLING);
        register(Blocks.MANGROVE_PROPAGULE, Items.MANGROVE_PROPAGULE);
        register(Blocks.CHERRY_SAPLING, Items.CHERRY_SAPLING);
        register(Blocks.CRIMSON_FUNGUS, Items.CRIMSON_FUNGUS);
        register(Blocks.WARPED_FUNGUS, Items.WARPED_FUNGUS);
    }

    private static void registerOptionalCrops() {
        registerOptional("poplar_log", "poplar_sapling");
        registerOptional("poplar_sapling", "poplar_sapling");
    }

    private static void register(Block block, Item item) {
        CROP_TO_SEED.put(block, item);
    }

    private static void registerOptional(String blockId, String itemId) {
        Optional<Block> block = BuiltInRegistries.BLOCK.getOptional(Identifier.fromNamespaceAndPath("minecraft", blockId));
        Optional<Item> item = BuiltInRegistries.ITEM.getOptional(Identifier.fromNamespaceAndPath("minecraft", itemId));
        if (block.isPresent() && item.isPresent()) {
            CROP_TO_SEED.put(block.get(), item.get());
        }
    }

    public static Item getSeed(Block block) {
        return CROP_TO_SEED.get(block);
    }

    private CropRegistry() {}
}
