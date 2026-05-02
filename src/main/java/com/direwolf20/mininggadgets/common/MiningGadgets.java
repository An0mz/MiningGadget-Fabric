package com.direwolf20.mininggadgets.common;

import com.direwolf20.mininggadgets.common.network.PacketHandler;
import com.direwolf20.mininggadgets.common.events.ServerTickHandler;
import com.direwolf20.mininggadgets.setup.ModConfig;
import com.direwolf20.mininggadgets.setup.ModSetup;
import com.direwolf20.mininggadgets.setup.Registration;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import team.reborn.energy.api.EnergyStorage;
import team.reborn.energy.api.base.SimpleEnergyItem;

import com.direwolf20.mininggadgets.common.items.MiningGadget;
import net.minecraft.world.InteractionResult;

public class MiningGadgets implements ModInitializer {
    public static final String MOD_ID = "mininggadgets";
    private static final Logger LOGGER = LogManager.getLogger();

    @Override
    public void onInitialize() {
        // Register all blocks, items, etc.
        Registration.init();

        // Load config
        ModConfig.register();

        // Setup creative tab
        ModSetup.init();

        // Register server-side tick event
        ServerTickEvents.END_SERVER_TICK.register(ServerTickHandler::handleTickEnd);

        // Register networking
        PacketHandler.registerNetworking();

        // Register Team Reborn Energy API for all MiningGadget items so that
        // chargers (e.g. charginggadgets) can insert/extract energy via TR Energy.
        // MiningGadget implements SimpleEnergyItem, so createStorage() handles the
        // team_reborn_energy:energy component automatically.
        EnergyStorage.ITEM.registerForItems(
                (stack, context) -> {
                    if (!(stack.getItem() instanceof MiningGadget gadget)) return null;
                    long capacity = gadget.getEnergyCapacity(stack);
                    return SimpleEnergyItem.createStorage(context, capacity, capacity, capacity);
                },
                Registration.MININGGADGET_SIMPLE.get(),
                Registration.MININGGADGET_FANCY.get(),
                Registration.MININGGADGET.get()
        );

        // Register right-click block cancel for annoying offhand items
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            ItemStack gadgetStack = MiningGadget.getGadget(player);
            if (gadgetStack.getItem() instanceof MiningGadget) {
                if (isAnnoyingStack(player.getMainHandItem())
                        || isAnnoyingStack(player.getOffhandItem())
                        || world.getBlockState(hitResult.getBlockPos()).getBlock() instanceof RedStoneOreBlock) {
                    return InteractionResult.FAIL;
                }
            }
            return InteractionResult.PASS;
        });
    }

    private static boolean isAnnoyingStack(ItemStack stack) {
        if (!(stack.getItem() instanceof BlockItem)) return false;
        Block block = ((BlockItem) stack.getItem()).getBlock();
        return block instanceof TorchBlock || block instanceof LanternBlock
                || block.equals(Blocks.GLOWSTONE)
                || block instanceof RedstoneLampBlock || block instanceof EndRodBlock;
    }

    public static Logger getLogger() {
        return LOGGER;
    }
}
