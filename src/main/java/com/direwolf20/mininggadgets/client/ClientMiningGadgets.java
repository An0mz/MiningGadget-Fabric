package com.direwolf20.mininggadgets.client;

import com.direwolf20.mininggadgets.client.particles.ModParticles;
import com.direwolf20.mininggadgets.client.renderer.BlockOverlayRender;
import com.direwolf20.mininggadgets.client.renderer.ModificationShiftOverlay;
import com.direwolf20.mininggadgets.client.renderer.ModificationTableTER;
import com.direwolf20.mininggadgets.client.renderer.RenderBlockTER;
import com.direwolf20.mininggadgets.client.renderer.RenderMiningLaser;
import com.direwolf20.mininggadgets.client.screens.FilterScreen;
import com.direwolf20.mininggadgets.client.screens.ModScreens;
import com.direwolf20.mininggadgets.client.screens.ModificationTableScreen;
import com.direwolf20.mininggadgets.common.items.MiningGadget;
import com.direwolf20.mininggadgets.common.network.PacketHandler;
import com.direwolf20.mininggadgets.setup.Registration;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class ClientMiningGadgets implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // Register block entity renderers
        BlockEntityRendererRegistry.register(Registration.RENDERBLOCK_TILE.get(), RenderBlockTER::new);
        BlockEntityRendererRegistry.register(Registration.MODIFICATIONTABLE_TILE.get(), ModificationTableTER::new);

        // Register screen handlers to screens
        MenuScreens.register(Registration.MODIFICATIONTABLE_CONTAINER.get(), ModificationTableScreen::new);
        MenuScreens.register(Registration.FILTER_CONTAINER.get(), FilterScreen::new);

        // Register keybindings
        KeyBindingHelper.registerKeyBinding(OurKeys.shiftClickGuiBinding);

        // Register particle factories
        ModParticles.registerFactories();

        // Register client-side networking
        PacketHandler.registerClientNetworking();

        // Register world render events (replaces RenderLevelStageEvent)
        WorldRenderEvents.LAST.register(context -> {
            if (net.minecraft.client.Minecraft.getInstance().player == null) return;
            net.minecraft.client.Minecraft mc = net.minecraft.client.Minecraft.getInstance();
            Player myplayer = mc.player;

            ItemStack myItem = MiningGadget.getGadget(myplayer);
            if (myItem.getItem() instanceof MiningGadget)
                BlockOverlayRender.render(context, myItem);

            if (myplayer.isShiftKeyDown())
                ModificationShiftOverlay.render(context, myplayer);

            List<AbstractClientPlayer> players = mc.level.players();
            for (Player player : players) {
                if (player.distanceToSqr(myplayer) > 500) continue;
                ItemStack heldItem = MiningGadget.getGadget(player);
                if (player.isUsingItem() && heldItem.getItem() instanceof MiningGadget) {
                    if (MiningGadget.canMine(heldItem)) {
                        RenderMiningLaser.renderLaser(context, player, context.tickCounter().getRealtimeDeltaTicks());
                    }
                }
            }
        });

        // Register block highlight cancel (replaces RenderHighlightEvent.Block)
        WorldRenderEvents.BLOCK_OUTLINE.register((worldRenderContext, blockOutlineContext) -> {
            if (net.minecraft.client.Minecraft.getInstance().player == null) return true;
            if (MiningGadget.isHolding(net.minecraft.client.Minecraft.getInstance().player))
                return false; // cancel outline
            return true;
        });

        // Register keybinding check on client tick
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OurKeys.shiftClickGuiBinding.consumeClick()) {
                if (client.screen == null && client.player != null) {
                    ItemStack gadget = MiningGadget.getGadget(client.player);
                    if (!gadget.isEmpty()) {
                        ModScreens.openGadgetSettingsScreen(gadget);
                    }
                }
            }
        });

        // Set render layers for transparent/non-solid blocks
        BlockRenderLayerMap.INSTANCE.putBlock(Registration.RENDER_BLOCK.get(), RenderType.translucent());
        BlockRenderLayerMap.INSTANCE.putBlock(Registration.MINERS_LIGHT.get(), RenderType.cutout());
    }
}

