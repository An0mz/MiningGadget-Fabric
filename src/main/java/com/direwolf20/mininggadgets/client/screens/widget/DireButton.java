package com.direwolf20.mininggadgets.client.screens.widget;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class DireButton extends Button {

    public DireButton(int x, int y, int widthIn, int heightIn, Component buttonText, OnPress action) {
        super(x, y, widthIn, heightIn, buttonText, action, DEFAULT_NARRATION);
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        if (this.visible) {
            Font fontrenderer = Minecraft.getInstance().font;
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, this.alpha);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();

            // Use the vanilla button sprites via ResourceLocation
            ResourceLocation sprite = this.active
                    ? (this.isHoveredOrFocused()
                    ? ResourceLocation.withDefaultNamespace("widget/button_highlighted")
                    : ResourceLocation.withDefaultNamespace("widget/button"))
                    : ResourceLocation.withDefaultNamespace("widget/button_disabled");

            guiGraphics.blitSprite(sprite, this.getX(), this.getY(), this.getWidth(), this.getHeight());

            int color = 14737632; // default white-ish
            if (!this.active) {
                color = 10526880; // grey
            } else if (this.isHoveredOrFocused()) {
                color = 16777120; // yellow
            }

            guiGraphics.drawCenteredString(fontrenderer, this.getMessage().getString(), this.getX() + this.width / 2, this.getY() + (this.height - 7) / 2, color);
        }
    }
}