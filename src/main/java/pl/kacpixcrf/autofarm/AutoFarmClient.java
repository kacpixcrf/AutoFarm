package pl.kacpixcrf.autofarm;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.client.player.ClientPlayerBlockBreakEvents;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import pl.kacpixcrf.autofarm.command.CommandManager;
import pl.kacpixcrf.autofarm.config.ConfigManager;
import pl.kacpixcrf.autofarm.core.ReplantManager;
import pl.kacpixcrf.autofarm.core.ReplantTarget;
import pl.kacpixcrf.autofarm.core.handlers.CocoaHandler;
import pl.kacpixcrf.autofarm.core.handlers.CropHandler;
import pl.kacpixcrf.autofarm.core.handlers.NetherHandler;
import pl.kacpixcrf.autofarm.core.handlers.SaplingHandler;
import pl.kacpixcrf.autofarm.core.handlers.TreeHandler;
import pl.kacpixcrf.autofarm.gui.AutoFarmConfigScreen;
import pl.kacpixcrf.autofarm.modes.CreativeMode;
import pl.kacpixcrf.autofarm.modes.SneakMode;
import pl.kacpixcrf.autofarm.registry.BlockSets;
import pl.kacpixcrf.autofarm.registry.CropRegistry;
import pl.kacpixcrf.autofarm.utils.InventoryUtils;
import pl.kacpixcrf.autofarm.utils.MessageUtils;

@Environment(EnvType.CLIENT)
public class AutoFarmClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        AutoFarm.LOGGER.info("AutoFarm (client) initialized.");
        ConfigManager.load();
        CommandManager.register();

        ClientPlayerBlockBreakEvents.AFTER.register((level, player, pos, state) -> {
            if (!ConfigManager.isEnabled) return;
            if (!(level instanceof ClientLevel clientLevel)) return;
            if (!(player instanceof LocalPlayer localPlayer)) return;
            if (SneakMode.shouldCancel(localPlayer)) return;

            Block block = state.getBlock();
            Item seedItem = CropRegistry.getSeed(block);
            if (seedItem == null) return;

            ReplantTarget target = resolveTarget(clientLevel, pos, block, state);
            if (target == null) return;

            boolean isCreative = CreativeMode.isCreative();
            int hotbarSlot = InventoryUtils.findSeedInHotbar(localPlayer, seedItem);

            if (hotbarSlot == -1) {
                if (!isCreative) {
                    MessageUtils.sendNoSeedMessage(localPlayer);
                }
                return;
            }

            ReplantManager.queueReplant(localPlayer, target, hotbarSlot, isCreative);
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ReplantManager.tick();
            if (CommandManager.openConfigScreenNextTick) {
                CommandManager.openConfigScreenNextTick = false;
                client.setScreenAndShow(new AutoFarmConfigScreen(null));
            }
        });
    }

    private static ReplantTarget resolveTarget(ClientLevel level, BlockPos pos, Block block, BlockState state) {
        if (BlockSets.OVERWORLD_LOGS.contains(block) || BlockSets.NETHER_STEMS.contains(block)) {
            return TreeHandler.validate(level, pos, block);
        }
        if (BlockSets.OVERWORLD_SAPLINGS.contains(block)) {
            return SaplingHandler.validate(level, pos);
        }
        if (BlockSets.NETHER_FUNGI.contains(block)) {
            return NetherHandler.validateFungi(level, pos, block);
        }
        if (block == Blocks.NETHER_WART) {
            return NetherHandler.validateWart(level, pos);
        }
        if (block == Blocks.COCOA) {
            return CocoaHandler.validate(level, pos, state);
        }
        return CropHandler.validate(level, pos);
    }
}
