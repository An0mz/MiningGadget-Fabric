package com.direwolf20.mininggadgets.common.network;

import net.minecraft.world.entity.player.Player;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * Fabric-compatible context for packet handling.
 * Replaces NeoForge's IPayloadContext.
 */
public class FabricPayloadContext {
    private final Player player;
    private final Runnable mainThreadScheduler;

    public FabricPayloadContext(Player player, Runnable mainThreadScheduler) {
        this.player = player;
        this.mainThreadScheduler = mainThreadScheduler;
    }

    public Player player() {
        return player;
    }

    /** Run work on the main game thread (equivalent to NeoForge's enqueueWork) */
    public void enqueueWork(Runnable runnable) {
        // On Fabric, server networking handlers run on the network thread by default.
        // We schedule onto the server/client main thread here.
        if (player.level() != null && !player.level().isClientSide) {
            player.getServer().execute(runnable);
        } else {
            net.minecraft.client.Minecraft.getInstance().execute(runnable);
        }
    }
}

