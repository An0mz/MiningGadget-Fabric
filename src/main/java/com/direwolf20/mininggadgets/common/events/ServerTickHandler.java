package com.direwolf20.mininggadgets.common.events;

import com.direwolf20.mininggadgets.common.network.PacketHandler;
import com.direwolf20.mininggadgets.common.network.data.DurabilitySyncPayload;
import com.direwolf20.mininggadgets.common.util.CodecHelpers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public class ServerTickHandler {

    private static List<CodecHelpers.DurabilitySyncData> updateList = new ArrayList<>();
    private static Level serverWorld;

    /** Called on each server tick end - registered via ServerTickEvents.END_SERVER_TICK in MiningGadgets */
    public static void handleTickEnd(MinecraftServer server) {
        if (!updateList.isEmpty()) {
            PacketHandler.sendToAllPlayers(server, new DurabilitySyncPayload(List.copyOf(updateList)));
            updateList.clear();
        }
    }

    public static void addToList(BlockPos pos, int durability, Level world) {
        updateList.add(new CodecHelpers.DurabilitySyncData(pos, durability));
        serverWorld = world;
    }
}
