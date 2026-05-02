package com.direwolf20.mininggadgets.client.screens.widget;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

/**
 * A simple slider widget replacing NeoForge's ExtendedSlider for Fabric.
 */
public class SimpleSlider extends AbstractSliderButton {
    private final Component prefix;
    private final Component suffix;
    private final double minValue;
    private final double maxValue;

    public SimpleSlider(int x, int y, int width, int height, Component prefix, Component suffix,
                        double minValue, double maxValue, double currentValue, boolean drawString) {
        super(x, y, width, height, Component.empty(),
                (currentValue - minValue) / (maxValue - minValue));
        this.prefix = prefix;
        this.suffix = suffix;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.updateMessage();
    }

    @Override
    protected void updateMessage() {
        if (prefix != null && suffix != null) {
            this.setMessage(Component.empty().append(prefix).append(Component.literal(String.valueOf(getValueInt()))).append(suffix));
        }
    }

    @Override
    protected void applyValue() {
        // Subclasses override this to apply the value
    }

    /** Get the current value as a double */
    public double getValue() {
        return this.value * (maxValue - minValue) + minValue;
    }

    /** Get the current value as an int */
    public int getValueInt() {
        return (int) Math.round(getValue());
    }

    /** Set the value (0..maxValue range) */
    public void setValue(double newValue) {
        double oldValue = this.value;
        this.value = Mth.clamp((newValue - minValue) / (maxValue - minValue), 0.0, 1.0);
        if (oldValue != this.value) {
            applyValue();
            updateMessage();
        }
    }
}

