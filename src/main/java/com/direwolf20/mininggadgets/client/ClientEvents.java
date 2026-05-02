package com.direwolf20.mininggadgets.client;

/**
 * Client events are now registered directly in ClientMiningGadgets.onInitializeClient()
 * using Fabric event callbacks.
 *
 * Previously:
 * - drawBlockHighlightEvent  -> WorldRenderEvents.BLOCK_OUTLINE in ClientMiningGadgets
 * - renderWorldLastEvent     -> WorldRenderEvents.LAST in ClientMiningGadgets
 * - keyPressed               -> ClientTickEvents.END_CLIENT_TICK in ClientMiningGadgets
 */
public class ClientEvents {
    // Stub class - all logic moved to ClientMiningGadgets event registrations
}
