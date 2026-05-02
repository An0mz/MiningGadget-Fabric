package com.direwolf20.mininggadgets.common.network.handler;

import com.direwolf20.mininggadgets.common.items.MiningGadget;
import com.direwolf20.mininggadgets.common.items.gadget.MiningProperties;
import com.direwolf20.mininggadgets.common.network.data.ToggleFiltersPayload;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class PacketToggleFilters {
    public static final PacketToggleFilters INSTANCE = new PacketToggleFilters();

    public static PacketToggleFilters get() {
        return INSTANCE;
    }

    public void handle(final ToggleFiltersPayload payload, final ServerPlayNetworking.Context context) {
        context.server().execute(() -> {
            Player player = context.player();

            ItemStack stack = MiningGadget.getGadget(player);
            MiningProperties.setWhitelist(stack, !MiningProperties.getWhiteList(stack));
        });
    }
}
