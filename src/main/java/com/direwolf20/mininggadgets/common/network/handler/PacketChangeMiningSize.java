package com.direwolf20.mininggadgets.common.network.handler;

import com.direwolf20.mininggadgets.common.items.MiningGadget;
import com.direwolf20.mininggadgets.common.network.data.ChangeMiningSizePayload;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class PacketChangeMiningSize {
    public static final PacketChangeMiningSize INSTANCE = new PacketChangeMiningSize();

    public static PacketChangeMiningSize get() {
        return INSTANCE;
    }

    public void handle(final ChangeMiningSizePayload payload, final ServerPlayNetworking.Context context) {
        context.server().execute(() -> {
            Player player = context.player();


            ItemStack stack = MiningGadget.getGadget(player);
            MiningGadget.changeRange(stack);
        });
    }
}
