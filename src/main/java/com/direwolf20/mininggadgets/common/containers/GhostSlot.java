package com.direwolf20.mininggadgets.common.containers;

import com.direwolf20.mininggadgets.api.IItemHandler;
import com.direwolf20.mininggadgets.api.SlotItemHandler;
import com.direwolf20.mininggadgets.common.items.MiningGadget;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import org.jetbrains.annotations.NotNull;

public class GhostSlot extends SlotItemHandler {
    public GhostSlot(IItemHandler itemHandler, int index, int xPosition, int yPosition) {
        super(itemHandler, index, xPosition, yPosition);
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public void set(@NotNull ItemStack stack) {
        super.set(stack);
    }

    @Override
    public boolean mayPickup(Player player) {
        return false;
    }


    @Override
    public void onTake(Player thePlayer, ItemStack stack) {
    }

    @Override
    public boolean mayPlace(@NotNull ItemStack stack) {
        return !(stack.getItem() instanceof MiningGadget);
    }

    @Override
    public int getMaxStackSize(@NotNull ItemStack stack) {
        return 1;
    }
}
