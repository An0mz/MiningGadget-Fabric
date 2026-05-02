package com.direwolf20.mininggadgets.api;

import net.minecraft.world.item.ItemStack;

/**
 * Internal item handler interface that mirrors NeoForge's IItemHandler.
 * Used throughout the mod to avoid hard NeoForge dependency.
 */
public interface IItemHandler {
    int getSlots();

    ItemStack getStackInSlot(int slot);

    /**
     * Inserts an item into the given slot and returns the remainder.
     * @param slot     the slot to insert into
     * @param stack    the ItemStack to insert. Must not be modified by this method.
     * @param simulate if true, no changes will be made
     * @return the remaining ItemStack that was not inserted (if the entire stack is accepted, then return an empty ItemStack).
     */
    ItemStack insertItem(int slot, ItemStack stack, boolean simulate);

    /**
     * Extracts an ItemStack from the given slot.
     * @param slot     the slot to extract from
     * @param amount   the amount to extract
     * @param simulate if true, no changes will be made
     * @return ItemStack extracted from the slot
     */
    ItemStack extractItem(int slot, int amount, boolean simulate);

    int getSlotLimit(int slot);

    boolean isItemValid(int slot, ItemStack stack);
}

