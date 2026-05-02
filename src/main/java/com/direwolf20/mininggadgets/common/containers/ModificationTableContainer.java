package com.direwolf20.mininggadgets.common.containers;

import com.direwolf20.mininggadgets.api.IItemHandler;
import com.direwolf20.mininggadgets.api.InvWrapper;
import com.direwolf20.mininggadgets.api.SlotItemHandler;
import com.direwolf20.mininggadgets.common.items.MiningGadget;
import com.direwolf20.mininggadgets.common.items.UpgradeCard;
import com.direwolf20.mininggadgets.common.items.upgrade.Upgrade;
import com.direwolf20.mininggadgets.common.items.upgrade.UpgradeTools;
import com.direwolf20.mininggadgets.common.tiles.ModificationTableTileEntity;
import com.direwolf20.mininggadgets.setup.Registration;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.ArrayList;
import java.util.List;

public class ModificationTableContainer extends AbstractContainerMenu {

    /** Extra data codec for Fabric's ExtendedScreenHandlerType */
    public static final StreamCodec<RegistryFriendlyByteBuf, BlockPos> EXTRA_DATA_CODEC =
            BlockPos.STREAM_CODEC.cast();

    private BlockEntity tileEntity;
    private IItemHandler playerInventory;
    private List<Upgrade> upgradesCache = new ArrayList<>();

    /** Fabric client-side constructor (called when server sends BlockPos) */
    public ModificationTableContainer(int windowId, Inventory playerInventory, BlockPos pos) {
        super(Registration.MODIFICATIONTABLE_CONTAINER.get(), windowId);
        Level level = net.minecraft.client.Minecraft.getInstance().level;
        this.tileEntity = level != null ? level.getBlockEntity(pos) : null;
        this.playerInventory = new InvWrapper(playerInventory);

        setupContainerSlots();
        layoutPlayerInventorySlots(8, 84);
    }

    public ModificationTableContainer(int windowId, Level world, BlockPos pos, Inventory playerInventory) {
        super(Registration.MODIFICATIONTABLE_CONTAINER.get(), windowId);
        this.tileEntity = world.getBlockEntity(pos);
        this.playerInventory = new InvWrapper(playerInventory);

        setupContainerSlots();
        layoutPlayerInventorySlots(10, 70);
    }

    @Override
    public boolean stillValid(Player playerIn) {
        return tileEntity != null && stillValid(ContainerLevelAccess.create(tileEntity.getLevel(), tileEntity.getBlockPos()), playerIn, Registration.MODIFICATION_TABLE.get());
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        // Return any items left in the tile entity slots back to the player when the screen closes
        if (!player.level().isClientSide && tileEntity instanceof ModificationTableTileEntity te) {
            for (int i = 0; i < te.handler.getSlots(); i++) {
                ItemStack stack = te.handler.extractItem(i, Integer.MAX_VALUE, false);
                if (!stack.isEmpty()) {
                    if (!player.getInventory().add(stack)) {
                        player.drop(stack, false);
                    }
                }
            }
        }
    }

    private void setupContainerSlots() {
        if (tileEntity instanceof ModificationTableTileEntity te) {
            addSlot(new WatchedSlot(te.handler, 0, -16, 84, this::updateUpgradeCache));
        }
    }

    private void updateUpgradeCache(int index) {
        ItemStack stack = this.getSlot(index).getItem();
        if ((stack.isEmpty() && !upgradesCache.isEmpty()) || !(stack.getItem() instanceof MiningGadget)) {
            upgradesCache.clear();
            return;
        }
        upgradesCache.clear();
        upgradesCache = UpgradeTools.getUpgrades(stack);
    }

    public List<Upgrade> getUpgradesCache() {
        return upgradesCache;
    }

    public BlockEntity getTE() {
        return this.tileEntity;
    }

    private int addSlotRange(IItemHandler handler, int index, int x, int y, int amount, int dx) {
        for (int i = 0; i < amount; i++) {
            addSlot(new SlotItemHandler(handler, index, x, y));
            x += dx;
            index++;
        }
        return index;
    }

    private int addSlotBox(IItemHandler handler, int index, int x, int y, int horAmount, int dx, int verAmount, int dy) {
        for (int j = 0; j < verAmount; j++) {
            index = addSlotRange(handler, index, x, y, horAmount, dx);
            y += dy;
        }
        return index;
    }

    private void layoutPlayerInventorySlots(int leftCol, int topRow) {
        // Player inventory
        addSlotBox(playerInventory, 9, leftCol, topRow, 9, 18, 3, 18);

        // Hotbar
        topRow += 58;
        addSlotRange(playerInventory, 0, leftCol, topRow, 9, 18);
    }

    @Override
    public ItemStack quickMoveStack(Player playerIn, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            itemstack = stack.copy();
            if (index == 0) {
                if (!this.moveItemStackTo(stack, 1, this.getItems().size(), true)) {
                    return ItemStack.EMPTY;
                }
                slot.onQuickCraft(stack, itemstack);
            } else {
                if (stack.getItem() instanceof MiningGadget) {
                    if (!this.moveItemStackTo(stack, 0, 1, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (stack.getItem() instanceof UpgradeCard) {
                    if (ModificationTableCommands.insertButton(this, stack)) {
                        int maxSize = Math.min(slot.getMaxStackSize(), stack.getMaxStackSize());
                        int remove = maxSize - itemstack.getCount();
                        stack.shrink(remove == 0 ? 1 : remove);
                        updateUpgradeCache(0);
                    } else
                        return ItemStack.EMPTY;
                } else if (index < 29) {
                    if (!this.moveItemStackTo(stack, 29, 37, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (index < 38 && !this.moveItemStackTo(stack, 1, 29, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (stack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (stack.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(playerIn, stack);
        }

        return itemstack;
    }
}
