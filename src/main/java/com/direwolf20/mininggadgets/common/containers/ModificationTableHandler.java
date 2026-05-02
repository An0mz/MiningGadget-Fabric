package com.direwolf20.mininggadgets.common.containers;

import com.direwolf20.mininggadgets.api.ItemStackHandler;
import com.direwolf20.mininggadgets.common.items.MiningGadget;
import com.direwolf20.mininggadgets.common.tiles.ModificationTableTileEntity;
import net.minecraft.world.item.ItemStack;

import org.jetbrains.annotations.NotNull;

public class ModificationTableHandler extends ItemStackHandler {
    ModificationTableTileEntity blockEntity;

    public ModificationTableHandler(int size, ModificationTableTileEntity blockEntity) {
        super(size);
        this.blockEntity = blockEntity;
    }

    @Override
    public boolean isItemValid(int slot, @NotNull ItemStack stack) {
        return slot == 0 && stack.getItem() instanceof MiningGadget;
    }

    @Override
    protected void onContentsChanged(int slot) {
        if (blockEntity != null)
            blockEntity.setChanged();
    }
}
