package com.direwolf20.mininggadgets.common.network;

import com.direwolf20.mininggadgets.common.network.data.*;
import com.direwolf20.mininggadgets.common.network.handler.*;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class PacketHandler {

    public static void registerNetworking() {
        // Register all server-bound payload types and their handlers.
        PayloadTypeRegistry.playC2S().register(ExtractUpgradePayload.TYPE, ExtractUpgradePayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(UpdateUpgradePayload.TYPE, UpdateUpgradePayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ChangeMiningSizePayload.TYPE, ChangeMiningSizePayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ChangeMiningSizeModePayload.TYPE, ChangeMiningSizeModePayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ChangeRangePayload.TYPE, ChangeRangePayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ChangeBreakTypePayload.TYPE, ChangeBreakTypePayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ChangeColorPayload.TYPE, ChangeColorPayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(GhostSlotPayload.TYPE, GhostSlotPayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(OpenFilterContainerPayload.TYPE, OpenFilterContainerPayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ToggleFiltersPayload.TYPE, ToggleFiltersPayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(TogglePrecisionPayload.TYPE, TogglePrecisionPayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ChangeVolumePayload.TYPE, ChangeVolumePayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ChangeFreezeDelayPayload.TYPE, ChangeFreezeDelayPayload.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(InsertUpgradePayload.TYPE, InsertUpgradePayload.STREAM_CODEC);

        // Register client-bound payload types
        PayloadTypeRegistry.playS2C().register(DurabilitySyncPayload.TYPE, DurabilitySyncPayload.STREAM_CODEC);

        // Register server-side handlers
        ServerPlayNetworking.registerGlobalReceiver(ExtractUpgradePayload.TYPE, PacketExtractUpgrade.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(UpdateUpgradePayload.TYPE, PacketUpdateUpgrade.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(ChangeMiningSizePayload.TYPE, PacketChangeMiningSize.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(ChangeMiningSizeModePayload.TYPE, PacketChangeMiningSizeMode.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(ChangeRangePayload.TYPE, PacketChangeRange.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(ChangeBreakTypePayload.TYPE, PacketChangeBreakType.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(ChangeColorPayload.TYPE, PacketChangeColor.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(GhostSlotPayload.TYPE, PacketGhostSlot.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(OpenFilterContainerPayload.TYPE, PacketOpenFilterContainer.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(ToggleFiltersPayload.TYPE, PacketToggleFilters.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(TogglePrecisionPayload.TYPE, PacketTogglePrecision.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(ChangeVolumePayload.TYPE, PacketChangeVolume.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(ChangeFreezeDelayPayload.TYPE, PacketChangeFreezeDelay.get()::handle);
        ServerPlayNetworking.registerGlobalReceiver(InsertUpgradePayload.TYPE, PacketInsertUpgrade.get()::handle);
    }

    public static void registerClientNetworking() {
        ClientPlayNetworking.registerGlobalReceiver(DurabilitySyncPayload.TYPE, PacketDurabilitySync.get()::handle);
    }

    /** Send a packet to the server (client-side call) */
    public static <T extends net.minecraft.network.protocol.common.custom.CustomPacketPayload> void sendToServer(T payload) {
        ClientPlayNetworking.send(payload);
    }

    /** Send a packet to all players (server-side call) */
    public static <T extends net.minecraft.network.protocol.common.custom.CustomPacketPayload> void sendToAllPlayers(
            net.minecraft.server.MinecraftServer server, T payload) {
        net.fabricmc.fabric.api.networking.v1.PlayerLookup.all(server)
                .forEach(player -> ServerPlayNetworking.send(player, payload));
    }
}
