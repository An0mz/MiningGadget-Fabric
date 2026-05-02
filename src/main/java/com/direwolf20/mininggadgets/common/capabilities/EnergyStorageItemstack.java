package com.direwolf20.mininggadgets.common.capabilities;

import com.direwolf20.mininggadgets.api.IEnergyStorage;
import net.minecraft.world.item.ItemStack;
import team.reborn.energy.api.base.SimpleEnergyItem;

/**
 * Energy storage backed by Team Reborn Energy's item data component (team_reborn_energy:energy).
 */
public class EnergyStorageItemstack implements IEnergyStorage {
    protected final ItemStack itemStack;
    protected int energy;
    protected int capacity;
    protected int maxReceive;
    protected int maxExtract;

    public EnergyStorageItemstack(int capacity, ItemStack itemStack) {
        this.capacity = getMaxCapacity(itemStack, capacity);
        this.maxReceive = Integer.MAX_VALUE;
        this.maxExtract = Integer.MAX_VALUE;
        this.itemStack = itemStack;
        this.energy = (int) Math.min(SimpleEnergyItem.getStoredEnergyUnchecked(itemStack), Integer.MAX_VALUE);
    }

    public void setEnergy(int energy) {
        this.energy = energy;
        SimpleEnergyItem.setStoredEnergyUnchecked(itemStack, energy);
    }

    private static int getMaxCapacity(ItemStack stack, int capacity) {
        if (stack.getItem() instanceof SimpleEnergyItem sei) {
            return (int) Math.min(sei.getEnergyCapacity(stack), Integer.MAX_VALUE);
        }
        return capacity;
    }

    public void updatedMaxEnergy(int max) {
        this.capacity = max;
        this.energy = Math.min(max, this.energy);
        SimpleEnergyItem.setStoredEnergyUnchecked(itemStack, this.energy);
    }

    @Override
    public int receiveEnergy(int maxReceive, boolean simulate) {
        if (!canReceive()) return 0;

        int energyReceived = Math.min(capacity - energy, Math.min(this.maxReceive, maxReceive));
        if (!simulate) {
            energy += energyReceived;
            SimpleEnergyItem.setStoredEnergyUnchecked(itemStack, energy);
        }
        return energyReceived;
    }

    @Override
    public int extractEnergy(int maxExtract, boolean simulate) {
        if (!canExtract()) return 0;

        int energyExtracted = Math.min(energy, Math.min(this.maxExtract, maxExtract));
        if (!simulate) {
            energy -= energyExtracted;
            SimpleEnergyItem.setStoredEnergyUnchecked(itemStack, energy);
        }
        return energyExtracted;
    }

    @Override
    public int getEnergyStored() {
        return (int) Math.min(SimpleEnergyItem.getStoredEnergyUnchecked(itemStack), Integer.MAX_VALUE);
    }

    @Override
    public int getMaxEnergyStored() {
        return capacity;
    }

    @Override
    public boolean canExtract() {
        return this.maxExtract > 0;
    }

    @Override
    public boolean canReceive() {
        return this.maxReceive > 0;
    }
}
