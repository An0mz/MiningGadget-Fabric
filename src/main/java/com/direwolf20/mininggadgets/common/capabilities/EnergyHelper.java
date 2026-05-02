package com.direwolf20.mininggadgets.common.capabilities;

import com.direwolf20.mininggadgets.common.items.MiningGadget;
import com.direwolf20.mininggadgets.setup.ModConfig;
import net.minecraft.world.item.ItemStack;

import org.jetbrains.annotations.NotNull;

/**
 * Utility class for getting item energy storage.
 * Replaces NeoForge's stack.getCapability(Capabilities.EnergyStorage.ITEM) calls.
 */
public class EnergyHelper {

    /**
     * Returns an IEnergyStorage for the given ItemStack if it is a MiningGadget.
     * Returns null otherwise.
     */
    @NotNull
    public static EnergyStorageItemstack getEnergyStorage(ItemStack stack) {
        if (!(stack.getItem() instanceof MiningGadget gadget)) {
            return null;
        }
        return new EnergyStorageItemstack(gadget.getEnergyMax(), stack);
    }
}

