package pl.kacpixcrf.autofarm.core;

import net.minecraft.client.player.LocalPlayer;
import pl.kacpixcrf.autofarm.constants.AutoFarmConstants;
import pl.kacpixcrf.autofarm.network.PacketSender;
import pl.kacpixcrf.autofarm.utils.InventoryUtils;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public final class ReplantManager {
    private static final Deque<ReplantTask> TASKS = new ArrayDeque<>();

    private ReplantManager() {}

    public static void queueReplant(LocalPlayer player, ReplantTarget target, int seedSlot, boolean isCreative) {
        TASKS.addLast(new ReplantTask(AutoFarmConstants.DEFAULT_REPLANT_DELAY,
                () -> executeReplant(player, target, seedSlot, isCreative)));
    }

    public static void tick() {
        Iterator<ReplantTask> iterator = TASKS.iterator();
        while (iterator.hasNext()) {
            ReplantTask task = iterator.next();
            task.ticksLeft--;
            if (task.ticksLeft <= 0) {
                task.task.run();
                iterator.remove();
            }
        }
    }

    private static void executeReplant(LocalPlayer player, ReplantTarget target, int seedSlot, boolean isCreative) {
        PacketSender.sendPlacePacket(player, seedSlot, target.supportPos, target.facing);
        if (!isCreative) {
            InventoryUtils.shrinkItem(player, seedSlot);
        }
    }
}
