package com.direwolf20.mininggadgets.common.network.handler;

import com.direwolf20.mininggadgets.common.containers.FilterContainer;
import com.direwolf20.mininggadgets.common.containers.handlers.DataComponentHandler;
import com.direwolf20.mininggadgets.common.items.MiningGadget;
import com.direwolf20.mininggadgets.common.network.data.OpenFilterContainerPayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

import org.jetbrains.annotations.NotNull;

public class PacketOpenFilterContainer {
    public static final PacketOpenFilterContainer INSTANCE = new PacketOpenFilterContainer();

    public static PacketOpenFilterContainer get() {
        return INSTANCE;
    }

    public void handle(final OpenFilterContainerPayload payload, final ServerPlayNetworking.Context context) {
        context.server().execute(() -> {
            Player player = context.player();
            if (player.containerMenu == null) return;

            ItemStack stack = MiningGadget.getGadget(player);
            if (stack.isEmpty()) return;

            DataComponentHandler ghostInventory = new DataComponentHandler(stack, 30);

            // Fabric uses ExtendedScreenHandlerFactory to pass extra data to client
            player.openMenu(new ExtendedScreenHandlerFactory<ItemStack>() {
                @Override
                public ItemStack getScreenOpeningData(ServerPlayer player) {
                    return stack;
                }

                @Override
                public Component getDisplayName() {
                    return Component.empty();
                }

                @NotNull
                @Override
                public AbstractContainerMenu createMenu(int syncId, Inventory inventory, Player p) {
                    return new FilterContainer(syncId, inventory, ghostInventory);
                }
            });
        });
    }
}
