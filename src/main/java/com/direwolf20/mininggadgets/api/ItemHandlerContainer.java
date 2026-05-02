package com.direwolf20.mininggadgets.api;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * Bridges IItemHandler to vanilla Container interface for use with Slot.
 */
public class ItemHandlerContainer implements Container {
    private final IItemHandler handler;

    public ItemHandlerContainer(IItemHandler handler) {
        this.handler = handler;
    }

    public IItemHandler getHandler() {
        return handler;
    }

    @Override
    public int getContainerSize() {
        return handler.getSlots();
    }

    @Override
    public boolean isEmpty() {
        for (int i = 0; i < handler.getSlots(); i++) {
            if (!handler.getStackInSlot(i).isEmpty()) return false;
        }
        return true;
    }

    @Override
    public ItemStack getItem(int slot) {
        return handler.getStackInSlot(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        return handler.extractItem(slot, amount, false);
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        ItemStack stack = handler.getStackInSlot(slot);
        if (handler instanceof IItemHandlerModifiable mod) {
            mod.setStackInSlot(slot, ItemStack.EMPTY);
        }
        return stack;
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (handler instanceof IItemHandlerModifiable mod) {
            mod.setStackInSlot(slot, stack);
        }
    }

    @Override
    public void setChanged() {
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public void clearContent() {
        if (handler instanceof IItemHandlerModifiable mod) {
            for (int i = 0; i < mod.getSlots(); i++) {
                mod.setStackInSlot(i, ItemStack.EMPTY);
            }
        }
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return handler.isItemValid(slot, stack);
    }
}

