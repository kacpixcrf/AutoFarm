package pl.kacpixcrf.autofarm.network;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public final class PacketSender {
    private PacketSender() {}

    public static void sendPlacePacket(LocalPlayer player, int seedSlot, BlockPos supportPos, Direction facingForHit) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.gameMode == null || mc.getConnection() == null) return;

        int prevSelected = player.getInventory().getSelectedSlot();
        boolean slotChanged = prevSelected != seedSlot;

        if (slotChanged) {
            player.getInventory().setSelectedSlot(seedSlot);
            mc.getConnection().send(new ServerboundSetCarriedItemPacket(seedSlot));
        }

        BlockHitResult hitResult = new BlockHitResult(Vec3.atCenterOf(supportPos), facingForHit, supportPos, false);
        mc.gameMode.useItemOn(player, InteractionHand.MAIN_HAND, hitResult);

        if (slotChanged) {
            player.getInventory().setSelectedSlot(prevSelected);
            mc.getConnection().send(new ServerboundSetCarriedItemPacket(prevSelected));
        }
    }
}
