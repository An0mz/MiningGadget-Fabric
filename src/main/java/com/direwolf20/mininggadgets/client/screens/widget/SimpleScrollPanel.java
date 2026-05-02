package com.direwolf20.mininggadgets.client.screens.widget;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

/**
 * A simple scroll panel replacing NeoForge's ScrollPanel for Fabric.
 * Provides scissor-clipped scrollable content.
 */
public abstract class SimpleScrollPanel extends AbstractWidget {
    protected final Minecraft client;
    protected float scrollDistance = 0;
    private boolean scrolling = false;

    public SimpleScrollPanel(Minecraft client, int width, int height, int top, int left) {
        super(left, top, width, height, Component.empty());
        this.client = client;
    }

    /** Return total height of the content */
    protected abstract int getContentHeight();

    /**
     * Draw the actual scrollable content.
     * @param guiGraphics rendering context
     * @param entryRight  right edge of the panel (left + width)
     * @param relativeY   current top Y of content (already offset by scroll)
     * @param tess        Tesselator (for compatibility with original API)
     * @param mouseX      mouse X
     * @param mouseY      mouse Y
     */
    protected abstract void drawPanel(GuiGraphics guiGraphics, int entryRight, int relativeY, Tesselator tess, int mouseX, int mouseY);

    protected int getMaxScroll() {
        return Math.max(0, getContentHeight() - this.height);
    }

    protected int getScrollbarHeight() {
        int contentHeight = getContentHeight();
        if (contentHeight <= 0) return this.height;
        return Mth.clamp((int) ((float) (this.height * this.height) / contentHeight), 32, this.height);
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        // Draw background
        guiGraphics.fill(this.getX(), this.getY(), this.getX() + this.width, this.getY() + this.height, 0xC0101010);

        // Enable scissor so content doesn't bleed outside
        guiGraphics.enableScissor(this.getX(), this.getY(), this.getX() + this.width, this.getY() + this.height);

        // Draw content with scroll offset
        int relativeY = this.getY() - (int) this.scrollDistance;
        drawPanel(guiGraphics, this.getX() + this.width, relativeY, Tesselator.getInstance(), mouseX, mouseY);

        guiGraphics.disableScissor();

        // Draw scrollbar if needed
        int maxScroll = getMaxScroll();
        if (maxScroll > 0) {
            int scrollbarX = this.getX() + this.width - 6;
            int scrollbarHeight = getScrollbarHeight();
            int scrollbarTop = this.getY() + (int) ((float) (this.height - scrollbarHeight) * (this.scrollDistance / maxScroll));
            // Scrollbar track
            guiGraphics.fill(scrollbarX, this.getY(), scrollbarX + 6, this.getY() + this.height, 0xFF000000);
            // Scrollbar thumb
            guiGraphics.fill(scrollbarX, scrollbarTop, scrollbarX + 6, scrollbarTop + scrollbarHeight, 0xFF808080);
            guiGraphics.fill(scrollbarX, scrollbarTop, scrollbarX + 5, scrollbarTop + scrollbarHeight - 1, 0xFFC0C0C0);
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta, double scrollY) {
        if (!isMouseOver(mouseX, mouseY)) return false;
        if (getContentHeight() <= this.height) return false;
        this.scrollDistance = (float) Mth.clamp(this.scrollDistance - scrollY * 10.0, 0, getMaxScroll());
        return true;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Check if clicking the scrollbar
        if (isMouseOver(mouseX, mouseY)) {
            int maxScroll = getMaxScroll();
            if (maxScroll > 0) {
                int scrollbarX = this.getX() + this.width - 6;
                if (mouseX >= scrollbarX) {
                    this.scrolling = true;
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (this.scrolling) {
            int maxScroll = getMaxScroll();
            if (maxScroll > 0) {
                double scrollFactor = (double) maxScroll / (this.height - getScrollbarHeight());
                this.scrollDistance = (float) Mth.clamp(this.scrollDistance + deltaY * scrollFactor, 0, maxScroll);
            }
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        this.scrolling = false;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
    }
}

