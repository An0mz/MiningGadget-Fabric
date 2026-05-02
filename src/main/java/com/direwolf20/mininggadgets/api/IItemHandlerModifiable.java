package com.direwolf20.mininggadgets.api;

import net.minecraft.world.item.ItemStack;

/**
 * Internal modifiable item handler interface that mirrors NeoForge's IItemHandlerModifiable.
 */
public interface IItemHandlerModifiable extends IItemHandler {
    void setStackInSlot(int slot, ItemStack stack);
}

