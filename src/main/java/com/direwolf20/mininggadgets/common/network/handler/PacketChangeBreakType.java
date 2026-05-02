package com.direwolf20.mininggadgets.common.network.handler;

import com.direwolf20.mininggadgets.common.items.MiningGadget;
import com.direwolf20.mininggadgets.common.items.gadget.MiningProperties;
import com.direwolf20.mininggadgets.common.network.data.ChangeBreakTypePayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class PacketChangeBreakType {
    public static final PacketChangeBreakType INSTANCE = new PacketChangeBreakType();

    public static PacketChangeBreakType get() {
        return INSTANCE;
    }

    public void handle(final ChangeBreakTypePayload payload, final ServerPlayNetworking.Context context) {
        context.server().execute(() -> {
            Player player = context.player();
            ItemStack stack = MiningGadget.getGadget(player);
            MiningProperties.nextBreakType(stack);
        });
    }
}
