package pl.kacpixcrf.autofarm.utils;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import pl.kacpixcrf.autofarm.constants.InventoryConstants;

public final class InventoryUtils {
    private InventoryUtils() {}

    public static int findSeedInHotbar(LocalPlayer player, Item seedItem) {
        Inventory inventory = player.getInventory();
        for (int i = 0; i < InventoryConstants.HOTBAR_SIZE; i++) {
            ItemStack stack = inventory.getItem(i);
            if (!stack.isEmpty() && stack.getItem() == seedItem) {
                return i;
            }
        }
        return -1;
    }

    public static void shrinkItem(LocalPlayer player, int slot) {
        player.getInventory().getItem(slot).shrink(1);
    }
}
