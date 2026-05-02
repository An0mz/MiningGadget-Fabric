package com.direwolf20.mininggadgets.api;

/**
 * Internal energy storage interface that mirrors NeoForge's IEnergyStorage.
 * Used throughout the mod for item energy storage.
 */
public interface IEnergyStorage {
    int receiveEnergy(int maxReceive, boolean simulate);

    int extractEnergy(int maxExtract, boolean simulate);

    int getEnergyStored();

    int getMaxEnergyStored();

    boolean canExtract();

    boolean canReceive();
}

