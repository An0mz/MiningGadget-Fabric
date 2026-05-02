package com.direwolf20.mininggadgets.setup;

import com.direwolf20.mininggadgets.common.MiningGadgets;
import com.direwolf20.mininggadgets.common.items.MiningGadget;
import com.direwolf20.mininggadgets.common.items.upgrade.UpgradeBatteryLevels;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import team.reborn.energy.api.base.SimpleEnergyItem;

public class ModSetup {
    public static void init() {
        CreativeModeTab tab = FabricItemGroup.builder()
                .title(Component.literal("Mining Gadgets"))
                .icon(() -> new ItemStack(Registration.MININGGADGET.get()))
                .displayItems((featureFlags, output) -> {
                    for (var supplier : Registration.ALL_ITEMS) {
                        Item item = supplier.get();
                        if (item == Registration.MINERS_LIGHT_ITEM.get()) continue;
                        output.accept(item);
                        if (item instanceof MiningGadget) {
                            ItemStack stack = new ItemStack(item);
                            SimpleEnergyItem.setStoredEnergyUnchecked(stack, UpgradeBatteryLevels.BATTERY.getPower());
                            output.accept(stack);
                        }
                    }
                    for (var supplier : Registration.ALL_UPGRADE_ITEMS) {
                        output.accept(supplier.get());
                    }
                })
                .build();

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, "mininggadgets"), tab);
    }
}
