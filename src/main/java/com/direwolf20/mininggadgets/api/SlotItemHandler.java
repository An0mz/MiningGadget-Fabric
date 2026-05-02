package com.direwolf20.mininggadgets.api;

import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/**
 * A slot backed by IItemHandler instead of vanilla Container.
 * Replaces NeoForge's SlotItemHandler.
 */
public class SlotItemHandler extends Slot {
    private final IItemHandler itemHandler;
    private final int handlerSlot;

    public SlotItemHandler(IItemHandler itemHandler, int slot, int x, int y) {
        super(new ItemHandlerContainer(itemHandler), slot, x, y);
        this.itemHandler = itemHandler;
        this.handlerSlot = slot;
    }

    public IItemHandler getItemHandler() {
        return itemHandler;
    }

    public int getSlotIndex() {
        return handlerSlot;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return itemHandler.isItemValid(handlerSlot, stack);
    }

    @Override
    public ItemStack getItem() {
        return itemHandler.getStackInSlot(handlerSlot);
    }

    @Override
    public void set(ItemStack stack) {
        if (itemHandler instanceof IItemHandlerModifiable mod) {
            mod.setStackInSlot(handlerSlot, stack);
        }
        setChanged();
    }

    @Override
    public ItemStack remove(int amount) {
        return itemHandler.extractItem(handlerSlot, amount, false);
    }

    @Override
    public boolean hasItem() {
        return !getItem().isEmpty();
    }

    @Override
    public int getMaxStackSize() {
        return itemHandler.getSlotLimit(handlerSlot);
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return Math.min(getMaxStackSize(), stack.getMaxStackSize());
    }
}

